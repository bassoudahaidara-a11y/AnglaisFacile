package com.bassouda.anglais

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.net.HttpURLConnection
import java.net.URL

// Un « pack » = un fichier .json qui contient un ou plusieurs chapitres.
// On peut l'importer (fichier / texte collé) ou le télécharger automatiquement : pas besoin de réinstaller l'application.
data class Pack(val id: String, val version: Int, val course: String, val title: String, val chapters: List<Chapter>, val books: List<Book> = emptyList())

object Packs {
    var version by mutableStateOf(0)
        private set
    var hideBuiltin by mutableStateOf(false)
    private var loaded: List<Pack> = emptyList()

    private fun dir(ctx: Context) = File(ctx.filesDir, "packs").apply { mkdirs() }

    // ------------------------------------------------------------ lecture JSON
    private fun tips(a: JSONArray?): List<Tip> {
        if (a == null) return emptyList()
        return (0 until a.length()).mapNotNull { i ->
            a.optJSONObject(i)?.let { o ->
                val fr = o.optString("fr")
                if (fr.isBlank()) null else Tip(fr, o.optString("bm", fr))
            }
        }
    }

    private fun words(a: JSONArray?): List<Word> {
        if (a == null) return emptyList()
        return (0 until a.length()).mapNotNull { i ->
            a.optJSONObject(i)?.let { o ->
                val en = o.optString("en")
                if (en.isBlank()) null else {
                    val fr = o.optString("fr")
                    Word(en, fr, o.optString("bm", fr))
                }
            }
        }
    }

    private fun lines(a: JSONArray?): List<Line> {
        if (a == null) return emptyList()
        return (0 until a.length()).mapNotNull { i ->
            a.optJSONObject(i)?.let { o ->
                val en = o.optString("en")
                if (en.isBlank()) null else Line(o.optInt("who", i % 2).coerceIn(0, 1), en, o.optString("fr"))
            }
        }
    }

    private fun quizzes(a: JSONArray?): List<Quiz> {
        if (a == null) return emptyList()
        return (0 until a.length()).mapNotNull { i ->
            a.optJSONObject(i)?.let { o ->
                val opts = o.optJSONArray("opts")
                val list = if (opts == null) emptyList() else (0 until opts.length()).map { opts.optString(it) }
                val qs = o.optString("q")
                if (qs.isBlank() || list.size < 2) null
                else Quiz(qs, list, o.optInt("ans", 0).coerceIn(0, list.size - 1), o.optString("why"))
            }
        }
    }

    fun parse(text: String): Pack? {
        return try {
            val o = JSONObject(text)
            val id = o.optString("id")
            if (!Regex("[A-Za-z0-9_-]{1,60}").matches(id)) return null
            val course = o.optString("course")
            if (course != "en" && course != "fr") return null
            val arr = o.optJSONArray("chapters")
            val chapters = (0 until (arr?.length() ?: 0)).mapNotNull { i ->
                val c = arr?.optJSONObject(i) ?: return@mapNotNull null
                val title = c.optString("title")
                val w = words(c.optJSONArray("words"))
                val p = words(c.optJSONArray("phrases"))
                val d = lines(c.optJSONArray("dialogue"))
                if (title.isBlank() || (w.isEmpty() && p.isEmpty() && d.isEmpty())) null
                else Chapter(
                    c.optString("emoji", "📘"), title, c.optString("titleBm", title),
                    c.optString("explFr"), c.optString("explBm", c.optString("explFr")),
                    tips(c.optJSONArray("rules")), tips(c.optJSONArray("diff")),
                    w, p, d, quizzes(c.optJSONArray("quiz"))
                )
            }
            val barr = o.optJSONArray("books")
            val books = (0 until (barr?.length() ?: 0)).mapNotNull { i ->
                val b = barr?.optJSONObject(i) ?: return@mapNotNull null
                val btitle = b.optString("title")
                val chs = b.optJSONArray("chapters") ?: return@mapNotNull null
                val readings = (0 until chs.length()).mapNotNull { j ->
                    val c = chs.optJSONObject(j) ?: return@mapNotNull null
                    val sents = words(c.optJSONArray("sentences"))
                    if (sents.isEmpty()) null else Reading(c.optString("emoji", "📄"), c.optString("title", "Chapitre " + (j + 1)), c.optString("level"), sents)
                }
                if (btitle.isBlank() || readings.isEmpty()) null
                else Book(id + "-" + i, b.optString("emoji", "📕"), btitle, b.optString("author"), b.optString("level"), readings, false, id)
            }
            if (chapters.isEmpty() && books.isEmpty()) null else Pack(id, o.optInt("version", 1), course, o.optString("title", id), chapters, books)
        } catch (e: Exception) {
            null
        }
    }

    // ------------------------------------------------------------ export d'un chapitre en JSON (modifiable)
    fun chapterToJson(c: Chapter): JSONObject {
        fun tips(l: List<Tip>) = JSONArray().apply { l.forEach { put(JSONObject().put("fr", it.fr).put("bm", it.bm)) } }
        fun words(l: List<Word>) = JSONArray().apply { l.forEach { put(JSONObject().put("en", it.en).put("fr", it.fr).put("bm", it.bm)) } }
        val dlg = JSONArray().apply { c.dialogue.forEach { put(JSONObject().put("who", it.who).put("en", it.en).put("fr", it.fr)) } }
        val quiz = JSONArray().apply { c.quiz.forEach { q -> put(JSONObject().put("q", q.q).put("opts", JSONArray(q.opts)).put("ans", q.ans).put("why", q.why)) } }
        return JSONObject().put("emoji", c.emoji).put("title", c.fr).put("titleBm", c.bm).put("explFr", c.explFr).put("explBm", c.explBm)
            .put("rules", tips(c.rules)).put("diff", tips(c.diff)).put("words", words(c.words)).put("phrases", words(c.phrases))
            .put("dialogue", dlg).put("quiz", quiz)
    }

    // Écrit un pack par chapitre intégré (contenu-en-01.json …). Retourne le nombre de fichiers.
    fun exportBuiltin(ctx: Context, store: Store): Int {
        var n = 0
        for ((course, list) in listOf("en" to CHAPTERS, "fr" to CHAPTERS_FR)) {
            list.forEachIndexed { i, c ->
                val id = "contenu-" + course + "-" + (i + 1).toString().padStart(2, '0')
                val root = JSONObject().put("id", id).put("version", 1).put("course", course)
                    .put("title", "Chapitre " + (i + 1) + " : " + c.fr).put("chapters", JSONArray().put(chapterToJson(c)))
                File(dir(ctx), "$id.json").writeText(root.toString(2))
                store.addPackOrder(id)
                n++
            }
        }
        load(ctx, store)
        return n
    }

    // ------------------------------------------------------------ installation
    fun load(ctx: Context, store: Store) {
        val files = dir(ctx).listFiles { f -> f.extension == "json" }?.toList() ?: emptyList()
        val byId = HashMap<String, Pack>()
        for (f in files) {
            try {
                parse(f.readText())?.let { byId[it.id] = it }
            } catch (e: Exception) { }
        }
        loaded = store.packOrder().mapNotNull { byId[it] }
        version++
    }

    fun install(ctx: Context, store: Store, text: String): String {
        if (text.length > 3_000_000) return "❌ Fichier trop gros."
        val p = parse(text) ?: return "❌ Pack invalide. Vérifie le format (voir le guide dans le dossier packs)."
        File(dir(ctx), p.id + ".json").writeText(text)
        store.addPackOrder(p.id)
        load(ctx, store)
        return "✅ Pack « ${p.title} » installé : ${p.chapters.size} chapitre(s), ${p.books.size} livre(s)."
    }

    fun remove(ctx: Context, store: Store, id: String) {
        File(dir(ctx), "$id.json").delete()
        store.removePackOrder(id)
        load(ctx, store)
    }

    fun installed(): List<Pack> = loaded
    fun installedVersion(id: String): Int = loaded.firstOrNull { it.id == id }?.version ?: 0

    @Suppress("UNUSED_VARIABLE")
    fun chapters(course: String): List<Chapter> {
        val v = version // lecture de l'état : les écrans se rafraîchissent après une installation
        return loaded.filter { it.course == course }.flatMap { it.chapters }
    }

    @Suppress("UNUSED_VARIABLE")
    fun books(course: String): List<Book> {
        val v = version
        return loaded.filter { it.course == course }.flatMap { it.books }
    }

    // ------------------------------------------------------------ mises à jour par internet
    private fun httpGet(url: String): String {
        val c = URL(url).openConnection() as HttpURLConnection
        c.connectTimeout = 15000
        c.readTimeout = 30000
        c.instanceFollowRedirects = true
        if (c.responseCode !in 200..299) throw RuntimeException("erreur ${c.responseCode}")
        return c.inputStream.bufferedReader().use { it.readText() }
    }

    // À appeler hors du thread principal. Retourne des lignes de compte rendu.
    fun checkUpdates(ctx: Context, store: Store, indexUrl: String): List<String> {
        val log = mutableListOf<String>()
        try {
            val idx = JSONObject(httpGet(indexUrl))
            val arr = idx.optJSONArray("packs") ?: return listOf("❌ Catalogue invalide : la liste « packs » est absente.")
            var n = 0
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val id = o.optString("id")
                val ver = o.optInt("version", 1)
                val url = o.optString("url")
                if (id.isBlank() || url.isBlank()) continue
                if (installedVersion(id) >= ver) continue
                try {
                    val txt = httpGet(URL(URL(indexUrl), url).toString())
                    val res = install(ctx, store, txt)
                    log.add(res)
                    if (res.startsWith("✅")) n++
                } catch (e: Exception) {
                    log.add("⚠ $id : téléchargement impossible.")
                }
            }
            log.add(if (n == 0) "✅ Tout est à jour." else "🎉 $n pack(s) installé(s) ou mis à jour.")
        } catch (e: Exception) {
            log.add("❌ Échec : vérifie le lien et ta connexion internet.")
        }
        return log
    }
}

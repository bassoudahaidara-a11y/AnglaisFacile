package com.bassouda.anglais

import android.content.Context
import androidx.compose.runtime.staticCompositionLocalOf
import java.io.File
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

data class VideoItem(val id: String, val course: String, val chap: Int, val title: String, val url: String)

private fun yt(q: String) = "https://www.youtube.com/results?search_query=" + URLEncoder.encode(q, "UTF-8")

private val EN_Q = listOf(
    "English alphabet letter names and spelling for beginners", "English vowels sounds short and long for beginners",
    "English consonants th sh ch pronunciation for beginners", "how to read English words syllables and stress",
    "English most common sight words for beginners", "English pronunciation ed s endings and false friends",
    "English greetings and introductions for beginners", "verb to be in English for beginners",
    "English numbers and age for beginners", "English at the market shopping conversation beginners",
    "English family members and verb to have beginners", "English present simple beginners",
    "English articles a an the and plurals beginners", "English possessive adjectives and pronouns beginners",
    "English past simple regular and irregular verbs beginners", "English questions what where when who why beginners",
    "English modal verbs can must should beginners", "English days months time weather beginners",
    "English present continuous beginners", "English future will and going to beginners",
    "English restaurant vocabulary and ordering food beginners", "English directions and transport beginners",
    "English health and body vocabulary beginners", "English jobs and work vocabulary beginners",
    "English comparatives and superlatives beginners", "English prepositions in on at beginners",
    "English present perfect beginners", "English conditionals if beginners",
    "English house clothes and colours vocabulary beginners", "how to give a speech in English for beginners",
    "English irregular verbs list beginners", "English phone calls and hotel booking beginners",
    "English past continuous and used to beginners", "English much many a lot of few little",
    "English phrasal verbs for beginners",
    "English spelling rules plurals ing ed", "English relative clauses who which that whose",
    "English passive voice beginners", "English reported speech beginners",
    "English gerund and infinitive beginners", "how to write an email in English formal and informal"
)
private val FR_Q = listOf(
    "alphabet français et épeler pour débutants", "sons du français et lecture voyelles nasales",
    "lire les nombres dates et heures en français",
    "accents et ponctuation français débutant", "verbes être et avoir présent français",
    "présent des verbes en er français", "genre et nombre des noms français",
    "passé composé avoir être français", "poser des questions et négation en français",
    "futur proche et futur simple français", "homophones a à et est on ont son sont",
    "politesse et parler en public en français", "comparatif et superlatif en français",
    "imparfait français débutant", "prononciation et liaisons en français",
    "écrire un mail ou une lettre formelle en français", "vocabulaire du travail en français",
    "pronoms COD COI y en français", "conditionnel et subjonctif français débutant",
    "connecteurs logiques et donner son avis en français", "verbes irréguliers et accord du participe passé",
    "prépositions en français à de en chez au", "registres de langue familier courant soutenu",
    "raconter une histoire récit imparfait passé composé",
    "pronoms relatifs qui que dont où", "voix passive et accord des adjectifs en français",
    "vocabulaire de la ville de la santé et du corps en français"
)

// Liens prêts à l'emploi : recherches YouTube (elles s'ouvrent sur YouTube, pas téléchargeables).
// Pour des vidéos TÉLÉCHARGEABLES, ajoute des liens directs .mp4 ici ou dans l'app (bouton « Ajouter un lien »).
// Exemple : VideoItem("en0_mp4", "en", 0, "Salutations", "https://exemple.com/salutations.mp4")
val VIDEO_CATALOG: List<VideoItem> = buildList {
    EN_Q.forEachIndexed { i, q -> add(VideoItem("yt_en_$i", "en", i, "🔎 YouTube : $q", yt(q))) }
    FR_Q.forEachIndexed { i, q -> add(VideoItem("yt_fr_$i", "fr", i, "🔎 YouTube : $q", yt(q))) }
    add(VideoItem("yt_en_all", "en", -1, "🔎 YouTube : English conversation animation daily life", yt("English conversation animation daily life beginners")))
    add(VideoItem("yt_fr_all", "fr", -1, "🔎 YouTube : dialogue français vie quotidienne", yt("dialogue français vie quotidienne animation débutant")))
}

val LocalStore = staticCompositionLocalOf<Store> { error("Store manquant") }

class Store(private val ctx: Context) {
    private val sp = ctx.getSharedPreferences("langues", Context.MODE_PRIVATE)

    // ---- progrès
    fun done(course: String, chap: Int) = sp.getBoolean("done_${course}_$chap", false)
    fun setDone(course: String, chap: Int) { sp.edit().putBoolean("done_${course}_$chap", true).apply() }
    fun best(course: String, chap: Int): Int = sp.getInt("best_${course}_$chap", -1)
    fun saveBest(course: String, chap: Int, pct: Int) {
        if (pct > best(course, chap)) sp.edit().putInt("best_${course}_$chap", pct).apply()
    }

    // ---- cartes de mots
    fun known(course: String): Set<String> = sp.getStringSet("known_$course", emptySet()) ?: emptySet()
    fun setKnown(course: String, word: String, yes: Boolean) {
        val s = known(course).toMutableSet()
        if (yes) s.add(word) else s.remove(word)
        sp.edit().putStringSet("known_$course", s).apply()
    }

    // ---- vidéos
    fun userVideos(): List<VideoItem> =
        (sp.getString("uservideos", "") ?: "").lines().filter { it.isNotBlank() }.mapNotNull { l ->
            val p = l.split("\t")
            if (p.size == 5) VideoItem(p[0], p[1], p[2].toIntOrNull() ?: -1, p[3], p[4]) else null
        }

    private fun saveUser(list: List<VideoItem>) {
        sp.edit().putString("uservideos", list.joinToString("\n") { listOf(it.id, it.course, it.chap, it.title.replace("\t", " ").replace("\n", " "), it.url).joinToString("\t") }).apply()
    }

    fun addVideo(v: VideoItem) = saveUser(userVideos().filter { it.id != v.id } + v)
    fun removeVideo(id: String) { saveUser(userVideos().filter { it.id != id }) }
    fun isUser(id: String) = userVideos().any { it.id == id }
    fun allVideos(): List<VideoItem> = VIDEO_CATALOG + userVideos()
    fun file(v: VideoItem) = File(File(ctx.filesDir, "videos"), v.id + ".mp4")
    fun isDownloaded(v: VideoItem) = file(v).exists()
    fun delete(v: VideoItem) { file(v).delete() }
    fun makeId(url: String) = "u" + Integer.toHexString(url.hashCode())

    // ---- réglages et habitudes
    fun lang(): String = sp.getString("lang", "fr") ?: "fr"
    fun setLang(v: String) { sp.edit().putString("lang", v).apply() }
    fun rate(): Float = sp.getFloat("ttsRate", 0.75f)
    fun setRate(v: Float) { sp.edit().putFloat("ttsRate", v).apply() }
    fun textScale(): Float = sp.getFloat("textScale", 1f)
    fun setTextScale(v: Float) { sp.edit().putFloat("textScale", v).apply() }
    fun last(course: String): Int = sp.getInt("last_$course", -1)
    fun setLast(course: String, idx: Int) { sp.edit().putInt("last_$course", idx).apply() }
    fun streak(): Int = sp.getInt("streak", 0)

    fun touchToday(): Int {
        val fmt = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US)
        val today = fmt.format(java.util.Date())
        val lastDay = sp.getString("lastDay", "") ?: ""
        var streak = sp.getInt("streak", 0)
        if (lastDay != today) {
            val cal = java.util.Calendar.getInstance()
            cal.add(java.util.Calendar.DAY_OF_YEAR, -1)
            streak = if (lastDay == fmt.format(cal.time)) streak + 1 else 1
            val ds = activeDays().toMutableSet()
            ds.add(today)
            sp.edit().putString("lastDay", today).putInt("streak", streak).putString("days", ds.sorted().takeLast(120).joinToString(",")).apply()
        }
        return streak
    }

    fun resetProgress() {
        val ed = sp.edit()
        for (k in sp.all.keys) {
            if (k.startsWith("done_") || k.startsWith("best_") || k.startsWith("known_") || k.startsWith("last_") || k.startsWith("srs") || k.startsWith("pst_") || k.startsWith("xp") || k.startsWith("unl_") || k.startsWith("ql_") || k.startsWith("qr_") || k.startsWith("qc_") || k.startsWith("mis_")) ed.remove(k)
        }
        ed.apply()
    }

    // ---- défis du jour, erreurs, XP par jour
    fun xpOn(day: String): Int = sp.getInt("xpd_$day", 0)
    fun lessonsToday(): Int = sp.getInt("ql_" + dayKey(), 0)
    fun addLessonToday() { sp.edit().putInt("ql_" + dayKey(), lessonsToday() + 1).apply() }
    fun reviewToday(): Int = sp.getInt("qr_" + dayKey(), 0)
    fun addReviewToday() { sp.edit().putInt("qr_" + dayKey(), reviewToday() + 1).apply() }
    fun chestClaimed(): Boolean = sp.getBoolean("qc_" + dayKey(), false)
    fun claimChest(course: String): Boolean {
        if (chestClaimed()) return false
        addXp(course, 20)
        sp.edit().putBoolean("qc_" + dayKey(), true).apply()
        return true
    }
    fun mistakes(course: String): List<String> = (sp.getString("mis_$course", "") ?: "").split("\n").filter { it.isNotBlank() }
    fun addMistake(course: String, en: String) {
        val l = mistakes(course)
        if (en !in l) sp.edit().putString("mis_$course", (l + en).takeLast(60).joinToString("\n")).apply()
    }
    fun removeMistake(course: String, en: String) {
        sp.edit().putString("mis_$course", mistakes(course).filter { it != en }.joinToString("\n")).apply()
    }

    // ---- parcours : étoiles, XP, objectif du jour, sons
    private fun dayKey(): String = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US).format(java.util.Date())
    fun stars(course: String, chap: Int): Int = sp.getInt("pst_${course}_$chap", 0)
    fun setStars(course: String, chap: Int, n: Int) { if (n > stars(course, chap)) sp.edit().putInt("pst_${course}_$chap", n).apply() }
    fun unlocked(course: String, chap: Int): Boolean = chap == 0 || stars(course, chap - 1) >= 1 || sp.getBoolean("unl_${course}_$chap", false)
    fun forceUnlock(course: String, chap: Int) { sp.edit().putBoolean("unl_${course}_$chap", true).apply() }
    fun xp(course: String): Int = sp.getInt("xp_$course", 0)
    fun xpToday(): Int = sp.getInt("xpd_" + dayKey(), 0)
    fun addXp(course: String, n: Int) { sp.edit().putInt("xp_$course", xp(course) + n).putInt("xpd_" + dayKey(), xpToday() + n).apply() }
    fun dailyGoal(): Int = sp.getInt("dailyGoal", 20)
    fun setDailyGoal(v: Int) { sp.edit().putInt("dailyGoal", v).apply() }
    fun sounds(): Boolean = sp.getBoolean("sounds", true)
    fun setSounds(v: Boolean) { sp.edit().putBoolean("sounds", v).apply() }

    // ---- jours d'étude
    fun activeDays(): Set<String> = (sp.getString("days", "") ?: "").split(",").filter { it.isNotBlank() }.toSet()

    // ---- révision espacée (Leitner : 1, 2, 4, 8, 16 jours)
    fun srsBox(course: String, en: String): Int = sp.getInt("srs_${course}_$en", -1)
    fun srsDue(course: String, en: String): Long = sp.getLong("srsd_${course}_$en", 0L)

    fun srsAnswer(course: String, en: String, known: Boolean) {
        addReviewToday()
        val now = System.currentTimeMillis()
        val box = if (known) minOf(srsBox(course, en).coerceAtLeast(0) + 1, 4) else 0
        val day = 24L * 3600L * 1000L
        val due = if (known) now + intArrayOf(1, 2, 4, 8, 16)[box] * day else now + 10L * 60L * 1000L
        sp.edit().putInt("srs_${course}_$en", box).putLong("srsd_${course}_$en", due).apply()
    }

    fun dueCount(course: String, all: List<Word>): Int {
        val now = System.currentTimeMillis()
        return all.count { srsBox(course, it.en) >= 0 && srsDue(course, it.en) <= now }
    }

    fun srsDeck(course: String, all: List<Word>, fresh: List<Word>, limit: Int): List<Word> {
        val now = System.currentTimeMillis()
        val res = all.filter { srsBox(course, it.en) >= 0 && srsDue(course, it.en) <= now }.sortedBy { srsDue(course, it.en) }.take(limit).toMutableList()
        if (res.size < limit) res.addAll(fresh.filter { srsBox(course, it.en) < 0 }.take(limit - res.size))
        return res
    }

    // ---- sauvegarde et restauration
    fun exportAll(): String {
        val arr = JSONArray()
        for ((k, v) in sp.all) {
            if (k.startsWith("dev")) continue
            val o = JSONObject().put("k", k)
            when (v) {
                is Boolean -> o.put("t", "b").put("v", v)
                is Int -> o.put("t", "i").put("v", v)
                is Long -> o.put("t", "l").put("v", v)
                is Float -> o.put("t", "f").put("v", v.toDouble())
                is String -> o.put("t", "s").put("v", v)
                is Set<*> -> o.put("t", "set").put("v", JSONArray(v.map { it.toString() }))
                else -> continue
            }
            arr.put(o)
        }
        val packs = JSONObject()
        File(ctx.filesDir, "packs").listFiles()?.forEach { f -> if (f.extension == "json") packs.put(f.nameWithoutExtension, f.readText()) }
        return JSONObject().put("app", "langues-facile").put("version", 1).put("prefs", arr).put("packs", packs).toString()
    }

    fun importAll(text: String): Boolean {
        return try {
            val root = JSONObject(text)
            if (root.optString("app") != "langues-facile") return false
            val ed = sp.edit()
            val arr = root.getJSONArray("prefs")
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                val k = o.getString("k")
                if (k.startsWith("dev")) continue
                when (o.getString("t")) {
                    "b" -> ed.putBoolean(k, o.getBoolean("v"))
                    "i" -> ed.putInt(k, o.getInt("v"))
                    "l" -> ed.putLong(k, o.getLong("v"))
                    "f" -> ed.putFloat(k, o.getDouble("v").toFloat())
                    "s" -> ed.putString(k, o.getString("v"))
                    "set" -> {
                        val a = o.getJSONArray("v")
                        ed.putStringSet(k, (0 until a.length()).map { a.getString(it) }.toSet())
                    }
                }
            }
            ed.apply()
            val packs = root.optJSONObject("packs")
            if (packs != null) {
                val dir = File(ctx.filesDir, "packs")
                dir.mkdirs()
                for (id in packs.keys()) {
                    if (Regex("[A-Za-z0-9_-]{1,60}").matches(id)) File(dir, "$id.json").writeText(packs.getString(id))
                }
            }
            true
        } catch (e: Exception) {
            false
        }
    }

    // ---- espace développeur : mot de passe (haché), dossier de travail, contenu intégré, dépôt de mise à jour
    private fun sha(s: String): String = java.security.MessageDigest.getInstance("SHA-256").digest(s.toByteArray()).joinToString("") { "%02x".format(it) }
    fun hasDevPassword(): Boolean = (sp.getString("devHash", "") ?: "").isNotEmpty()
    fun setDevPassword(pw: String) {
        val salt = java.util.UUID.randomUUID().toString().take(12)
        sp.edit().putString("devSalt", salt).putString("devHash", sha(salt + pw)).apply()
    }
    fun checkDevPassword(pw: String): Boolean {
        val salt = sp.getString("devSalt", "") ?: ""
        val h = sp.getString("devHash", "") ?: ""
        return h.isNotEmpty() && sha(salt + pw) == h
    }
    fun workDir(): String? = sp.getString("devWorkDir", null)
    fun setWorkDir(u: String?) { sp.edit().putString("devWorkDir", u).apply() }
    fun hideBuiltin(): Boolean = sp.getBoolean("devHideBuiltin", false)
    fun setHideBuiltin(v: Boolean) { sp.edit().putBoolean("devHideBuiltin", v).apply() }
    fun updateRepo(): String = sp.getString("devRepo", "") ?: ""
    fun setUpdateRepo(v: String) { sp.edit().putString("devRepo", v).apply() }

    // ---- moteur de voix, voix en ligne, pause
    fun ttsEngine(): String? = sp.getString("ttsEngine", null)
    fun setTtsEngine(pkg: String?) { sp.edit().putString("ttsEngine", pkg).apply() }
    fun preferOnline(): Boolean = sp.getBoolean("preferOnline", false)
    fun setPreferOnline(v: Boolean) { sp.edit().putBoolean("preferOnline", v).apply() }
    fun pauseMs(): Int = sp.getInt("pauseMs", 500)
    fun setPauseMs(v: Int) { sp.edit().putInt("pauseMs", v).apply() }

    // ---- voix, accent, carnet de mots
    fun voice(course: String): String? = sp.getString("voice_$course", null)
    fun setVoice(course: String, name: String?) { sp.edit().putString("voice_$course", name).apply() }
    fun accent(): String = sp.getString("accent", "US") ?: "US"
    fun setAccent(a: String) { sp.edit().putString("accent", a).apply() }

    fun starredWords(course: String): List<Word> =
        (sp.getString("stars_$course", "") ?: "").lines().filter { it.isNotBlank() }.mapNotNull { l ->
            val p = l.split("\t")
            if (p.size >= 3) Word(p[0], p[1], p[2]) else null
        }

    fun isStarred(course: String, en: String): Boolean = starredWords(course).any { it.en == en }

    // Ajoute ou retire un mot du carnet ; retourne le nouvel état (true = dans le carnet)
    fun toggleStar(course: String, w: Word): Boolean {
        val cur = starredWords(course).toMutableList()
        val has = cur.any { it.en == w.en }
        if (has) cur.removeAll { it.en == w.en } else cur.add(w)
        val txt = cur.joinToString("\n") { x -> listOf(x.en, x.fr, x.bm).joinToString("\t") { it.replace("\t", " ").replace("\n", " ") } }
        sp.edit().putString("stars_$course", txt).apply()
        return !has
    }

    // ---- thème et rappel
    fun theme(): Int = sp.getInt("theme", 0)
    fun setTheme(v: Int) { sp.edit().putInt("theme", v).apply() }
    fun reminderOn(): Boolean = sp.getBoolean("remindOn", false)
    fun reminderHour(): Int = sp.getInt("remindHour", 18)
    fun setReminder(on: Boolean, hour: Int) { sp.edit().putBoolean("remindOn", on).putInt("remindHour", hour).apply() }
    fun studiedToday(): Boolean {
        val today = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US).format(java.util.Date())
        return (sp.getString("lastDay", "") ?: "") == today
    }

    // ---- packs de chapitres
    fun packOrder(): List<String> = (sp.getString("packorder", "") ?: "").split(",").filter { it.isNotBlank() }
    private fun savePackOrder(l: List<String>) { sp.edit().putString("packorder", l.joinToString(",")).apply() }
    fun addPackOrder(id: String) { val l = packOrder(); if (id !in l) savePackOrder(l + id) }
    fun removePackOrder(id: String) { savePackOrder(packOrder().filter { it != id }) }
    fun updateUrl(): String = sp.getString("updateUrl", "") ?: ""
    fun setUpdateUrl(v: String) { sp.edit().putString("updateUrl", v).apply() }
    fun autoUpdate(): Boolean = sp.getBoolean("autoUpdate", true)
    fun setAutoUpdate(v: Boolean) { sp.edit().putBoolean("autoUpdate", v).apply() }
    fun lastCheck(): String = sp.getString("lastCheck", "") ?: ""
    fun setLastCheck(v: String) { sp.edit().putString("lastCheck", v).apply() }

    // Télécharge dans le stockage privé de l'app. Retourne null si OK, sinon un message d'erreur.
    fun download(v: VideoItem, onProgress: (Int) -> Unit): String? {
        val dir = File(ctx.filesDir, "videos")
        dir.mkdirs()
        val part = File(dir, v.id + ".part")
        return try {
            val c = URL(v.url).openConnection() as HttpURLConnection
            c.connectTimeout = 15000
            c.readTimeout = 30000
            c.instanceFollowRedirects = true
            c.connect()
            if (c.responseCode !in 200..299) return "Erreur ${c.responseCode} : lien non valide."
            val ct = c.contentType ?: ""
            if (ct.startsWith("text/")) return "Ce lien est une page web, pas un fichier vidéo (.mp4)."
            val total = c.contentLengthLong
            c.inputStream.use { input ->
                part.outputStream().use { out ->
                    val buf = ByteArray(64 * 1024)
                    var done = 0L
                    var last = -1
                    while (true) {
                        val n = input.read(buf)
                        if (n < 0) break
                        out.write(buf, 0, n)
                        done += n
                        if (total > 0) {
                            val p = (done * 100 / total).toInt()
                            if (p != last) { last = p; onProgress(p) }
                        }
                    }
                }
            }
            if (!part.renameTo(file(v))) "Impossible d'enregistrer la vidéo."
            else null
        } catch (e: Exception) {
            part.delete()
            "Échec du téléchargement (internet ?)."
        }
    }
}

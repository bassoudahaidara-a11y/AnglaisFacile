package com.bassouda.anglais

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import org.json.JSONArray
import org.json.JSONObject
import androidx.compose.foundation.rememberScrollState
import androidx.compose.ui.platform.LocalContext

// Textes courts à lire et à écouter (phrase par phrase). Word.en = phrase ; Word.fr = traduction / explication.
data class Reading(val emoji: String, val title: String, val level: String, val sentences: List<Word>)

private fun s(en: String, fr: String = "") = Word(en, fr, fr)

// Un livre = un titre + des chapitres (textes). Les livres viennent de l'application ou des packs (clé « books »).
data class Book(
    val id: String, val emoji: String, val title: String, val author: String, val level: String,
    val chapters: List<Reading>, val builtin: Boolean = false, val packId: String = ""
)

fun booksOf(course: String): List<Book> {
    val built = Book(
        "builtin-$course", "📚", if (course == "fr") "Petites lectures" else "Short readings",
        "", "A1-A2", readingsOf(course), true
    )
    return listOf(built) + Packs.books(course)
}

// Découpe un texte collé en phrases ; une ligne « # Titre » commence un nouveau chapitre.
fun createBook(ctx: android.content.Context, store: Store, course: String, title: String, text: String): String {
    val chapters = JSONArray()
    var curTitle = title
    var cur = JSONArray()
    fun flush() {
        if (cur.length() > 0) chapters.put(JSONObject().put("title", curTitle).put("sentences", cur))
        cur = JSONArray()
    }
    for (line in text.lines()) {
        val l = line.trim()
        if (l.isEmpty()) continue
        if (l.startsWith("# ")) {
            flush()
            curTitle = l.removePrefix("# ").trim()
            continue
        }
        l.split(Regex("(?<=[.!?…])\\s+")).map { it.trim() }.filter { it.isNotEmpty() }.forEach {
            cur.put(JSONObject().put("en", it).put("fr", ""))
        }
    }
    flush()
    if (chapters.length() == 0) return "❌ Le texte est vide."
    val book = JSONObject().put("title", title).put("emoji", "📕").put("author", "").put("level", "").put("chapters", chapters)
    val root = JSONObject().put("id", "mybook-" + System.currentTimeMillis()).put("version", 1).put("course", course)
        .put("title", title).put("books", JSONArray().put(book))
    return Packs.install(ctx, store, root.toString())
}

fun readingsOf(course: String): List<Reading> = if (course == "fr") READINGS_FR else READINGS_EN

val READINGS_EN: List<Reading> = listOf(
    Reading("🌅", "My day", "A1", listOf(
        s("I wake up at six o'clock.", "Je me réveille à six heures."), s("I wash my face and brush my teeth.", "Je me lave le visage et je me brosse les dents."),
        s("I eat bread and drink tea for breakfast.", "Je mange du pain et je bois du thé au petit-déjeuner."), s("At seven, I go to work.", "À sept heures, je vais travailler."),
        s("I work in a shop at the market.", "Je travaille dans une boutique au marché."), s("At noon, I eat rice with my friends.", "À midi, je mange du riz avec mes amis."),
        s("In the evening, I go home and cook dinner.", "Le soir, je rentre et je prépare le dîner."), s("At ten o'clock, I go to bed.", "À dix heures, je vais me coucher."))),
    Reading("🛒", "At the market", "A1", listOf(
        s("Today I go to the market with my mother.", "Aujourd'hui je vais au marché avec ma mère."), s("The market is big and full of people.", "Le marché est grand et plein de monde."),
        s("We buy rice, tomatoes and onions.", "Nous achetons du riz, des tomates et des oignons."), s("A woman sells fresh fish.", "Une femme vend du poisson frais."),
        s("My mother asks, How much is the fish?", "Ma mère demande : combien coûte le poisson ?"), s("The woman says, Two thousand francs.", "La femme dit : deux mille francs."),
        s("My mother says, That is too expensive.", "Ma mère dit : c'est trop cher."), s("They agree on fifteen hundred francs, and everyone is happy.", "Elles se mettent d'accord sur mille cinq cents francs et tout le monde est content."))),
    Reading("👨‍👩‍👧", "My family", "A1", listOf(
        s("My name is Moussa and I live in Bamako.", "Je m'appelle Moussa et j'habite à Bamako."), s("I have a big family: two brothers and three sisters.", "J'ai une grande famille : deux frères et trois sœurs."),
        s("My father is a farmer and my mother is a teacher.", "Mon père est cultivateur et ma mère est enseignante."), s("My older brother works in a bank.", "Mon grand frère travaille dans une banque."),
        s("My little sister goes to school.", "Ma petite sœur va à l'école."), s("On Sundays we eat together.", "Le dimanche nous mangeons ensemble."),
        s("We talk, we laugh and we tell stories.", "Nous parlons, nous rions et nous racontons des histoires."), s("I love my family very much.", "J'aime beaucoup ma famille."))),
    Reading("🐇", "The hare and the lion", "A2", listOf(
        s("Once upon a time, a hungry lion lived in a big forest.", "Il était une fois un lion affamé qui vivait dans une grande forêt."), s("Every day he caught many animals.", "Chaque jour il attrapait beaucoup d'animaux."),
        s("The animals were afraid and went to see the wise hare.", "Les animaux avaient peur et allèrent voir le lièvre sage."), s("The hare said, I will help you.", "Le lièvre dit : je vais vous aider."),
        s("The next day, the hare arrived late at the lion's house.", "Le lendemain, le lièvre arriva en retard chez le lion."), s("The lion was very angry and shouted, Why are you late?", "Le lion était très en colère et cria : pourquoi es-tu en retard ?"),
        s("The hare answered, Another lion stopped me on the road.", "Le lièvre répondit : un autre lion m'a arrêté sur la route."), s("The lion said, Show me this lion!", "Le lion dit : montre-moi ce lion !"),
        s("The hare took him to a deep well.", "Le lièvre l'emmena près d'un puits profond."), s("The lion saw his face in the water and jumped in.", "Le lion vit son visage dans l'eau et sauta dedans."),
        s("The animals were free, and the hare was the hero.", "Les animaux étaient libres et le lièvre était le héros."), s("Moral: a clever mind is stronger than strong arms.", "Morale : un esprit rusé est plus fort que des bras puissants."))),
    Reading("✉️", "A letter to a friend", "A2", listOf(
        s("Dear Awa,", "Chère Awa,"), s("How are you? I hope you are well.", "Comment vas-tu ? J'espère que tu vas bien."),
        s("I am fine and I am studying English every day.", "Je vais bien et j'étudie l'anglais tous les jours."), s("Yesterday I learned fifty new words.", "Hier j'ai appris cinquante nouveaux mots."),
        s("Next month I will visit Bamako.", "Le mois prochain je viendrai à Bamako."), s("Can we meet at the market on Saturday?", "On peut se retrouver au marché samedi ?"),
        s("Please write to me soon.", "Écris-moi vite, s'il te plaît."), s("Best wishes, Moussa.", "Amitiés, Moussa."))),
    Reading("☀️", "The weather today", "A1", listOf(
        s("Today is a hot and sunny day.", "Aujourd'hui il fait chaud et il y a du soleil."), s("The sky is blue and there are no clouds.", "Le ciel est bleu et il n'y a pas de nuages."),
        s("The children are playing outside.", "Les enfants jouent dehors."), s("My mother says, Drink a lot of water.", "Ma mère dit : bois beaucoup d'eau."),
        s("In the evening, the wind comes and it is cooler.", "Le soir, le vent arrive et il fait plus frais."), s("Tomorrow it will rain, so I will stay at home.", "Demain il pleuvra, donc je resterai à la maison.")))
)

val READINGS_FR: List<Reading> = listOf(
    Reading("🌅", "Ma journée", "A1", listOf(
        s("Je me réveille à six heures.", "se réveiller : ouvrir les yeux"), s("Je me lave et je prends le petit-déjeuner.", "petit-déjeuner : repas du matin"),
        s("À sept heures, je vais au travail.", ""), s("Je travaille dans une boutique au marché.", ""), s("À midi, je mange du riz avec mes amis.", ""),
        s("L'après-midi, je vends des livres et des cahiers.", ""), s("Le soir, je rentre à la maison et je prépare le dîner.", ""), s("À dix heures, je me couche.", "se coucher : aller au lit"))),
    Reading("🛒", "Au marché", "A1", listOf(
        s("Aujourd'hui, je vais au marché avec ma mère.", ""), s("Le marché est grand et il y a beaucoup de monde.", ""), s("Nous achetons du riz, des tomates et des oignons.", ""),
        s("Une dame vend du poisson frais.", "frais : qui vient d'être pêché"), s("Ma mère demande : « C'est combien, le poisson ? »", ""), s("La dame répond : « Deux mille francs. »", ""),
        s("Ma mère dit : « C'est trop cher, pouvez-vous baisser le prix ? »", "baisser le prix : faire moins cher"), s("Elles se mettent d'accord et tout le monde est content.", ""))),
    Reading("🐇", "Le lièvre et le lion", "A2", listOf(
        s("Il était une fois un lion très affamé qui vivait dans une grande forêt.", "affamé : qui a très faim"), s("Chaque jour, il attrapait beaucoup d'animaux.", ""),
        s("Les animaux avaient peur et allèrent voir le lièvre, qui était très sage.", ""), s("Le lièvre leur dit : « Je vais vous aider. »", ""),
        s("Le lendemain, le lièvre arriva en retard chez le lion.", "le lendemain : le jour d'après"), s("Le lion, furieux, cria : « Pourquoi es-tu en retard ? »", "furieux : très en colère"),
        s("Le lièvre répondit : « Un autre lion m'a arrêté sur le chemin. »", ""), s("Le lion dit : « Montre-moi ce lion ! »", ""),
        s("Le lièvre l'emmena près d'un puits profond.", "un puits : trou avec de l'eau"), s("Le lion vit son visage dans l'eau et sauta dedans.", ""),
        s("Les animaux furent libres et le lièvre devint un héros.", ""), s("Moralité : l'intelligence vaut mieux que la force.", "moralité : la leçon de l'histoire"))),
    Reading("✉️", "Une lettre à un ami", "A2", listOf(
        s("Cher Moussa,", ""), s("Comment vas-tu ? J'espère que tu vas bien.", ""), s("Moi, je vais bien et j'étudie le français chaque jour.", ""),
        s("Hier, j'ai appris cinquante nouveaux mots.", ""), s("Le mois prochain, je viendrai te voir à Bamako.", ""), s("Est-ce que nous pouvons nous retrouver au marché samedi ?", ""),
        s("Écris-moi vite, s'il te plaît.", ""), s("Amitiés, Awa.", ""))),
    Reading("☀️", "La météo", "A1", listOf(
        s("Aujourd'hui, il fait chaud et il y a du soleil.", ""), s("Le ciel est bleu et il n'y a pas de nuages.", ""), s("Les enfants jouent dehors.", ""),
        s("Ma mère dit : « Bois beaucoup d'eau. »", ""), s("Le soir, le vent se lève et il fait plus frais.", ""), s("Demain, il va pleuvoir, donc je resterai à la maison.", "")))
)

@Composable
fun LibraryScreen(onBack: () -> Unit, go: (String) -> Unit, onOpen: (Int) -> Unit) {
    val course = LocalCourse.current
    val ctx = LocalContext.current
    val st = LocalStore.current
    val books = booksOf(course)
    var title by remember { mutableStateOf("") }
    var text by remember { mutableStateOf("") }
    var msg by remember { mutableStateOf("") }
    Page(T("📚 Livres", "📚 Gafew"), onBack) {
        Text(
            T("Des livres à lire et à écouter, phrase par phrase, mot par mot ou lentement. Tu peux ajouter autant de livres que tu veux.", "Gafe caman kalan ni lamɛn. I bɛ se ka gafe caman fara a kan."),
            color = SubText, modifier = Modifier.padding(bottom = 8.dp)
        )
        books.forEachIndexed { i, b ->
            Card(
                colors = CardDefaults.cardColors(containerColor = tint(Color.White)),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clip(RoundedCornerShape(16.dp)).clickable { onOpen(i) }
            ) {
                Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(48.dp).background(tint(Color(0xFFFFF3C4)), CircleShape), contentAlignment = Alignment.Center) { Text(b.emoji, fontSize = 26.sp) }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(b.title, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                        Text("${b.chapters.size} " + T("chapitre(s)", "chapitre") + (if (b.level.isNotBlank()) " · " + b.level else "") + (if (b.author.isNotBlank()) " · " + b.author else ""), color = SubText, fontSize = 13.sp)
                    }
                    Text("›", fontSize = 26.sp, color = Green)
                }
                if (!b.builtin) TextButton(onClick = { Packs.remove(ctx, st, b.packId); msg = "🗑 " + b.title }) { Text(T("Supprimer ce livre", "A bɔ")) }
            }
        }
        Sec(T("➕ Ajouter un livre", "➕ Gafe fara a kan"))
        Box1 {
            Text(
                T("Colle un texte dans la langue du cours (anglais ou français). L'application le découpe en phrases. Pour faire plusieurs chapitres, écris une ligne qui commence par # puis le titre du chapitre.",
                    "Sɛbɛn da yan. Chapitre caman kama, kuma la daminɛ ni # ye."),
                fontSize = 14.sp
            )
            OutlinedTextField(
                value = title, onValueChange = { title = it }, singleLine = true,
                label = { Text(T("Titre du livre", "Gafe tɔgɔ")) }, modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
            )
            OutlinedTextField(
                value = text, onValueChange = { text = it },
                label = { Text(T("Texte du livre", "Gafe sɛbɛn")) },
                modifier = Modifier.fillMaxWidth().padding(top = 6.dp).heightIn(min = 140.dp), maxLines = 14
            )
            Button(
                onClick = {
                    msg = createBook(ctx, st, course, title.trim().ifBlank { if (course == "fr") "Mon livre" else "My book" }, text)
                    if (msg.startsWith("✅")) { title = ""; text = "" }
                },
                enabled = text.isNotBlank(), modifier = Modifier.padding(top = 8.dp)
            ) { Text(T("Créer le livre", "Gafe da")) }
            if (msg.isNotEmpty()) Text(msg, modifier = Modifier.padding(top = 6.dp))
        }
        OutlinedButton(onClick = { go("packs") }, modifier = Modifier.fillMaxWidth().padding(top = 6.dp)) {
            Text("📦 " + T("Importer un fichier livre (.json)", "Gafe fichier (.json) don"))
        }
        Spacer(Modifier.height(20.dp))
    }
}

@Composable
fun BookScreen(bookIdx: Int, onBack: () -> Unit, onOpen: (Int) -> Unit) {
    val course = LocalCourse.current
    val books = booksOf(course)
    val b = books[bookIdx.coerceIn(0, books.size - 1)]
    Page("${b.emoji} ${b.title}", onBack) {
        if (b.author.isNotBlank()) Text(b.author, color = SubText, modifier = Modifier.padding(bottom = 6.dp))
        b.chapters.forEachIndexed { i, r ->
            Card(
                colors = CardDefaults.cardColors(containerColor = tint(Color.White)),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clip(RoundedCornerShape(16.dp)).clickable { onOpen(i) }
            ) {
                Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(44.dp).background(tint(Color(0xFFE8F5E9)), CircleShape), contentAlignment = Alignment.Center) { Text(r.emoji, fontSize = 22.sp) }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("${i + 1}. ${r.title}", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text("${r.sentences.size} " + T("phrases", "kuma") + (if (r.level.isNotBlank()) " · " + r.level else ""), color = SubText, fontSize = 13.sp)
                    }
                    Text("›", fontSize = 26.sp, color = Green)
                }
            }
        }
    }
}

@Composable
fun ReadingScreen(sp: Speaker, bookIdx: Int, readIdx: Int, onBack: () -> Unit) {
    val course = LocalCourse.current
    val bm = LocalLang.current == "bm"
    val books = booksOf(course)
    val b = books[bookIdx.coerceIn(0, books.size - 1)]
    val r = b.chapters[readIdx.coerceIn(0, b.chapters.size - 1)]
    var playIdx by remember(course, bookIdx, readIdx) { mutableStateOf(-1) }
    var playWord by remember(course, bookIdx, readIdx) { mutableStateOf(-1) }
    var run by remember(course, bookIdx, readIdx) { mutableStateOf(0) }
    var mode by remember { mutableStateOf(1) } // 0 normal, 1 lent, 2 mot par mot
    var shown by remember(course, bookIdx, readIdx) { mutableStateOf(setOf<Int>()) }
    var showAll by remember(course, bookIdx, readIdx) { mutableStateOf(false) }

    LaunchedEffect(run) {
        if (run > 0) {
            if (mode == 2) {
                for (i in r.sentences.indices) {
                    playIdx = i
                    playWord = -1
                    sp.wordByWord(r.sentences[i].en, course, 0.6f) { playWord = it }
                    delay(500)
                }
            } else {
                val texts = r.sentences.map { it.en }
                sp.readAll(texts, course, if (mode == 1) 0.6f else 0.85f, sp.pauseMs, { k -> playIdx = k; playWord = -1 }) { k, pos ->
                    playIdx = k
                    playWord = sp.wordIndex(texts[k], course, pos)
                }
            }
            playIdx = -1
            playWord = -1
        }
    }

    Page("${r.emoji} ${r.title}", onBack) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (playIdx < 0) Button(onClick = { run++ }) { Text(T("▶ Tout lire", "▶ A bɛɛ kalan")) }
            else Button(onClick = { run = 0; sp.stop(); playIdx = -1; playWord = -1 }, colors = ButtonDefaults.buttonColors(containerColor = Red)) { Text("⏹ " + T("Arrêter", "A dabila")) }
            Spacer(Modifier.width(8.dp))
            OutlinedButton(onClick = { showAll = !showAll }) { Text(if (showAll) T("Cacher le sens", "A kɔrɔ dogo") else T("Voir le sens", "A kɔrɔ jira")) }
        }
        Row(Modifier.padding(top = 6.dp)) {
            Choice(mode == 0, "🙂 " + T("Normal", "Cogo ɲuman")) { mode = 0 }
            Choice(mode == 1, "🐢 " + T("Lent", "Lafiya")) { mode = 1 }
            Choice(mode == 2, "🔡 " + T("Mot par mot", "Kuma kuma")) { mode = 2 }
        }
        Spacer(Modifier.height(6.dp))
        r.sentences.forEachIndexed { i, snt ->
            PhraseCard(
                snt, bm, sp, showMeaning = showAll || i in shown,
                active = i == playIdx, activeWord = playWord,
                onToggle = { shown = if (i in shown) shown - i else shown + i }
            )
        }
        Spacer(Modifier.height(20.dp))
    }
}

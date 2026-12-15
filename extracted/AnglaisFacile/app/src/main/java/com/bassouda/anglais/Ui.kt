package com.bassouda.anglais

import android.app.Activity
import android.content.Intent
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

val Green = Color(0xFF1B7F3B)
val Gold = Color(0xFFFCD116)
val Red = Color(0xFFCE1126)
val LocalLang = compositionLocalOf { "fr" }     // langue des explications : fr / bm
val LocalCourse = compositionLocalOf { "en" }   // cours : en / fr

@Composable
fun T(fr: String, bm: String): String = if (LocalLang.current == "bm") bm else fr

fun chapsOf(course: String): List<Chapter> {
    val base = if (course == "fr") CHAPTERS_FR else CHAPTERS
    val extra = Packs.chapters(course)
    return if (Packs.hideBuiltin && extra.isNotEmpty()) extra else base + extra
}

val Cream = Color(0xFFFFFBF0)
val GreenDark = Color(0xFF0F5C28)
val LocalDark = compositionLocalOf { false }
val SubText: Color @Composable get() = MaterialTheme.colorScheme.onSurfaceVariant

@Composable
fun tint(c: Color): Color = if (LocalDark.current) lerp(c, Color(0xFF1B1B1B), 0.85f) else c

@Composable
fun Page(title: String, onBack: (() -> Unit)?, scroll: Boolean = true, header: Boolean = true, content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        if (header) {
            Row(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
                    .background(Brush.horizontalGradient(listOf(GreenDark, Green)))
                    .statusBarsPadding().padding(horizontal = 6.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (onBack != null) TextButton(onClick = onBack) { Text("←", color = Color.White, fontSize = 24.sp) } else Spacer(Modifier.width(12.dp))
                Text(title, fontSize = 19.sp, fontWeight = FontWeight.Bold, color = Color.White, modifier = Modifier.weight(1f))
            }
        }
        val base = if (scroll) Modifier.weight(1f).verticalScroll(rememberScrollState()) else Modifier.weight(1f)
        Column(base.padding(14.dp).navigationBarsPadding(), content = content)
    }
}

@Composable
fun Box1(color: Color = Color.White, content: @Composable ColumnScope.() -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = tint(color)),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp)
    ) { Column(Modifier.padding(14.dp), content = content) }
}

@Composable
fun Sec(text: String) {
    Text(text, fontSize = 17.sp, fontWeight = FontWeight.Bold, color = Green, modifier = Modifier.padding(top = 14.dp, bottom = 4.dp))
}

@Composable
fun Big(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick, shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).heightIn(min = 56.dp)
    ) { Text(text, fontSize = 17.sp, fontWeight = FontWeight.Medium, textAlign = TextAlign.Start, modifier = Modifier.fillMaxWidth()) }
}

fun chTitle(c: Chapter, bm: Boolean) = if (bm) c.bm else c.fr

// ------------------------------------------------------------------ Accueil
@Composable
fun CourseCard(flag: String, title: String, sub: String, color: Color, onClick: () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp).clip(RoundedCornerShape(22.dp)).clickable(onClick = onClick)
    ) {
        Row(
            Modifier.background(Brush.horizontalGradient(listOf(color, color.copy(alpha = 0.72f)))).padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(Modifier.size(58.dp).background(Color.White.copy(alpha = 0.25f), CircleShape), contentAlignment = Alignment.Center) { Text(flag, fontSize = 32.sp) }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(title, color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                Text(sub, color = Color.White.copy(alpha = 0.9f), fontSize = 14.sp)
            }
            Text("›", color = Color.White, fontSize = 32.sp)
        }
    }
}

@Composable
fun HeroChip(text: String) {
    Box(Modifier.background(Color.White.copy(alpha = 0.22f), RoundedCornerShape(50)).padding(horizontal = 12.dp, vertical = 6.dp)) {
        Text(text, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
fun Home(sp: Speaker, lang: String, setLang: (String) -> Unit, streak: Int, go: (String) -> Unit, pick: (String) -> Unit) {
    val st = LocalStore.current
    val wotd = remember(Packs.version) {
        val day = java.util.Calendar.getInstance().get(java.util.Calendar.DAY_OF_YEAR)
        listOf("en", "fr").mapNotNull { c ->
            val ws = chapsOf(c).flatMap { it.words }.filter { it.en.length in 3..16 && it.en.none { ch -> ch == '–' || ch == '[' } }
            if (ws.isEmpty()) null else c to ws[(day * 7) % ws.size]
        }
    }
    val enDone = chapsOf("en").indices.count { st.done("en", it) }
    val frDone = chapsOf("fr").indices.count { st.done("fr", it) }
    val inf = rememberInfiniteTransition(label = "hero")
    val bob by inf.animateFloat(0f, -9f, infiniteRepeatable(tween(900), RepeatMode.Reverse), label = "owl")
    Page("", null, header = false) {
        Box(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(26.dp))
                .background(Brush.linearGradient(listOf(GreenDark, Green, Color(0xFF2E9E57)))).padding(20.dp)
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("🦉", fontSize = 56.sp, modifier = Modifier.offset(y = bob.dp))
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Text("Langues Facile", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.ExtraBold)
                        Text(T("Anglais + Français · gratuit · sans internet", "Angilɛkan + Faransikan · fɛn t'a la"), color = Color.White.copy(alpha = 0.92f), fontSize = 13.sp)
                    }
                }
                Spacer(Modifier.height(12.dp))
                Row {
                    HeroChip("🔥 $streak " + T("jour(s)", "don"))
                    Spacer(Modifier.width(8.dp))
                    HeroChip("✅ ${enDone + frDone} " + T("chapitres vus", "chapitre ye"))
                    Spacer(Modifier.width(8.dp))
                    HeroChip("⚡ ${st.xp("en") + st.xp("fr")} XP")
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        CourseCard("🇬🇧", T("Cours d'anglais", "Angilɛkan kalan"),
            "${chapsOf("en").size} " + T("chapitres", "chapitre") + "  ·  ✅ $enDone", Green) { pick("en") }
        CourseCard("🇫🇷", T("Cours de français", "Faransikan kalan"),
            "${chapsOf("fr").size} " + T("chapitres", "chapitre") + "  ·  ✅ $frDone", Color(0xFF283593)) { pick("fr") }
        if (wotd.isNotEmpty()) Box1(Color(0xFFFFF8E1)) {
            Text("💡 " + T("Mot du jour (touche pour écouter)", "Don kuma (digi ka lamɛn)"), fontWeight = FontWeight.Bold)
            wotd.forEach { (c, w) ->
                Text(
                    (if (c == "fr") "🇫🇷 " else "🇬🇧 ") + w.en + " — " + (if (lang == "bm") w.bm else w.fr),
                    fontSize = 17.sp, modifier = Modifier.fillMaxWidth().clickable { sp.say(w.en, c) }.padding(vertical = 5.dp)
                )
            }
        }
        Box1 {
            Text(T("Les explications en :", "Ɲɛfɔli kan :"), fontWeight = FontWeight.Bold)
            Row(Modifier.padding(top = 8.dp)) {
                if (lang == "fr") Button(onClick = {}) { Text("Français") } else OutlinedButton(onClick = { setLang("fr") }) { Text("Français") }
                Spacer(Modifier.width(10.dp))
                if (lang == "bm") Button(onClick = {}) { Text("Bamanankan") } else OutlinedButton(onClick = { setLang("bm") }) { Text("Bamanankan") }
            }
        }
        Row(Modifier.fillMaxWidth().padding(top = 4.dp)) {
            OutlinedButton(onClick = { go("settings") }, modifier = Modifier.weight(1f).padding(end = 4.dp)) { Text("⚙️ " + T("Réglages", "Sigili")) }
            OutlinedButton(onClick = { go("packs") }, modifier = Modifier.weight(1f).padding(start = 4.dp)) { Text("📦 Packs") }
        }
        Row(Modifier.fillMaxWidth()) {
            OutlinedButton(onClick = { go("stats") }, modifier = Modifier.weight(1f).padding(end = 4.dp)) { Text("📊 " + T("Progrès", "Ɲɛtaa")) }
            OutlinedButton(onClick = { go("search") }, modifier = Modifier.weight(1f).padding(start = 4.dp)) { Text("🔍 " + T("Chercher", "Ɲini")) }
        }
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
fun RowScope.Tile(emoji: String, label: String, color: Color, onClick: () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = tint(color)),
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.weight(1f).padding(5.dp).defaultMinSize(minHeight = 110.dp).clip(RoundedCornerShape(18.dp)).clickable(onClick = onClick)
    ) {
        Column(
            Modifier.fillMaxSize().padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center
        ) {
            Box(Modifier.size(52.dp).background(tint(Color.White), CircleShape), contentAlignment = Alignment.Center) { Text(emoji, fontSize = 28.sp) }
            Spacer(Modifier.height(6.dp))
            Text(label, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun Menu(onBack: () -> Unit, go: (String) -> Unit, onContinue: (Int) -> Unit) {
    val course = LocalCourse.current
    val st = LocalStore.current
    val bm = LocalLang.current == "bm"
    val chaps = chapsOf(course)
    val n = chaps.size
    val done = (0 until n).count { st.done(course, it) }
    val last = st.last(course)
    val due = remember(course, Packs.version) { st.dueCount(course, chaps.flatMap { it.words }.distinctBy { it.en }) }
    Page(if (course == "fr") "🇫🇷 " + T("Cours de français", "Faransikan kalan") else "🇬🇧 " + T("Cours d'anglais", "Angilɛkan kalan"), onBack) {
        Box1 {
            Text(T("Ta progression : $done / $n chapitres vus", "I ka ɲɛtaa : $done / $n chapitre ye"), fontWeight = FontWeight.Bold)
            LinearProgressIndicator(progress = { if (n == 0) 0f else done / n.toFloat() }, modifier = Modifier.fillMaxWidth().padding(top = 8.dp))
        }
        CourseCard("🛤️", T("Parcours (comme un jeu)", "Sira (i n'a fɔ tulon)"), T("Niveau " + (st.xp(course) / 100 + 1) + " · exercices courts · étoiles · XP", "Niveau " + (st.xp(course) / 100 + 1)), Color(0xFF58CC02)) { go("path") }
        if (last in 0 until n) {
            Box1(Color(0xFFFFF3C4)) {
                Text(
                    "▶  " + T("Continuer : ", "A kɔ taa : ") + chTitle(chaps[last], bm),
                    fontWeight = FontWeight.Bold, fontSize = 16.sp,
                    modifier = Modifier.fillMaxWidth().clickable { onContinue(last) }.padding(4.dp)
                )
            }
        }
        Row { Tile("📚", T("Chapitres", "Chapitre"), Color(0xFFE8F5E9)) { go("chapters") }; Tile("🎤", T("Parler", "Kuma"), Color(0xFFFFF3C4)) { go("pickVocal") } }
        Row { Tile("🧠", T("Révision du jour", "Kalan kokura") + (if (due > 0) " ($due)" else ""), Color(0xFFE8F5E9)) { go("review") }; Tile("🗣️", T("Prononciation", "Kan fɔli"), Color(0xFFFFF3C4)) { go("pickSpeak") } }
        Row { Tile("❓", T("Questions", "Ɲininkali"), Color(0xFFE3F2FD)) { go("quiz") }; Tile("✍️", T("Écrire", "Sɛbɛn"), Color(0xFFFCE4EC)) { go("write") } }
        Row { Tile("🎬", "Animations", Color(0xFFF3E5F5)) { go("pickAnim") }; Tile("🃏", T("Cartes de mots", "Kuma kartiw"), Color(0xFFE0F7FA)) { go("flashAll") } }
        Row { Tile("🔤", "Conjugaison", Color(0xFFFFF8E1)) { go("conj") }; Tile("🎮", T("Jeux", "Tulonw"), Color(0xFFE8F5E9)) { go("games") } }
        Row { Tile("🏁", T("Examen final", "Examen laban"), Color(0xFFFFEBEE)) { go("exam") }; Tile("🎥", T("Vidéos", "Vidéo"), Color(0xFFE3F2FD)) { go("videosAll") } }
        Row { Tile("🔍", T("Chercher", "Ɲini"), Color(0xFFF3E5F5)) { go("search") }; Tile("📊", T("Progrès", "Ɲɛtaa"), Color(0xFFE0F7FA)) { go("stats") } }
        Row { Tile("📚", T("Livres", "Gafew"), Color(0xFFFFF3C4)) { go("library") }; Tile("📦", "Packs", Color(0xFFE8F5E9)) { go("packs") } }
        Row { Tile("⭐", T("Mon carnet", "N ka kɛnɛya"), Color(0xFFFFF8E1)) { go("notebook") }; Tile("⚙️", T("Réglages", "Sigili"), Color(0xFFE3F2FD)) { go("settings") } }
    }
}

@Composable
fun Picker(title: String, onBack: () -> Unit, onAdd: (() -> Unit)? = null, onPick: (Int) -> Unit) {
    val bm = LocalLang.current == "bm"
    val course = LocalCourse.current
    val st = LocalStore.current
    val chaps = chapsOf(course)
    Page(title, onBack) {
        if (onAdd != null) OutlinedButton(onClick = onAdd, modifier = Modifier.fillMaxWidth().padding(bottom = 6.dp)) { Text("➕ " + T("Ajouter des chapitres (packs)", "Chapitre kura fara a kan")) }
        chaps.forEachIndexed { i, c ->
            val b = st.best(course, i)
            val done = st.done(course, i)
            Card(
                colors = CardDefaults.cardColors(containerColor = tint(Color.White)),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clip(RoundedCornerShape(16.dp)).clickable { onPick(i) }
            ) {
                Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier.size(46.dp).background(tint(if (done) Color(0xFFC8E6C9) else Color(0xFFFFF3C4)), CircleShape),
                        contentAlignment = Alignment.Center
                    ) { Text(c.emoji, fontSize = 24.sp) }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("${i + 1}. ${chTitle(c, bm)}", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text(
                            (if (done) "✅ " + T("vu", "ye") else T("à faire", "a kɛ")) + (if (b >= 0) "   ⭐ $b%" else ""),
                            color = SubText, fontSize = 13.sp
                        )
                    }
                    Text("›", fontSize = 26.sp, color = Green)
                }
            }
        }
    }
}

// ------------------------------------------------------------------ Leçon
@Composable
fun WordRow(w: Word, bm: Boolean, sp: Speaker) {
    val course = LocalCourse.current
    Row(
        Modifier.fillMaxWidth().clickable { sp.say(w.en, course) }.padding(vertical = 7.dp, horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("🔊 ${w.en}", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
        Text(if (bm) w.bm else w.fr, color = SubText, modifier = Modifier.weight(1f))
    }
    Box(Modifier.fillMaxWidth().height(1.dp).background(Color(0xFFE0E0E0)))
}

@Composable
fun Lesson(c: Chapter, idx: Int, sp: Speaker, onBack: () -> Unit, go: (String) -> Unit) {
    var detail by remember { mutableStateOf<Word?>(null) }
    val course = LocalCourse.current
    val store = LocalStore.current
    LaunchedEffect(course, idx) { store.setDone(course, idx); store.setLast(course, idx) }
    val bm = LocalLang.current == "bm"
    Page("${c.emoji} ${chTitle(c, bm)}", onBack) {
        Box1 { Text(if (bm) c.explBm else c.explFr) }
        Sec(T("📏 Les règles", "📏 Sariyaw"))
        c.rules.forEach { Box1 { Text(if (bm) it.bm else it.fr) } }
        Sec(if (course == "en") T("🇫🇷↔🇬🇧 Différence avec le français", "🇫🇷↔🇬🇧 Danfara ni faransikan ye")
        else T("⚠️ Erreurs à éviter", "⚠️ Fili minnu ka kan ka bila"))
        c.diff.forEach { Box1(Color(0xFFFFF8E1)) { Text(if (bm) it.bm else it.fr) } }
        Sec(T("🔤 Mots (touche pour écouter)", "🔤 Kumaw (digi ka lamɛn)"))
        c.words.forEach { WordCard(it, bm, sp) { w -> detail = w } }
        Sec("💬 Phrases")
        c.phrases.forEach { PhraseCard(it, bm, sp) }
        Spacer(Modifier.height(10.dp))
        Big("🎬  Animation") { go("anim") }
        Big("🎤  " + T("Parler (jeu de rôle)", "Kuma")) { go("vocal") }
        Big("🗣️  " + T("Prononciation (mot par mot)", "Kan fɔli")) { go("speak") }
        Big("🎯  " + T("S'entraîner (exercices façon jeu)", "Baara (tulon cogo)")) { go("practice") }
        Big("❓  Quiz") { go("quiz") }
        Big("🃏  " + T("Cartes de mots", "Kuma kartiw")) { go("flashChap") }
        Big("🎥  " + T("Vidéos de ce chapitre", "Vidéo")) { go("videosChap") }
        Big("✍️  " + T("Écrire", "Sɛbɛn")) { go("write") }
        Spacer(Modifier.height(20.dp))
        detail?.let { d ->
            WordDialog(d, c.phrases.filter { it.en.contains(d.en, ignoreCase = true) }.take(3), bm, sp) { detail = null }
        }
    }
}

@Composable
fun Trophy(score: Int, total: Int) {
    var appear by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { appear = true }
    val sc by animateFloatAsState(if (appear) 1f else 0.2f, spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow), label = "trophy")
    val inf = rememberInfiniteTransition(label = "confetti")
    val up by inf.animateFloat(0f, -14f, infiniteRepeatable(tween(700), RepeatMode.Reverse), label = "up")
    val pct = if (total == 0) 0 else score * 100 / total
    Column(Modifier.fillMaxWidth().padding(vertical = 10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("🎉", fontSize = 34.sp, modifier = Modifier.offset(y = up.dp))
            Text("🏆", fontSize = 84.sp, modifier = Modifier.scale(sc))
            Text("🎊", fontSize = 34.sp, modifier = Modifier.offset(y = (-up).dp))
        }
        Text("$score / $total", fontSize = 30.sp, fontWeight = FontWeight.ExtraBold)
        Text(
            when {
                pct >= 80 -> "⭐⭐⭐ " + T("Excellent !", "A ɲi kosɛbɛ !")
                pct >= 50 -> "⭐⭐ " + T("Bien !", "A ɲi !")
                else -> "⭐ " + T("Courage, recommence !", "Dusu, segin !")
            }, fontSize = 18.sp
        )
    }
}

@Composable
fun Toggle(on: Boolean, label: String, onClick: () -> Unit) {
    if (on) Button(onClick = onClick, contentPadding = PaddingValues(horizontal = 12.dp)) { Text(label, fontSize = 13.sp) }
    else OutlinedButton(onClick = onClick, contentPadding = PaddingValues(horizontal = 12.dp)) { Text(label, fontSize = 13.sp) }
    Spacer(Modifier.width(6.dp))
}

// ------------------------------------------------------------------ Questions (écoute)
@Composable
fun QuizScreen(sp: Speaker, chap: Int, onBack: () -> Unit, limit: Int = 0) {
    val course = LocalCourse.current
    val store = LocalStore.current
    val chaps = chapsOf(course)
    var seed by remember { mutableStateOf(0) }
    val pool = remember(course, chap, seed) {
        (if (chap >= 0) chaps[chap].quiz else chaps.flatMap { it.quiz }).shuffled().let { if (limit > 0) it.take(limit) else it }
    }
    var i by remember(course, chap, seed) { mutableStateOf(0) }
    var picked by remember(course, chap, seed) { mutableStateOf(-1) }
    var score by remember(course, chap, seed) { mutableStateOf(0) }
    var showText by remember(course, chap, seed) { mutableStateOf(false) }

    Page(if (limit > 0) T("🏁 Examen final", "🏁 Examen laban") else T("❓ Questions : écoute et réponds", "❓ Ɲininkali : lamɛn ka jaabi"), onBack) {
        if (i >= pool.size) {
            LaunchedEffect(seed) { if (chap >= 0) store.saveBest(course, chap, score * 100 / maxOf(pool.size, 1)) }
            Trophy(score, pool.size)
            Text(T("Bravo ! Recommence pour t'améliorer.", "Bravo ! A segin ka i yɛrɛ ɲɛnabɔ."))
            Big(T("🔁 Recommencer", "🔁 Segin")) { seed++ }
        } else {
            val qz = pool[i]
            LaunchedEffect(i, seed) { sp.say(qz.q, course) }
            Text("${i + 1} / ${pool.size}   ⭐ $score", color = SubText)
            Box1 {
                Button(onClick = { sp.say(qz.q, course) }) { Text(T("🔊 Écouter la question", "🔊 Ɲininkali lamɛn")) }
                if (showText) Text(qz.q, fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 8.dp))
                else TextButton(onClick = { showText = true }) { Text(T("👁 Voir le texte", "👁 Sɛbɛn filɛ")) }
            }
            qz.opts.forEachIndexed { k, o ->
                val col = when {
                    picked < 0 -> MaterialTheme.colorScheme.primary
                    k == qz.ans -> Color(0xFF2E7D32)
                    k == picked -> Color(0xFFC62828)
                    else -> Color(0xFF9E9E9E)
                }
                Button(
                    onClick = {
                        if (picked < 0) {
                            picked = k
                            if (k == qz.ans) score++
                            sp.say(o, course)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = col),
                    modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp)
                ) { Text(o, fontSize = 16.sp) }
            }
            if (picked >= 0) {
                Spacer(Modifier.height(8.dp))
                Text(if (picked == qz.ans) "✅ Bravo !" else "❌ " + T("Pas tout à fait.", "Ayi, a ma ɲi."), fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(qz.why)
                Big(T("Suivant →", "A kɔ →")) { i++; picked = -1; showText = false }
            }
        }
    }
}

// ------------------------------------------------------------------ Mode écrit
@Composable
fun WriteScreen(sp: Speaker, chap: Int, onBack: () -> Unit) {
    val course = LocalCourse.current
    val chaps = chapsOf(course)
    val phrases = remember(course, chap) {
        (if (chap >= 0) chaps[chap].phrases else chaps.flatMap { it.phrases }).shuffled()
    }
    var mode by remember { mutableStateOf(0) }
    var idx by remember { mutableStateOf(0) }
    var text by remember { mutableStateOf("") }
    var checked by remember { mutableStateOf(false) }
    var res by remember { mutableStateOf<Corrector.Result?>(null) }
    val p = phrases[idx % phrases.size]

    Page(T("✍️ Mode écrit", "✍️ Sɛbɛnni"), onBack) {
        Row {
            if (mode == 0) Button(onClick = {}) { Text(if (course == "fr") T("Dictée", "Dictée") else T("Traduction", "Tafa")) }
            else OutlinedButton(onClick = { mode = 0; text = ""; checked = false }) { Text(if (course == "fr") "Dictée" else T("Traduction", "Tafa")) }
            Spacer(Modifier.width(8.dp))
            if (mode == 1) Button(onClick = {}) { Text(T("Écriture libre", "Sɛbɛnni yɛrɛ")) }
            else OutlinedButton(onClick = { mode = 1; text = ""; res = null }) { Text(T("Écriture libre", "Sɛbɛnni yɛrɛ")) }
        }
        Spacer(Modifier.height(10.dp))

        if (mode == 0) {
            if (course == "en") {
                Text(T("Traduis en anglais :", "A tafa angilɛkan na :"), color = SubText)
                Box1 { Text(p.fr, fontSize = 20.sp, fontWeight = FontWeight.Bold) }
            } else {
                Text(T("Dictée : écoute, puis écris la phrase sans faute (accents compris).", "Dictée : lamɛn, ka sɛbɛn fili tɛ (accent fana)."), color = SubText)
                Button(onClick = { sp.say(p.en, course) }) { Text(T("🔊 Écouter la phrase", "🔊 Lamɛn")) }
            }
        } else {
            Text(
                if (course == "en") T("Écris une phrase en anglais. Je corrige tes fautes.", "Angilɛkan na sɛbɛn. N bɛ i ka fili ɲɛnabɔ.")
                else T("Écris une phrase en français. Je corrige tes fautes.", "Faransikan na sɛbɛn. N bɛ i ka fili ɲɛnabɔ."),
                color = SubText
            )
        }
        OutlinedTextField(
            value = text, onValueChange = { text = it },
            label = { Text(T("Ta phrase", "I ka sɛbɛn")) },
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        )
        if (mode == 0) {
            if (!checked) {
                Button(onClick = { checked = true }, enabled = text.isNotBlank()) { Text(T("Vérifier", "Lajɛ")) }
            } else {
                val ok = if (course == "en") Tools.expandEn(text) == Tools.expandEn(p.en)
                else Tools.norm(text, true) == Tools.norm(p.en, true)
                if (ok) Text("✅ " + T("Parfait !", "A ɲi kosɛbɛ !"), fontSize = 20.sp, fontWeight = FontWeight.Bold)
                else {
                    Text("❌ " + T("Phrase attendue :", "Sɛbɛn kɔrɔ :"), fontWeight = FontWeight.Bold)
                    Box1(Color(0xFFE8F5E9)) { Text(p.en, fontSize = 18.sp) }
                    Corrector.check(text, course).notes.forEach { Text("• $it", modifier = Modifier.padding(vertical = 2.dp)) }
                }
                Row {
                    Button(onClick = { sp.say(p.en, course) }) { Text("🔊") }
                    Spacer(Modifier.width(8.dp))
                    Button(onClick = { idx++; text = ""; checked = false }) { Text(T("Suivante →", "A kɔ →")) }
                }
            }
        } else {
            Button(onClick = { res = Corrector.check(text, course) }, enabled = text.isNotBlank()) { Text(T("Corriger", "Ɲɛnabɔ")) }
            res?.let { r ->
                Spacer(Modifier.height(8.dp))
                if (r.notes.isEmpty()) Text("✅ " + T("Aucune faute trouvée !", "Fili si ma sɔrɔ !"), fontWeight = FontWeight.Bold, fontSize = 18.sp)
                else {
                    Text(T("Version corrigée :", "Sɛbɛn ɲuman :"), fontWeight = FontWeight.Bold)
                    Box1(Color(0xFFE8F5E9)) { Text(r.fixed, fontSize = 18.sp) }
                    r.notes.forEach { Text("• $it", modifier = Modifier.padding(vertical = 2.dp)) }
                }
                Button(onClick = { sp.say(r.fixed, course) }) { Text(T("🔊 Écouter", "🔊 Lamɛn")) }
            }
            Spacer(Modifier.height(8.dp))
            Text(
                T("Le correcteur connaît les fautes les plus fréquentes. Il ne voit pas tout : relis toujours ta phrase.",
                    "Correcteur bɛ fili caman lɔn, nka a tɛ fɛn bɛɛ ye. I ka sɛbɛn kalan tuma wɛrɛ."),
                color = SubText, fontSize = 13.sp
            )
        }
        Spacer(Modifier.height(20.dp))
    }
}

// ------------------------------------------------------------------ Mode vocal (jeu de rôle)
@Composable
fun VocalScreen(sp: Speaker, chap: Int, onBack: () -> Unit) {
    val course = LocalCourse.current
    val bm = LocalLang.current == "bm"
    val c = chapsOf(course)[chap]
    val d = c.dialogue
    var step by remember(course, chap) { mutableStateOf(0) }
    var heard by remember(course, chap) { mutableStateOf("") }
    var score by remember(course, chap) { mutableStateOf(-1) }
    var missing by remember(course, chap) { mutableStateOf(listOf<String>()) }
    var error by remember(course, chap) { mutableStateOf(false) }

    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { r ->
        if (r.resultCode == Activity.RESULT_OK && step < d.size) {
            val list = r.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            heard = list?.firstOrNull() ?: ""
            val (s, m) = Tools.similarity(heard, d[step].en)
            score = s
            missing = m
        }
    }
    val listen: () -> Unit = {
        error = false
        val i = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, if (course == "fr") "fr-FR" else "en-US")
            putExtra(RecognizerIntent.EXTRA_PROMPT, if (course == "fr") "Parle en français" else "Speak English")
        }
        try { launcher.launch(i) } catch (e: Exception) { error = true }
    }

    LaunchedEffect(step, course, chap) {
        if (step < d.size && d[step].who == 0) {
            sp.sayAwait(d[step].en, course, 1f, 0.85f, d[step].who)
            delay(300)
            step++
        }
    }

    Page("🎤 ${c.emoji} ${chTitle(c, bm)}", onBack) {
        Text(
            T("Jeu de rôle : l'application parle, puis c'est ton tour. Parle fort et doucement.",
                "Jeu de rôle : application bɛ kuma, o kɔ i ka tuma don. Kuma ka ɲɛ."),
            color = SubText
        )
        Spacer(Modifier.height(8.dp))
        for (k in 0 until minOf(step, d.size)) {
            val mine = d[k].who == 1
            Row(Modifier.fillMaxWidth(), horizontalArrangement = if (mine) Arrangement.End else Arrangement.Start) {
                Box(
                    Modifier.padding(vertical = 3.dp)
                        .background(tint(if (mine) Color(0xFFDCEDC8) else Color(0xFFE3F2FD)), RoundedCornerShape(14.dp))
                        .padding(10.dp)
                ) { Text(d[k].en) }
            }
        }
        if (step >= d.size) {
            Spacer(Modifier.height(12.dp))
            Text("🎉 " + T("Bravo, tu as fini ce dialogue !", "Bravo, i ye nin kuma ban !"), fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Big(T("🔁 Recommencer", "🔁 Segin")) { step = 0; heard = ""; score = -1 }
        } else if (d[step].who == 1) {
            Spacer(Modifier.height(10.dp))
            Text(T("À toi de dire :", "I ka kuma ye nin ye :"), fontWeight = FontWeight.Bold)
            Box1(Color(0xFFFFF8E1)) { Text(d[step].en, fontSize = 20.sp, fontWeight = FontWeight.Bold) }
            Row {
                Button(onClick = { sp.say(d[step].en, course) }) { Text(T("🔊 Écouter", "🔊 Lamɛn")) }
                Spacer(Modifier.width(8.dp))
                Button(onClick = { listen() }) { Text(T("🎤 Parler", "🎤 Kuma")) }
            }
            if (error) Text(T("Le micro Google n'est pas disponible. Installe/active l'app Google.", "Google micro tɛ yen. Google app sigi."), color = Red)
            if (score >= 0) {
                Spacer(Modifier.height(8.dp))
                Text("🗣 « $heard »")
                Text(
                    when {
                        score >= 80 -> "✅ " + T("Très bien ! ($score %)", "A ɲi kosɛbɛ ! ($score %)")
                        score >= 50 -> "🙂 " + T("Presque ! ($score %) Réessaie.", "A bɛ gɛrɛ ! ($score %) I ka segin.")
                        else -> "🔁 " + T("Écoute encore et répète. ($score %)", "I ka a lamɛn tuma wɛrɛ ka segin. ($score %)")
                    },
                    fontWeight = FontWeight.Bold, fontSize = 18.sp
                )
                if (missing.isNotEmpty()) Text(T("Mots à travailler : ", "Kumaw ka kan ka baara : ") + missing.joinToString(", "))
                Big(T("Continuer →", "A kɔ →")) { step++; heard = ""; score = -1; missing = emptyList() }
            } else {
                TextButton(onClick = { step++; heard = ""; score = -1 }) { Text(T("Passer →", "Tɛmɛ →")) }
            }
        }
        Spacer(Modifier.height(20.dp))
    }
}

// ------------------------------------------------------------------ Animations
@Composable
fun Avatar(emoji: String, name: String, speaking: Boolean, pulse: Float, bob: Float, modifier: Modifier = Modifier) {
    Column(modifier.offset(y = if (speaking) bob.dp else 0.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Box(contentAlignment = Alignment.Center) {
            if (speaking) Box(Modifier.size(78.dp).scale(pulse).background(Color(0x88FFD54F), CircleShape))
            Box(Modifier.size(64.dp).background(Color.White, CircleShape), contentAlignment = Alignment.Center) { Text(emoji, fontSize = 40.sp) }
        }
        Text(name, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = if (speaking) Color(0xFF1B5E20) else Color(0xFF455A64))
    }
}

@Composable
fun KaraokeText(text: String, active: Int, size: Int = 20) {
    val tokens = remember(text) { text.trim().split(Regex("\\s+")) }
    Text(
        buildAnnotatedString {
            tokens.forEachIndexed { i, tk ->
                if (i == active) withStyle(SpanStyle(background = Color(0xFFFFE082), color = Color.Black, fontWeight = FontWeight.Bold)) { append(tk) }
                else append(tk)
                if (i < tokens.lastIndex) append(" ")
            }
        },
        fontSize = size.sp, fontWeight = FontWeight.Medium
    )
}

@Composable
fun AnimScreen(sp: Speaker, chap: Int, onBack: () -> Unit, go: (String) -> Unit) {
    val course = LocalCourse.current
    val bm = LocalLang.current == "bm"
    val c = chapsOf(course)[chap]
    val d = c.dialogue
    val scope = rememberCoroutineScope()
    var cursor by remember(course, chap) { mutableStateOf(0) }
    var playing by remember(course, chap) { mutableStateOf(false) }
    var curLine by remember(course, chap) { mutableStateOf(-1) }
    var curWord by remember(course, chap) { mutableStateOf(-1) }
    var wait by remember(course, chap) { mutableStateOf(0) }
    var repeatMode by remember { mutableStateOf(false) }
    var slow by remember { mutableStateOf(true) }
    var showTr by remember { mutableStateOf(true) }

    LaunchedEffect(playing) {
        if (playing) {
            var i = if (cursor in d.indices) cursor else 0
            while (i < d.size) {
                curLine = i
                cursor = i
                curWord = -1
                val line = d[i]
                sp.sayAwait(line.en, course, 1f, if (slow) 0.65f else 0.9f, line.who) { st, _ -> curWord = sp.wordIndex(line.en, course, st) }
                curWord = -1
                if (repeatMode) {
                    val secs = 2 + line.en.length / 8
                    for (sec in secs downTo 1) { wait = sec; delay(1000) }
                    wait = 0
                } else delay(450)
                i++
                cursor = i
            }
            playing = false
            curLine = -1
            curWord = -1
            cursor = 0
            wait = 0
        }
    }

    val speaker = if (playing && curLine in d.indices) d[curLine].who else -1
    val inf = rememberInfiniteTransition(label = "scene")
    val bob by inf.animateFloat(0f, -10f, infiniteRepeatable(tween(350), RepeatMode.Reverse), label = "bob")
    val pulse by inf.animateFloat(0.9f, 1.25f, infiniteRepeatable(tween(600), RepeatMode.Reverse), label = "pulse")
    val cloud by inf.animateFloat(-40f, 40f, infiniteRepeatable(tween(6000, easing = LinearEasing), RepeatMode.Reverse), label = "cloud")

    Page("🎬 ${c.emoji} ${chTitle(c, bm)}", onBack, scroll = false) {
        Box(
            Modifier.fillMaxWidth().height(210.dp).clip(RoundedCornerShape(24.dp))
                .background(Brush.verticalGradient(listOf(Color(0xFF81D4FA), Color(0xFFE1F5FE), Color(0xFFDCEDC8))))
        ) {
            Text("☁️", fontSize = 38.sp, modifier = Modifier.align(Alignment.TopStart).offset(x = (20 + cloud).dp, y = 10.dp))
            Text("☁️", fontSize = 28.sp, modifier = Modifier.align(Alignment.TopEnd).offset(x = (-30 - cloud).dp, y = 30.dp))
            Text("☀️", fontSize = 36.sp, modifier = Modifier.align(Alignment.TopCenter).offset(y = 6.dp))
            Text(c.emoji, fontSize = 60.sp, modifier = Modifier.align(Alignment.Center).offset(y = (-8).dp).alpha(0.9f))
            Box(Modifier.align(Alignment.BottomCenter).fillMaxWidth().height(36.dp).background(Color(0xFF9CCC65)))
            Avatar("👩🏾", "Awa", speaker == 0, pulse, bob, Modifier.align(Alignment.BottomStart).padding(start = 22.dp, bottom = 14.dp))
            Avatar("🧔🏾", "Moussa", speaker == 1, pulse, bob, Modifier.align(Alignment.BottomEnd).padding(end = 22.dp, bottom = 14.dp))
        }
        Row(Modifier.padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            Button(onClick = { if (playing) { playing = false; sp.stop() } else playing = true }) {
                Text(if (playing) "⏸ " + T("Pause", "Dabila") else if (cursor > 0) "▶ " + T("Continuer", "A kɔ") else "▶ " + T("Lancer", "Daminɛ"))
            }
            Spacer(Modifier.width(8.dp))
            OutlinedButton(onClick = { playing = false; sp.stop(); cursor = 0; curLine = -1; curWord = -1; wait = 0 }) { Text("⏮") }
            Spacer(Modifier.width(8.dp))
            OutlinedButton(onClick = { go("videosChap") }) { Text("🎥") }
        }
        Row(Modifier.padding(top = 4.dp)) {
            Toggle(slow, "🐢 " + T("Lent", "Lafiya")) { slow = !slow }
            Toggle(repeatMode, "🔁 " + T("Répète après moi", "Segin ka fɔ")) { repeatMode = !repeatMode }
            Toggle(showTr, "👁 " + T("Sens", "Kɔrɔ")) { showTr = !showTr }
        }
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
            val line = if (curLine in d.indices) d[curLine] else null
            if (line != null) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = tint(if (line.who == 0) Color(0xFFE3F2FD) else Color(0xFFDCEDC8))),
                    shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)
                ) {
                    Column(Modifier.padding(14.dp)) {
                        Text(if (line.who == 0) "👩🏾 Awa" else "🧔🏾 Moussa", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = SubText)
                        KaraokeText(line.en, if (playing) curWord else -1, 22)
                        if (showTr && line.fr.isNotBlank()) Text(line.fr, color = SubText, fontSize = 15.sp, modifier = Modifier.padding(top = 4.dp))
                        if (wait > 0) Text("🔁 " + T("À toi de répéter ! ", "I ka segin ! ") + wait, fontWeight = FontWeight.Bold, color = Green, modifier = Modifier.padding(top = 6.dp))
                    }
                }
            } else {
                Text(T("Appuie sur ▶ pour écouter la scène. Active « Répète après moi » pour t'entraîner à dire chaque phrase.", "▶ digi ka tulon lamɛn. « Segin ka fɔ » da ka i yɛrɛ lakalan."), color = SubText, modifier = Modifier.padding(vertical = 8.dp))
            }
            Sec(T("Le dialogue (touche une phrase pour la réécouter)", "Kuma (digi ka a lamɛn kokura)"))
            d.forEachIndexed { i, ln ->
                val right = ln.who == 1
                Row(Modifier.fillMaxWidth(), horizontalArrangement = if (right) Arrangement.End else Arrangement.Start) {
                    Column(
                        Modifier.padding(vertical = 3.dp).fillMaxWidth(0.88f).clip(RoundedCornerShape(14.dp))
                            .background(tint(if (i == curLine) Color(0xFFFFF3C4) else if (right) Color(0xFFDCEDC8) else Color(0xFFE3F2FD)))
                            .clickable { playing = false; sp.stop(); cursor = i; curLine = i; sp.say(ln.en, course, 1f, 0.7f, ln.who) }
                            .padding(10.dp)
                    ) {
                        Text(ln.en, fontWeight = if (i == curLine) FontWeight.Bold else FontWeight.Medium, fontSize = 16.sp)
                        if (showTr && ln.fr.isNotBlank()) Text(ln.fr, color = SubText, fontSize = 13.sp)
                    }
                }
            }
            Spacer(Modifier.height(20.dp))
        }
    }
}

// ------------------------------------------------------------------ Conjugaison
@Composable
fun ConjScreen(sp: Speaker, onBack: () -> Unit) {
    val course = LocalCourse.current
    var verb by remember(course) { mutableStateOf(if (course == "fr") "parler" else "work") }
    val table = remember(verb, course) { if (course == "fr") FrConj.table(verb) else Conj.table(verb) }
    val suggestions = if (course == "fr")
        listOf("parler", "manger", "travailler", "finir", "vendre", "être", "avoir", "aller", "faire", "venir", "prendre", "pouvoir", "vouloir", "dire", "voir")
    else
        listOf("work", "play", "study", "like", "stop", "be", "have", "go", "do", "eat", "buy", "see", "make", "take", "write")

    Page(T("🔤 Conjugaison", "🔤 Conjugaison"), onBack) {
        OutlinedTextField(
            value = verb, onValueChange = { verb = it },
            label = { Text(if (course == "fr") T("Verbe à l'infinitif (ex : parler)", "Verbe (parler)") else T("Verbe de base (ex : work)", "Verbe (work)")) },
            singleLine = true, modifier = Modifier.fillMaxWidth()
        )
        Row(Modifier.horizontalScroll(rememberScrollState())) {
            suggestions.forEach { s -> TextButton(onClick = { verb = s }) { Text(s) } }
        }
        if (table.isEmpty()) {
            Text(T("Écris un verbe en -er, -ir ou -re (ou un verbe courant).", "Verbe sɛbɛn."), color = SubText)
        } else {
            table.forEach { (title, lines) ->
                Sec(title)
                Box1 {
                    lines.forEach { l ->
                        Text("🔊 $l", fontSize = 16.sp, modifier = Modifier.fillMaxWidth().clickable { sp.say(l, course) }.padding(vertical = 3.dp))
                    }
                }
            }
        }
        if (course == "en") {
            Sec(T("Verbes irréguliers (base – passé – participe)", "Verbe irrégulier"))
            Box1 { Conj.irr.forEach { (k, v) -> Text("$k – ${v.first} – ${v.second}", modifier = Modifier.padding(vertical = 2.dp)) } }
        }
        Spacer(Modifier.height(20.dp))
    }
}

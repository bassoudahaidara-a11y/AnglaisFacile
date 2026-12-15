package com.bassouda.anglais

import android.app.Activity
import android.content.Intent
import android.media.AudioManager
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import android.media.ToneGenerator
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Duo = Color(0xFF58CC02)
private val DuoBlue = Color(0xFF1CB0F6)
private val DuoRed = Color(0xFFFF4B4B)

// state : 0 normal, 1 choisi, 2 juste, 3 faux
@Composable
fun OptionBox(text: String, state: Int, onClick: () -> Unit) {
    val border = when (state) { 1 -> DuoBlue; 2 -> Duo; 3 -> DuoRed; else -> Color(0xFFD0D0D0) }
    val bg = when (state) { 1 -> tint(Color(0xFFDDF4FF)); 2 -> tint(Color(0xFFD7FFB8)); 3 -> tint(Color(0xFFFFDFE0)); else -> tint(Color.White) }
    Card(
        colors = CardDefaults.cardColors(containerColor = bg),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(2.dp, border),
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clip(RoundedCornerShape(16.dp)).clickable(onClick = onClick)
    ) { Text(text, fontSize = 18.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(16.dp)) }
}

@Composable
fun Chip(text: String, faded: Boolean, onClick: () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = tint(Color.White)),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(2.dp, Color(0xFFD0D0D0)),
        modifier = Modifier.clip(RoundedCornerShape(12.dp)).clickable(onClick = onClick)
    ) { Text(text, fontSize = 18.sp, modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp).then(if (faded) Modifier else Modifier)) }
}

@Composable
fun AudioButtons(sp: Speaker, course: String, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 8.dp)) {
        Button(onClick = { sp.say(text, course) }, colors = ButtonDefaults.buttonColors(containerColor = DuoBlue), modifier = Modifier.size(width = 120.dp, height = 64.dp)) { Text("🔊", fontSize = 30.sp) }
        Spacer(Modifier.width(10.dp))
        OutlinedButton(onClick = { sp.say(text, course, 1f, 0.5f) }, modifier = Modifier.height(64.dp)) { Text("🐢", fontSize = 26.sp) }
    }
}

@Composable
fun CheckButton(enabled: Boolean, label: String, onClick: () -> Unit) {
    Button(
        onClick = onClick, enabled = enabled, shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Duo),
        modifier = Modifier.fillMaxWidth().padding(top = 14.dp).heightIn(min = 54.dp)
    ) { Text(label, fontSize = 17.sp, fontWeight = FontWeight.Bold) }
}

@Composable
fun ChoiceExercise(ex: Exercise, sp: Speaker, course: String, locked: Boolean, onResult: (Boolean, String) -> Unit) {
    var sel by remember { mutableStateOf(-1) }
    LaunchedEffect(Unit) {
        if (ex.speak != null && (ex.kind == ExKind.MEANING || ex.kind == ExKind.LISTEN_CHOOSE)) sp.say(ex.speak, course)
    }
    Text(ex.prompt, fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 10.dp))
    if (ex.kind == ExKind.LISTEN_CHOOSE && ex.speak != null) AudioButtons(sp, course, ex.speak)
    else if (ex.main.isNotBlank()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(ex.main, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.weight(1f))
            if (ex.speak != null && ex.kind != ExKind.QUIZ) TextButton(onClick = { sp.say(ex.speak, course) }) { Text("🔊", fontSize = 28.sp) }
        }
        Spacer(Modifier.height(8.dp))
    }
    ex.options.forEachIndexed { i, o ->
        val state = when {
            locked && i == ex.answerIndex -> 2
            locked && i == sel -> 3
            i == sel -> 1
            else -> 0
        }
        OptionBox(o, state) { if (!locked) sel = i }
    }
    CheckButton(sel >= 0 && !locked, "VÉRIFIER") { onResult(sel == ex.answerIndex, ex.options[ex.answerIndex]) }
}

@Composable
fun TypeExercise(ex: Exercise, sp: Speaker, course: String, locked: Boolean, onResult: (Boolean, String) -> Unit) {
    var text by remember { mutableStateOf("") }
    LaunchedEffect(Unit) { ex.speak?.let { sp.say(it, course) } }
    Text(ex.prompt, fontSize = 20.sp, fontWeight = FontWeight.Bold)
    ex.speak?.let { AudioButtons(sp, course, it) }
    OutlinedTextField(
        value = text, onValueChange = { if (!locked) text = it },
        label = { Text(T("Ta réponse", "I ka jaabi")) }, modifier = Modifier.fillMaxWidth().padding(top = 6.dp), minLines = 2
    )
    CheckButton(text.isNotBlank() && !locked, "VÉRIFIER") { onResult(sameAnswer(course, text, ex.answerText), ex.answerText) }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BuildExercise(ex: Exercise, sp: Speaker, course: String, locked: Boolean, onResult: (Boolean, String) -> Unit) {
    var chosen by remember { mutableStateOf(listOf<Int>()) }
    val bank = ex.tokens
    LaunchedEffect(Unit) { if (ex.kind == ExKind.LISTEN_BUILD) ex.speak?.let { sp.say(it, course) } }
    Text(ex.prompt, fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 8.dp))
    if (ex.kind == ExKind.LISTEN_BUILD && ex.speak != null) AudioButtons(sp, course, ex.speak)
    else if (ex.main.isNotBlank()) Text(ex.main, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.padding(bottom = 8.dp))
    Box1(Color(0xFFF5F5F5)) {
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp)) {
            chosen.forEach { bi -> Chip(bank[bi], false) { if (!locked) chosen = chosen - bi } }
        }
    }
    Spacer(Modifier.height(10.dp))
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        bank.forEachIndexed { i, tk ->
            if (i in chosen) Box(Modifier.background(tint(Color(0xFFE0E0E0)), RoundedCornerShape(12.dp)).padding(horizontal = 12.dp, vertical = 8.dp)) { Text(tk, fontSize = 18.sp, color = Color.Transparent) }
            else Chip(tk, false) { if (!locked) chosen = chosen + i }
        }
    }
    CheckButton(chosen.isNotEmpty() && !locked, "VÉRIFIER") {
        val answer = chosen.joinToString(" ") { bank[it] }
        onResult(Tools.norm(answer, false) == Tools.norm(ex.answerText, false), ex.answerText)
    }
}

@Composable
fun MatchExercise(ex: Exercise, sp: Speaker, course: String, locked: Boolean, onResult: (Boolean, String) -> Unit, onMistake: () -> Unit) {
    val left = remember { ex.pairs.map { it.first }.shuffled() }
    val right = remember { ex.pairs.map { it.second }.shuffled() }
    var selL by remember { mutableStateOf<String?>(null) }
    var selR by remember { mutableStateOf<String?>(null) }
    var done by remember { mutableStateOf(setOf<String>()) }
    fun tryMatch(l: String, r: String) {
        val ok = ex.pairs.any { it.first == l && it.second == r }
        if (ok) {
            val nd = done + l
            done = nd
            sp.say(l, course)
            if (nd.size == ex.pairs.size) onResult(true, "")
        } else {
            onMistake()
        }
        selL = null
        selR = null
    }
    Text(ex.prompt, fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 10.dp))
    Row {
        Column(Modifier.weight(1f).padding(end = 6.dp)) {
            left.forEach { l ->
                val state = when { l in done -> 2; l == selL -> 1; else -> 0 }
                OptionBox(l, state) {
                    if (!locked && l !in done) {
                        selL = l
                        val r = selR
                        if (r != null) tryMatch(l, r) else sp.say(l, course)
                    }
                }
            }
        }
        Column(Modifier.weight(1f).padding(start = 6.dp)) {
            right.forEach { r ->
                val matchedLeft = ex.pairs.firstOrNull { it.second == r }?.first
                val state = when { matchedLeft != null && matchedLeft in done -> 2; r == selR -> 1; else -> 0 }
                OptionBox(r, state) {
                    if (!locked && !(matchedLeft != null && matchedLeft in done)) {
                        selR = r
                        val l = selL
                        if (l != null) tryMatch(l, r)
                    }
                }
            }
        }
    }
}

@Composable
fun SpeakExercise(ex: Exercise, sp: Speaker, course: String, locked: Boolean, onResult: (Boolean, String) -> Unit, onSkip: () -> Unit) {
    var heard by remember { mutableStateOf("") }
    var err by remember { mutableStateOf(false) }
    var marks by remember { mutableStateOf<List<Boolean>?>(null) }
    val tokens = remember(ex.main) { ex.main.trim().split(Regex("\\s+")) }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { r ->
        if (r.resultCode == Activity.RESULT_OK && !locked) {
            val list = r.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            heard = list?.firstOrNull() ?: ""
            val hw = Tools.norm(heard, false).split(" ").filter { it.isNotEmpty() }.toMutableList()
            val m = tokens.map { tk ->
                val n = Tools.norm(tk, false)
                n.isEmpty() || hw.remove(n)
            }
            marks = m
            val pct = if (m.isEmpty()) 0 else m.count { it } * 100 / m.size
            onResult(pct >= 70, ex.main)
        }
    }
    Text(ex.prompt, fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 10.dp))
    val m = marks
    Text(
        buildAnnotatedString {
            tokens.forEachIndexed { k, tk ->
                if (m != null) withStyle(SpanStyle(color = if (m[k]) Color(0xFF2E7D32) else Color(0xFFC62828), fontWeight = FontWeight.Bold)) { append(tk) }
                else append(tk)
                if (k < tokens.lastIndex) append(" ")
            }
        },
        fontSize = 26.sp, fontWeight = FontWeight.Medium
    )
    AudioButtons(sp, course, ex.main)
    Button(
        onClick = {
            err = false
            val it2 = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, if (course == "fr") "fr-FR" else "en-US")
            }
            try { launcher.launch(it2) } catch (e: Exception) { err = true }
        },
        enabled = !locked, shape = RoundedCornerShape(16.dp), colors = ButtonDefaults.buttonColors(containerColor = DuoRed),
        modifier = Modifier.fillMaxWidth().heightIn(min = 54.dp)
    ) { Text("🎤 " + T("Parler", "Kuma"), fontSize = 17.sp, fontWeight = FontWeight.Bold) }
    if (err) Text(T("Le micro Google n'est pas disponible.", "Google micro tɛ yen."), color = DuoRed, modifier = Modifier.padding(top = 6.dp))
    if (heard.isNotBlank()) Text("🗣 « $heard »", color = SubText, modifier = Modifier.padding(top = 6.dp))
    TextButton(onClick = onSkip, enabled = !locked) { Text(T("Passer (je ne peux pas parler maintenant)", "Tɛmɛ (n tɛ se ka kuma sisan)")) }
}

@Composable
fun FeedbackBanner(ok: Boolean, correctText: String, explain: String, onNext: () -> Unit) {
    Column(
        Modifier.fillMaxWidth().background(if (ok) Color(0xFFD7FFB8) else Color(0xFFFFDFE0)).padding(16.dp).navigationBarsPadding()
    ) {
        Text(if (ok) "✅ " + T("Bravo !", "Ɛnni !") else "❌ " + T("Bonne réponse :", "Jaabi ɲuman :"), fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = if (ok) Color(0xFF2B7A00) else Color(0xFFB71C1C))
        if (!ok && correctText.isNotBlank()) Text(correctText, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1B1B1B))
        if (explain.isNotBlank()) Text(explain, fontSize = 14.sp, color = Color(0xFF333333))
        Button(
            onClick = onNext, shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = if (ok) Duo else DuoRed),
            modifier = Modifier.fillMaxWidth().padding(top = 10.dp).heightIn(min = 52.dp)
        ) { Text("CONTINUER", fontSize = 17.sp, fontWeight = FontWeight.Bold) }
    }
}

@Composable
fun SummaryView(stars: Int, xp: Int, correct: Int, total: Int, goalReached: Boolean, failed: Boolean, onAgain: () -> Unit, onDone: () -> Unit) {
    var appear by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { appear = true }
    val sc by animateFloatAsState(if (appear) 1f else 0.2f, spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow), label = "sum")
    Column(Modifier.fillMaxSize().statusBarsPadding().padding(24.dp).navigationBarsPadding(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        if (failed) {
            Text("💔", fontSize = 90.sp, modifier = Modifier.scale(sc))
            Text(T("Plus de cœurs !", "Dusu tɛ tun yen !"), fontSize = 26.sp, fontWeight = FontWeight.ExtraBold)
            Text(T("Ce n'est pas grave : recommence, tu vas y arriver.", "A tɛ fɛn ye : segin, i bɛna se a ma."), modifier = Modifier.padding(vertical = 10.dp))
        } else {
            Text("🏆", fontSize = 90.sp, modifier = Modifier.scale(sc))
            Text(T("Leçon terminée !", "Kalan banna !"), fontSize = 26.sp, fontWeight = FontWeight.ExtraBold)
            Row(Modifier.padding(vertical = 10.dp)) {
                for (k in 1..3) Text(if (k <= stars) "⭐" else "☆", fontSize = 44.sp, modifier = Modifier.scale(sc))
            }
            Box1(Color(0xFFFFF8E1)) {
                Text("⚡ +$xp XP", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text(T("Bonnes réponses : $correct / $total", "Jaabi ɲuman : $correct / $total"), color = SubText)
                if (goalReached) Text("🎯 " + T("Objectif du jour atteint !", "Don ɲɛ sɔrɔla !"), fontWeight = FontWeight.Bold, color = Green)
            }
        }
        Spacer(Modifier.height(16.dp))
        Button(onClick = onDone, shape = RoundedCornerShape(16.dp), colors = ButtonDefaults.buttonColors(containerColor = Duo), modifier = Modifier.fillMaxWidth().heightIn(min = 54.dp)) {
            Text(T("CONTINUER", "A KƆ TAA"), fontSize = 17.sp, fontWeight = FontWeight.Bold)
        }
        OutlinedButton(onClick = onAgain, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth().padding(top = 8.dp).heightIn(min = 50.dp)) {
            Text(if (failed) T("Réessayer", "Segin") else T("Rejouer pour plus d'étoiles", "Segin ka dolo sɔrɔ"))
        }
    }
}

@Composable
fun PracticeScreen(sp: Speaker, chap: Int, onBack: () -> Unit) {
    val course = LocalCourse.current
    val st = LocalStore.current
    val bm = LocalLang.current == "bm"
    val chaps = chapsOf(course)
    val misWords = remember(course) { st.mistakes(course).mapNotNull { en -> chaps.flatMap { it.words }.firstOrNull { it.en == en } } }
    val c = if (chap == -3) Chapter("🩹", "Mes erreurs", "N ka filiw", "", "", emptyList(), emptyList(), misWords, emptyList(), emptyList(), emptyList()) else chaps[chap]
    var attempt by remember { mutableStateOf(0) }
    val exercises = remember(course, chap, attempt) { buildLesson(course, c, chaps.flatMap { it.words }, bm) }
    var idx by remember(attempt) { mutableStateOf(0) }
    var hearts by remember(attempt) { mutableStateOf(5) }
    var wrong by remember(attempt) { mutableStateOf(0) }
    var correct by remember(attempt) { mutableStateOf(0) }
    var result by remember(attempt, idx) { mutableStateOf<Boolean?>(null) }
    var shown by remember(attempt, idx) { mutableStateOf("") }
    var finished by remember(attempt) { mutableStateOf(false) }
    var failed by remember(attempt) { mutableStateOf(false) }
    var showQuit by remember { mutableStateOf(false) }
    val tone = remember { try { ToneGenerator(AudioManager.STREAM_MUSIC, 70) } catch (e: Exception) { null } }
    DisposableEffect(Unit) { onDispose { try { tone?.release() } catch (e: Exception) { } } }
    val haptic = LocalHapticFeedback.current
    val soundsOn = st.sounds()
    val total = exercises.size
    val xpGain = correct * 10 + 20 + (if (wrong == 0) 10 else 0)
    val stars = if (wrong == 0) 3 else if (wrong <= 2) 2 else 1
    var goalReached by remember(attempt) { mutableStateOf(false) }

    fun feedback(ok: Boolean) {
        if (soundsOn) {
            try { tone?.startTone(if (ok) ToneGenerator.TONE_PROP_ACK else ToneGenerator.TONE_PROP_NACK, 200) } catch (e: Exception) { }
            haptic.performHapticFeedback(if (ok) HapticFeedbackType.TextHandleMove else HapticFeedbackType.LongPress)
        }
    }
    val onResult: (Boolean, String) -> Unit = { ok, txt ->
        result = ok
        shown = txt
        if (ok) correct++ else { wrong++; hearts-- }
        val cur = exercises[idx]
        if (cur.word.isNotBlank()) {
            if (!ok) st.addMistake(course, cur.word) else if (chap == -3) st.removeMistake(course, cur.word)
        }
        feedback(ok)
    }
    val onMistake: () -> Unit = {
        wrong++
        hearts--
        feedback(false)
        if (hearts <= 0) failed = true
    }
    val goNext: () -> Unit = {
        if (hearts <= 0) failed = true
        else if (idx + 1 >= total) finished = true
        else idx++
    }

    LaunchedEffect(finished) {
        if (finished && !failed) {
            if (chap >= 0) st.setStars(course, chap, stars)
            st.addXp(course, xpGain)
            st.addLessonToday()
            goalReached = st.xpToday() >= st.dailyGoal()
        }
    }

    if (total == 0) {
        Page(T("🎯 Exercices", "🎯 Baara"), onBack) { Text(T("Pas assez de contenu dans ce chapitre pour des exercices.", "Chapitre in kɔnɔ fɛn tɛ.")) }
        return
    }

    if (finished || failed) {
        Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
            SummaryView(stars, xpGain, correct, total, goalReached, failed, { attempt++ }, { onBack() })
        }
        return
    }

    val ex = exercises[idx]
    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        Row(Modifier.fillMaxWidth().statusBarsPadding().padding(horizontal = 8.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = { showQuit = true }) { Text("✕", fontSize = 22.sp) }
            LinearProgressIndicator(
                progress = { (idx + (if (result != null) 1 else 0)) / total.toFloat() },
                color = Duo, trackColor = Color(0xFFE0E0E0),
                modifier = Modifier.weight(1f).height(12.dp).clip(RoundedCornerShape(6.dp))
            )
            Text("  ❤️ $hearts", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = DuoRed)
        }
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 18.dp, vertical = 8.dp)) {
            key(attempt, idx) {
                val locked = result != null
                when (ex.kind) {
                    ExKind.MEANING, ExKind.WORD, ExKind.LISTEN_CHOOSE, ExKind.QUIZ -> ChoiceExercise(ex, sp, course, locked, onResult)
                    ExKind.LISTEN_TYPE -> TypeExercise(ex, sp, course, locked, onResult)
                    ExKind.BUILD, ExKind.LISTEN_BUILD -> BuildExercise(ex, sp, course, locked, onResult)
                    ExKind.MATCH -> MatchExercise(ex, sp, course, locked, onResult, onMistake)
                    ExKind.SPEAK -> SpeakExercise(ex, sp, course, locked, onResult) { if (idx + 1 >= total) finished = true else idx++ }
                }
            }
            Spacer(Modifier.height(24.dp))
        }
        val r = result
        if (r != null) FeedbackBanner(r, shown, if (!r || ex.kind == ExKind.QUIZ) ex.explain else "", goNext)
    }
    if (showQuit) {
        AlertDialog(
            onDismissRequest = { showQuit = false },
            title = { Text(T("Quitter la leçon ?", "Kalan dabila wa ?")) },
            text = { Text(T("Tu perdras la progression de cette leçon.", "I ka ɲɛtaa bɛna bɔ nin kalan na.")) },
            confirmButton = { TextButton(onClick = { showQuit = false; sp.stop(); onBack() }) { Text(T("Quitter", "Bɔ")) } },
            dismissButton = { TextButton(onClick = { showQuit = false }) { Text(T("Continuer", "A kɔ taa")) } }
        )
    }
}

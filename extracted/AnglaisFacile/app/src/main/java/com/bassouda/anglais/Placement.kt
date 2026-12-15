package com.bassouda.anglais

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Test de niveau : questions du plus facile au plus difficile ; on s'arrête après 2 erreurs et on débloque les niveaux acquis.
@Composable
fun PlacementScreen(sp: Speaker, onBack: () -> Unit) {
    val course = LocalCourse.current
    val st = LocalStore.current
    val bm = LocalLang.current == "bm"
    val chaps = chapsOf(course)
    val n = chaps.size
    val step = maxOf(1, n / 10)
    val picks = remember(course) {
        (0 until n step step).take(10).mapNotNull { i ->
            chaps[i].quiz.randomOrNull()?.let { qz ->
                i to Exercise(ExKind.QUIZ, if (bm) "Jaabi ɲuman sugandi" else "Choisis la bonne réponse", qz.q, null, qz.opts, qz.ans, explain = qz.why)
            }
        }
    }
    var idx by remember { mutableStateOf(0) }
    var wrong by remember { mutableStateOf(0) }
    var lastCorrect by remember { mutableStateOf(-1) }
    var result by remember(idx) { mutableStateOf<Boolean?>(null) }
    var shown by remember(idx) { mutableStateOf("") }
    var finished by remember { mutableStateOf(false) }

    LaunchedEffect(finished) {
        if (finished) {
            val upTo = minOf(n - 1, if (lastCorrect < 0) 0 else lastCorrect + step)
            for (i in 0..upTo) st.forceUnlock(course, i)
        }
    }

    if (picks.isEmpty()) {
        Page(T("🎓 Test de niveau", "🎓 Niveau lajɛ"), onBack) { Text(T("Pas assez de questions pour un test.", "Ɲininkali t'a la.")) }
        return
    }

    if (finished) {
        val upTo = minOf(n - 1, if (lastCorrect < 0) 0 else lastCorrect + step)
        Page(T("🎓 Test de niveau", "🎓 Niveau lajɛ"), onBack) {
            Trophy(picks.count { it.first <= lastCorrect }, picks.size)
            Box1(Color(0xFFE8F5E9)) {
                Text(
                    T("Résultat : tu peux commencer au niveau ${upTo + 1} sur $n.", "Sababu : i bɛ se ka daminɛ niveau ${upTo + 1} la ($n la)."),
                    fontSize = 18.sp, fontWeight = FontWeight.Bold
                )
                Text(T("Les niveaux précédents sont débloqués dans ton Parcours.", "Niveau fɔlɔw da la i ka Sira kɔnɔ."), color = SubText)
            }
            Big(T("Aller au Parcours", "Taa Sira la")) { onBack() }
        }
        return
    }

    val ex = picks[idx].second
    val chapIdx = picks[idx].first
    val onResult: (Boolean, String) -> Unit = { ok, txt ->
        result = ok
        shown = txt
        if (ok) lastCorrect = chapIdx else wrong++
    }
    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        Row(Modifier.fillMaxWidth().statusBarsPadding().padding(horizontal = 8.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = onBack) { Text("✕", fontSize = 22.sp) }
            LinearProgressIndicator(
                progress = { (idx + (if (result != null) 1 else 0)) / picks.size.toFloat() },
                modifier = Modifier.weight(1f).height(12.dp).clip(RoundedCornerShape(6.dp))
            )
            Text("  ${idx + 1}/${picks.size}", fontSize = 14.sp)
        }
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 18.dp, vertical = 8.dp)) {
            key(idx) { ChoiceExercise(ex, sp, course, result != null, onResult) }
            Spacer(Modifier.height(24.dp))
        }
        val r = result
        if (r != null) FeedbackBanner(r, shown, ex.explain) {
            if (wrong >= 2 || idx + 1 >= picks.size) finished = true else idx++
        }
    }
}

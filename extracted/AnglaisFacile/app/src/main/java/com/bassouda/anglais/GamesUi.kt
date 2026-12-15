package com.bassouda.anglais

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private fun scramble(w: String): String {
    repeat(12) {
        val s = w.toList().shuffled().joinToString("")
        if (s != w) return s
    }
    return w
}

@Composable
fun GamesScreen(sp: Speaker, onBack: () -> Unit) {
    val course = LocalCourse.current
    val bm = LocalLang.current == "bm"
    val chaps = chapsOf(course)
    var mode by remember { mutableStateOf(0) }
    var seed by remember { mutableStateOf(0) }
    val pool = remember(course, seed) {
        chaps.flatMap { it.words }.filter { w -> w.en.all { it.isLetter() } && w.en.length in 3..9 }.distinctBy { it.en }.shuffled()
    }
    var idx by remember(course, seed, mode) { mutableStateOf(0) }
    var text by remember(course, seed, mode) { mutableStateOf("") }
    var checked by remember(course, seed, mode) { mutableStateOf(false) }
    var score by remember(course, seed, mode) { mutableStateOf(0) }
    val total = minOf(10, pool.size)

    Page(T("🎮 Jeux de mots", "🎮 Kuma tulon"), onBack) {
        Row {
            if (mode == 0) Button(onClick = {}) { Text(T("Mots mélangés", "Kuma ɲaganin")) } else OutlinedButton(onClick = { mode = 0 }) { Text(T("Mots mélangés", "Kuma ɲaganin")) }
            Spacer(Modifier.width(8.dp))
            if (mode == 1) Button(onClick = {}) { Text(T("Écoute et écris", "Lamɛn ka sɛbɛn")) } else OutlinedButton(onClick = { mode = 1 }) { Text(T("Écoute et écris", "Lamɛn ka sɛbɛn")) }
        }
        Spacer(Modifier.height(10.dp))
        if (pool.isEmpty()) {
            Text("—")
        } else if (idx >= total) {
            Text("🏆 $score / $total", fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Big(T("🔁 Rejouer", "🔁 Segin")) { seed++ }
        } else {
            val w = pool[idx]
            val shuffled = remember(idx, seed, mode) { scramble(w.en) }
            if (mode == 1) LaunchedEffect(idx, seed) { sp.say(w.en, course) }
            Text("${idx + 1} / $total   ⭐ $score", color = SubText)
            Box1(Color(0xFFFFF8E1)) {
                if (mode == 0) {
                    Text(T("Remets les lettres dans l'ordre :", "Sɛbɛnnin ɲɔgɔn sigi :"), color = SubText)
                    Text(shuffled.uppercase().toList().joinToString(" "), fontSize = 32.sp, fontWeight = FontWeight.Bold)
                } else {
                    Text(T("Écoute le mot et écris-le :", "Kuma lamɛn ka a sɛbɛn :"), color = SubText)
                    Button(onClick = { sp.say(w.en, course) }) { Text("🔊") }
                }
                Text(T("Sens : ", "A kɔrɔ : ") + (if (bm) w.bm else w.fr), modifier = Modifier.padding(top = 6.dp))
            }
            OutlinedTextField(
                value = text, onValueChange = { text = it }, singleLine = true,
                label = { Text(T("Ta réponse", "I ka jaabi")) }, modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)
            )
            if (!checked) {
                Button(onClick = {
                    checked = true
                    if (Tools.norm(text, true) == Tools.norm(w.en, true)) score++
                }, enabled = text.isNotBlank()) { Text(T("Vérifier", "Lajɛ")) }
            } else {
                val ok = Tools.norm(text, true) == Tools.norm(w.en, true)
                Text(if (ok) "✅ Bravo !" else "❌ " + w.en, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Row(Modifier.padding(top = 6.dp)) {
                    Button(onClick = { sp.say(w.en, course) }) { Text("🔊") }
                    Spacer(Modifier.width(8.dp))
                    Button(onClick = { idx++; text = ""; checked = false }) { Text(T("Suivant →", "A kɔ →")) }
                }
            }
        }
        Spacer(Modifier.height(20.dp))
    }
}

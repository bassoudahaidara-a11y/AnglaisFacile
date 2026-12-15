package com.bassouda.anglais

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun QuestRow(label: String, value: Int, target: Int) {
    Column(Modifier.fillMaxWidth().padding(top = 8.dp)) {
        Row {
            Text(label, modifier = Modifier.weight(1f), fontSize = 14.sp)
            Text(if (value >= target) "✅" else "$value/$target", fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
        LinearProgressIndicator(progress = { value / target.toFloat() }, modifier = Modifier.fillMaxWidth().padding(top = 3.dp).height(8.dp).clip(RoundedCornerShape(4.dp)))
    }
}

// Parcours : un chemin de niveaux (un par chapitre), avec étoiles, XP et objectif du jour.
@Composable
fun PathScreen(sp: Speaker, onBack: () -> Unit, onStart: (Int) -> Unit, go: (String) -> Unit) {
    val course = LocalCourse.current
    val st = LocalStore.current
    val bm = LocalLang.current == "bm"
    val chaps = chapsOf(course)
    val xp = st.xp(course)
    val level = xp / 100 + 1
    val today = st.xpToday()
    val goal = st.dailyGoal()
    var lockedAsk by remember { mutableStateOf(-1) }
    var tick by remember { mutableStateOf(0) }
    val refresh = tick
    val current = chaps.indices.firstOrNull { st.unlocked(course, it) && st.stars(course, it) == 0 } ?: -1
    val inf = rememberInfiniteTransition(label = "node")
    val pulse by inf.animateFloat(1f, 1.1f, infiniteRepeatable(tween(800), RepeatMode.Reverse), label = "pulse")
    val offsets = listOf(0, 56, 88, 56, 0, -56, -88, -56)

    Page(T("🛤️ Parcours", "🛤️ Sira"), onBack) {
        Box1(Color(0xFFE8F5E9)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("⭐ " + T("Niveau $level", "Niveau $level"), fontWeight = FontWeight.ExtraBold, fontSize = 20.sp)
                    LinearProgressIndicator(
                        progress = { (xp % 100) / 100f },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp).height(10.dp).clip(RoundedCornerShape(5.dp))
                    )
                    Text("$xp XP · 🔥 ${st.streak()} " + T("jour(s)", "don"), color = SubText, fontSize = 13.sp)
                }
                Spacer(Modifier.width(12.dp))
                Box(contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(progress = { if (goal == 0) 0f else minOf(today, goal) / goal.toFloat() }, modifier = Modifier.size(64.dp), strokeWidth = 7.dp)
                    Text("⚡$today", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                }
            }
            Text(T("Objectif du jour : $goal XP (change-le dans les Réglages)", "Don ɲɛ : $goal XP"), fontSize = 13.sp, color = SubText)
        }

        val lessons = st.lessonsToday()
        val rev = st.reviewToday()
        val allDone = today >= 30 && lessons >= 2 && rev >= 10
        Box1(Color(0xFFFFF3C4)) {
            Text("📅 " + T("Défis du jour", "Don kɛwalew"), fontWeight = FontWeight.ExtraBold, fontSize = 17.sp)
            QuestRow("⚡ " + T("Gagne 30 XP", "XP 30 sɔrɔ"), minOf(today, 30), 30)
            QuestRow("🎯 " + T("Termine 2 leçons", "Kalan 2 ban"), minOf(lessons, 2), 2)
            QuestRow("🧠 " + T("Révise 10 mots", "Kuma 10 kalan kokura"), minOf(rev, 10), 10)
            if (st.chestClaimed()) Text("🎁 " + T("Coffre ouvert aujourd'hui !", "Kɔfɛ da bi !"), fontWeight = FontWeight.Bold, color = Green, modifier = Modifier.padding(top = 6.dp))
            else if (allDone) Button(onClick = { st.claimChest(course); tick++ }, modifier = Modifier.fillMaxWidth().padding(top = 6.dp)) { Text("🎁 " + T("Ouvrir le coffre (+20 XP)", "Kɔfɛ da (+20 XP)")) }
            else Text(T("Termine les 3 défis pour ouvrir le coffre 🎁", "Kɛwalew saba ban ka kɔfɛ da 🎁"), color = SubText, fontSize = 13.sp, modifier = Modifier.padding(top = 6.dp))
        }
        Row(Modifier.fillMaxWidth()) {
            OutlinedButton(onClick = { go("placement") }, modifier = Modifier.weight(1f).padding(end = 4.dp)) { Text("🎓 " + T("Test de niveau", "Niveau lajɛ")) }
            val misN = st.mistakes(course).size
            OutlinedButton(onClick = { go("practiceMistakes") }, enabled = misN > 0, modifier = Modifier.weight(1f).padding(start = 4.dp)) { Text("🩹 " + T("Mes erreurs", "N ka filiw") + " ($misN)") }
        }
        chaps.forEachIndexed { i, ch ->
            if (i % 5 == 0) {
                Box(
                    Modifier.fillMaxWidth().padding(top = 14.dp, bottom = 6.dp).clip(RoundedCornerShape(16.dp))
                        .background(Brush.horizontalGradient(listOf(GreenDark, Green))).padding(14.dp)
                ) {
                    Column {
                        Text(T("UNITÉ ", "UNITÉ ") + (i / 5 + 1), color = Color.White.copy(alpha = 0.85f), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text(chTitle(ch, bm), color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
            val stars = st.stars(course, i)
            val unlocked = st.unlocked(course, i)
            val isCurrent = i == current
            Row(Modifier.fillMaxWidth().padding(vertical = 6.dp), horizontalArrangement = Arrangement.Center) {
                Column(Modifier.offset(x = offsets[i % 8].dp).width(150.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    if (isCurrent) {
                        Box(Modifier.background(Color(0xFF58CC02), RoundedCornerShape(12.dp)).padding(horizontal = 12.dp, vertical = 4.dp)) {
                            Text(T("COMMENCER", "DAMINƐ"), color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.ExtraBold)
                        }
                        Spacer(Modifier.height(4.dp))
                    }
                    Box(
                        Modifier.size(78.dp).scale(if (isCurrent) pulse else 1f).clip(CircleShape)
                            .background(if (stars > 0) Gold else if (unlocked) Color(0xFF58CC02) else Color(0xFFB0B0B0))
                            .clickable { if (unlocked) onStart(i) else lockedAsk = i },
                        contentAlignment = Alignment.Center
                    ) { Text(if (unlocked) ch.emoji else "🔒", fontSize = 32.sp) }
                    Text(
                        if (stars > 0) "⭐".repeat(stars) + "☆".repeat(3 - stars) else if (unlocked) "☆☆☆" else "",
                        fontSize = 14.sp, modifier = Modifier.padding(top = 4.dp)
                    )
                    Text(chTitle(ch, bm), fontSize = 12.sp, textAlign = TextAlign.Center, maxLines = 2, color = SubText)
                }
            }
        }
        Spacer(Modifier.height(24.dp))
    }

    if (lockedAsk >= 0) {
        AlertDialog(
            onDismissRequest = { lockedAsk = -1 },
            title = { Text("🔒 " + T("Niveau verrouillé", "Niveau datugulen")) },
            text = { Text(T("Termine le niveau précédent pour le débloquer, ou débloque-le maintenant.", "Niveau kɔfɛ ban walasa ka nin da, walima a da sisan.")) },
            confirmButton = { TextButton(onClick = { st.forceUnlock(course, lockedAsk); lockedAsk = -1 }) { Text(T("Débloquer", "A da")) } },
            dismissButton = { TextButton(onClick = { lockedAsk = -1 }) { Text(T("Fermer", "A datugu")) } }
        )
    }
}

package com.bassouda.anglais

import android.app.Activity
import android.content.Intent
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ------------------------------------------------------------------ Révision du jour (répétition espacée)
@Composable
fun ReviewScreen(sp: Speaker, onBack: () -> Unit) {
    val course = LocalCourse.current
    val st = LocalStore.current
    val bm = LocalLang.current == "bm"
    val deck = remember(course) {
        val chaps = chapsOf(course)
        val all = chaps.flatMap { it.words }.distinctBy { it.en }.filter { it.en.length in 2..40 }
        val doneWords = chaps.indices.filter { st.done(course, it) }.flatMap { chaps[it].words }
            .ifEmpty { chaps.take(3).flatMap { it.words } }.distinctBy { it.en }
        st.srsDeck(course, all, doneWords, 15)
    }
    var i by remember(course) { mutableStateOf(0) }
    var flipped by remember(course) { mutableStateOf(false) }
    var good by remember(course) { mutableStateOf(0) }

    Page(T("🧠 Révision du jour", "🧠 Kalan kokura"), onBack) {
        Text(
            T("Les mots que tu as oubliés reviennent vite ; ceux que tu connais reviennent de plus en plus tard (1, 2, 4, 8, 16 jours).",
                "Kuma minnu i bɛ bɛn, u bɛ segin teliya ; minnu i b'u lɔn, u bɛ segin kɔfɛ."),
            color = SubText, fontSize = 14.sp, modifier = Modifier.padding(bottom = 8.dp)
        )
        if (deck.isEmpty()) {
            Box1(Color(0xFFE8F5E9)) { Text("✅ " + T("Rien à réviser pour l'instant. Reviens demain, ou étudie un nouveau chapitre !", "Foyi t'a la sisan. Segin sini walima chapitre kura kalan !")) }
        } else if (i >= deck.size) {
            Trophy(good, deck.size)
            Text(T("Tes mots seront revus au bon moment. Reviens demain !", "I ka kuma bɛna segin waati ɲuman na. Segin sini !"), modifier = Modifier.padding(vertical = 8.dp))
            Big(T("Fermer", "A datugu")) { onBack() }
        } else {
            val w = deck[i]
            LaunchedEffect(i) { sp.say(w.en, course) }
            Text("${i + 1} / ${deck.size}   ✅ $good", color = SubText)
            Box1(Color(0xFFFFF8E1)) {
                Column(
                    Modifier.fillMaxWidth().clickable { flipped = !flipped }.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(w.en, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(12.dp))
                    if (flipped) Text(if (bm && w.bm.isNotBlank()) w.bm else w.fr, fontSize = 20.sp)
                    else Text(T("Touche pour voir le sens", "Digi ka a kɔrɔ filɛ"), color = SubText)
                }
            }
            Button(onClick = { sp.say(w.en, course) }) { Text("🔊") }
            Row(Modifier.padding(top = 8.dp)) {
                Button(onClick = { st.srsAnswer(course, w.en, true); good++; i++; flipped = false }) { Text(T("✅ Je sais", "✅ N b'a lɔn")) }
                Spacer(Modifier.width(8.dp))
                OutlinedButton(onClick = { st.srsAnswer(course, w.en, false); i++; flipped = false }) { Text(T("🔁 À revoir", "🔁 A segin")) }
            }
        }
    }
}

// ------------------------------------------------------------------ Entraîneur de prononciation (mot par mot en couleurs)
@Composable
fun SpeakScreen(sp: Speaker, chap: Int, onBack: () -> Unit) {
    val course = LocalCourse.current
    val bm = LocalLang.current == "bm"
    val c = chapsOf(course)[chap]
    val pool = remember(course, chap) {
        (c.phrases + c.dialogue.map { Word(it.en, it.fr, it.fr) })
            .distinctBy { it.en }.filter { it.en.trim().split(" ").size in 2..14 }
    }
    var idx by remember(course, chap) { mutableStateOf(0) }
    var heard by remember(course, chap, idx) { mutableStateOf("") }
    var marks by remember(course, chap, idx) { mutableStateOf<List<Boolean>?>(null) }
    var err by remember { mutableStateOf(false) }
    val w = if (pool.isEmpty()) null else pool[idx % pool.size]
    val tokens = remember(w?.en) { (w?.en ?: "").trim().split(Regex("\\s+")) }

    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { r ->
        if (r.resultCode == Activity.RESULT_OK && w != null) {
            val list = r.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            heard = list?.firstOrNull() ?: ""
            val hw = Tools.norm(heard, false).split(" ").filter { it.isNotEmpty() }.toMutableList()
            marks = tokens.map { tk ->
                val n = Tools.norm(tk, false)
                n.isEmpty() || hw.remove(n)
            }
        }
    }
    val listen: () -> Unit = {
        err = false
        val it2 = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, if (course == "fr") "fr-FR" else "en-US")
        }
        try { launcher.launch(it2) } catch (e: Exception) { err = true }
    }

    Page("🗣️ ${c.emoji} ${chTitle(c, bm)}", onBack) {
        if (w == null) {
            Text(T("Pas de phrase à pratiquer dans ce chapitre.", "Kuma si tɛ nin chapitre kɔnɔ."))
        } else {
            Text(
                T("1) Écoute la phrase (🔊 ou 🐢). 2) Appuie sur 🎤 et dis-la. 3) Les mots bien dits deviennent verts, les autres rouges.",
                    "1) A lamɛn. 2) 🎤 digi ka a fɔ. 3) Kuma ɲumanw bɛ bɛ jɛ, tɔw bɛ bilen."),
                color = SubText, fontSize = 14.sp
            )
            Text("${idx % pool.size + 1} / ${pool.size}", color = SubText, modifier = Modifier.padding(top = 6.dp))
            Box1(Color(0xFFFFF8E1)) {
                val m = marks
                Text(
                    buildAnnotatedString {
                        tokens.forEachIndexed { k, tk ->
                            if (m != null) withStyle(SpanStyle(color = if (m[k]) Color(0xFF2E7D32) else Color(0xFFC62828), fontWeight = FontWeight.Bold)) { append(tk) }
                            else append(tk)
                            if (k < tokens.lastIndex) append(" ")
                        }
                    },
                    fontSize = 24.sp, fontWeight = FontWeight.Medium
                )
                val tr = if (bm && w.bm.isNotBlank()) w.bm else w.fr
                if (tr.isNotBlank()) Text(tr, color = SubText, fontSize = 14.sp, modifier = Modifier.padding(top = 6.dp))
            }
            Row {
                Button(onClick = { sp.say(w.en, course) }) { Text("🔊") }
                Spacer(Modifier.width(8.dp))
                OutlinedButton(onClick = { sp.say(w.en, course, 1f, 0.55f) }) { Text("🐢") }
                Spacer(Modifier.width(8.dp))
                Button(onClick = { listen() }, colors = ButtonDefaults.buttonColors(containerColor = Red)) { Text("🎤 " + T("Parler", "Kuma")) }
            }
            if (err) Text(T("Le micro Google n'est pas disponible. Installe l'application Google.", "Google micro tɛ yen."), color = Red, modifier = Modifier.padding(top = 6.dp))
            val m = marks
            if (m != null) {
                val pct = if (m.isEmpty()) 0 else m.count { it } * 100 / m.size
                Spacer(Modifier.height(10.dp))
                Text("🗣 « $heard »", color = SubText)
                Text(
                    when {
                        pct >= 85 -> "🌟 " + T("Excellent ! ($pct %)", "A ɲi kosɛbɛ ! ($pct %)")
                        pct >= 60 -> "🙂 " + T("Bien ! ($pct %) Réessaie pour les mots rouges.", "A ɲi ! ($pct %)")
                        else -> "🔁 " + T("Écoute encore en mode lent, puis réessaie. ($pct %)", "A lamɛn tuma wɛrɛ ka segin. ($pct %)")
                    },
                    fontWeight = FontWeight.Bold, fontSize = 17.sp, modifier = Modifier.padding(top = 4.dp)
                )
                Row(Modifier.padding(top = 8.dp)) {
                    OutlinedButton(onClick = { marks = null; heard = "" }) { Text(T("↺ Réessayer", "↺ Segin")) }
                    Spacer(Modifier.width(8.dp))
                    Button(onClick = { idx++ }) { Text(T("Suivante →", "A kɔ →")) }
                }
            } else {
                TextButton(onClick = { idx++ }) { Text(T("Passer →", "Tɛmɛ →")) }
            }
        }
        Spacer(Modifier.height(20.dp))
    }
}

package com.bassouda.anglais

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

// Un mot : affiché en entier (jamais coupé), avec son sens ; on touche pour avoir toutes les explications.
@Composable
fun WordCard(w: Word, bm: Boolean, sp: Speaker, onStarChanged: () -> Unit = {}, onOpen: (Word) -> Unit) {
    val course = LocalCourse.current
    val st = LocalStore.current
    var star by remember(w.en, course) { mutableStateOf(st.isStarred(course, w.en)) }
    val meaning = if (bm && w.bm.isNotBlank()) w.bm else w.fr
    Card(
        colors = CardDefaults.cardColors(containerColor = tint(Color.White)),
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp).clip(RoundedCornerShape(14.dp)).clickable { onOpen(w) }
    ) {
        Row(Modifier.padding(start = 14.dp, top = 8.dp, bottom = 8.dp, end = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(w.en, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                if (meaning.isNotBlank()) Text(meaning, color = SubText, fontSize = 15.sp)
                if (bm && w.bm.isNotBlank() && w.fr.isNotBlank() && w.bm != w.fr) Text("🇫🇷 " + w.fr, color = SubText, fontSize = 13.sp)
            }
            TextButton(onClick = { star = st.toggleStar(course, w); onStarChanged() }) { Text(if (star) "⭐" else "☆", fontSize = 22.sp) }
            TextButton(onClick = { sp.say(w.en, course) }) { Text("🔊", fontSize = 22.sp) }
        }
    }
}

// Une phrase : texte entier, sens, et trois façons de l'écouter (normal, lent, mot par mot avec surlignage).
@Composable
fun PhraseCard(
    w: Word, bm: Boolean, sp: Speaker, showMeaning: Boolean = true,
    active: Boolean = false, activeWord: Int = -1, onToggle: (() -> Unit)? = null
) {
    val course = LocalCourse.current
    val scope = rememberCoroutineScope()
    var job by remember { mutableStateOf<Job?>(null) }
    var hi by remember { mutableStateOf(-1) }
    val tokens = remember(w.en) { w.en.trim().split(Regex("\\s+")) }
    val cur = if (active) activeWord else hi
    val meaning = if (bm && w.bm.isNotBlank()) w.bm else w.fr
    Card(
        colors = CardDefaults.cardColors(containerColor = if (active) tint(Color(0xFFFFF3C4)) else tint(Color.White)),
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp).clip(RoundedCornerShape(14.dp))
            .then(if (onToggle != null) Modifier.clickable { onToggle() } else Modifier)
    ) {
        Column(Modifier.padding(start = 14.dp, top = 10.dp, end = 8.dp, bottom = 2.dp)) {
            Text(
                buildAnnotatedString {
                    tokens.forEachIndexed { i, tk ->
                        if (i == cur) withStyle(SpanStyle(background = Color(0xFFFFE082), color = Color.Black, fontWeight = FontWeight.Bold)) { append(tk) }
                        else append(tk)
                        if (i < tokens.lastIndex) append(" ")
                    }
                },
                fontSize = 18.sp, fontWeight = FontWeight.Medium
            )
            if (showMeaning && meaning.isNotBlank()) Text(meaning, color = SubText, fontSize = 14.sp, modifier = Modifier.padding(top = 4.dp))
            Row {
                TextButton(onClick = {
                    job?.cancel(); sp.stop()
                    job = scope.launch { sp.sayAwait(w.en, course, 1f, 0.85f) { st, _ -> hi = sp.wordIndex(w.en, course, st) }; hi = -1 }
                }) { Text("🔊") }
                TextButton(onClick = {
                    job?.cancel(); sp.stop()
                    job = scope.launch { sp.sayAwait(w.en, course, 1f, 0.55f) { st, _ -> hi = sp.wordIndex(w.en, course, st) }; hi = -1 }
                }) { Text("🐢 " + T("Lent", "Lafiya")) }
                TextButton(onClick = {
                    job?.cancel(); sp.stop()
                    job = scope.launch { sp.wordByWord(w.en, course, 0.6f) { hi = it } }
                }) { Text("🔡 " + T("Mot par mot", "Kuma kuma")) }
            }
        }
    }
}

// Fenêtre d'explication d'un mot : sens, écoute normale / lente, lettre par lettre, mot par mot, exemples.
@Composable
fun WordDialog(w: Word, examples: List<Word>, bm: Boolean, sp: Speaker, onDismiss: () -> Unit) {
    val course = LocalCourse.current
    val scope = rememberCoroutineScope()
    var job by remember { mutableStateOf<Job?>(null) }
    var hiLetter by remember { mutableStateOf(-1) }
    var hiWord by remember { mutableStateOf(-1) }
    val multi = w.en.trim().contains(" ")
    val letters = w.en.filter { it.isLetter() }.uppercase()
    val tokens = remember(w.en) { w.en.trim().split(Regex("\\s+")) }
    val close = { job?.cancel(); sp.stop(); onDismiss() }

    AlertDialog(
        onDismissRequest = { close() },
        confirmButton = { TextButton(onClick = { close() }) { Text(T("Fermer", "A datugu")) } },
        title = {
            Text(
                buildAnnotatedString {
                    tokens.forEachIndexed { i, tk ->
                        if (i == hiWord) withStyle(SpanStyle(background = Color(0xFFFFE082), color = Color.Black)) { append(tk) } else append(tk)
                        if (i < tokens.lastIndex) append(" ")
                    }
                },
                fontWeight = FontWeight.Bold, fontSize = 24.sp
            )
        },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                if (w.fr.isNotBlank()) Text("🇫🇷 " + w.fr, fontSize = 17.sp)
                if (w.bm.isNotBlank() && w.bm != w.fr) Text("🇲🇱 " + w.bm, fontSize = 17.sp, modifier = Modifier.padding(top = 4.dp))
                if (bm && w.bm.isBlank()) Text(T("(pas de bambara pour ce mot)", "(bamanankan tɛ yan)"), color = SubText, fontSize = 13.sp)
                Spacer(Modifier.height(10.dp))
                Row {
                    Button(onClick = { job?.cancel(); sp.stop(); sp.say(w.en, course) }, modifier = Modifier.weight(1f).padding(end = 4.dp)) { Text("🔊 " + T("Écouter", "Lamɛn")) }
                    OutlinedButton(onClick = { job?.cancel(); sp.stop(); sp.say(w.en, course, 1f, 0.5f) }, modifier = Modifier.weight(1f).padding(start = 4.dp)) { Text("🐢 " + T("Lent", "Lafiya")) }
                }
                Row(Modifier.padding(top = 6.dp)) {
                    if (letters.length in 2..20 && !multi) OutlinedButton(
                        onClick = { job?.cancel(); sp.stop(); job = scope.launch { sp.spell(w.en, course) { hiLetter = it } } },
                        modifier = Modifier.weight(1f).padding(end = 4.dp)
                    ) { Text("🔤 " + T("Épeler", "Sɛbɛn")) }
                    if (multi) OutlinedButton(
                        onClick = { job?.cancel(); sp.stop(); job = scope.launch { sp.wordByWord(w.en, course, 0.55f) { hiWord = it } } },
                        modifier = Modifier.weight(1f)
                    ) { Text("🔡 " + T("Mot par mot", "Kuma kuma")) }
                }
                if (letters.length in 2..20 && !multi) {
                    Text(
                        buildAnnotatedString {
                            letters.forEachIndexed { i, ch ->
                                if (i == hiLetter) withStyle(SpanStyle(background = Color(0xFFFFE082), color = Color.Black, fontWeight = FontWeight.Bold)) { append(ch.toString()) } else append(ch.toString())
                                if (i < letters.lastIndex) append("  ")
                            }
                        },
                        fontSize = 22.sp, modifier = Modifier.padding(top = 10.dp)
                    )
                }
                if (examples.isNotEmpty()) {
                    Text(T("Exemples :", "Misaliw :"), fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 14.dp))
                    examples.forEach { ex ->
                        Column(Modifier.fillMaxWidth().clickable { job?.cancel(); sp.stop(); sp.say(ex.en, course) }.padding(vertical = 5.dp)) {
                            Text("🔊 " + ex.en, fontSize = 16.sp)
                            val m = if (bm && ex.bm.isNotBlank()) ex.bm else ex.fr
                            if (m.isNotBlank()) Text(m, color = SubText, fontSize = 13.sp)
                        }
                    }
                }
            }
        }
    )
}

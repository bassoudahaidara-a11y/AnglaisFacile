package com.bassouda.anglais

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.MediaController
import android.widget.VideoView
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

private fun openUrl(ctx: Context, u: String) {
    try {
        ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(u)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    } catch (e: Exception) { }
}

@Composable
fun VideosScreen(chap: Int, onBack: () -> Unit, onPlay: (String) -> Unit) {
    val course = LocalCourse.current
    val store = LocalStore.current
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var tick by remember { mutableStateOf(0) }
    val progress = remember { mutableStateMapOf<String, Int>() }
    val errors = remember { mutableStateMapOf<String, String>() }
    var title by remember { mutableStateOf("") }
    var url by remember { mutableStateOf("") }
    var msg by remember { mutableStateOf("") }
    val list = remember(course, chap, tick) {
        store.allVideos().filter { it.course == course && (chap < 0 || it.chap == chap) }
    }

    Page(T("🎥 Vidéos", "🎥 Vidéo"), onBack) {
        Box1 {
            Text(T("Les vidéos téléchargées restent dans l'application et se regardent sans internet. Pour télécharger, il faut un lien direct vers un fichier vidéo (.mp4). Les liens YouTube s'ouvrent sur YouTube : ils ne peuvent pas être téléchargés ici.",
                "Vidéo minnu bɛ jigin, u bɛ to application kɔnɔ, i bɛ se ka u filɛ internɛti t'a la. Ka jigin, lien direct (.mp4) ka kan. YouTube lien bɛ da YouTube kan, u tɛ jigin yan."))
        }
        if (list.isEmpty()) Text(T("Aucune vidéo ici pour l'instant. Ajoute un lien ci-dessous.", "Vidéo si tɛ yan fɔlɔ. Lien dɔ fara a kan."), color = SubText)
        list.forEach { v ->
            val has = store.isDownloaded(v)
            val isYt = v.url.contains("youtube.com") || v.url.contains("youtu.be")
            val pr = progress[v.id]
            Box1 {
                Text(v.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(Modifier.height(6.dp))
                when {
                    pr != null -> {
                        LinearProgressIndicator(progress = { pr / 100f }, modifier = Modifier.fillMaxWidth())
                        Text("⬇ $pr %")
                    }
                    has -> Row {
                        Button(onClick = { onPlay(v.id) }) { Text(T("▶ Regarder", "▶ Filɛ")) }
                        Spacer(Modifier.width(8.dp))
                        OutlinedButton(onClick = { store.delete(v); tick++ }) { Text("🗑") }
                    }
                    isYt -> Button(onClick = { openUrl(ctx, v.url) }) { Text(T("🔎 Ouvrir sur YouTube", "🔎 YouTube da")) }
                    else -> Button(onClick = {
                        if (!progress.containsKey(v.id)) {
                            progress[v.id] = 0
                            errors.remove(v.id)
                            scope.launch(Dispatchers.IO) {
                                val err = store.download(v) { p -> progress[v.id] = p }
                                progress.remove(v.id)
                                if (err != null) errors[v.id] = err
                                tick++
                            }
                        }
                    }) { Text(T("⬇ Télécharger", "⬇ Jigin")) }
                }
                errors[v.id]?.let { Text("⚠ $it", color = Red) }
                if (store.isUser(v.id)) TextButton(onClick = { store.delete(v); store.removeVideo(v.id); tick++ }) {
                    Text(T("Retirer de la liste", "A bɔ lisɛ kɔnɔ"))
                }
            }
        }

        Sec(T("➕ Ajouter un lien de vidéo", "➕ Vidéo lien fara"))
        OutlinedTextField(
            value = title, onValueChange = { title = it }, singleLine = true,
            label = { Text(T("Titre", "Tɔgɔ")) }, modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = url, onValueChange = { url = it }, singleLine = true,
            label = { Text("https://…/video.mp4") }, modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)
        )
        Button(onClick = {
            val u = url.trim()
            if (!u.startsWith("http://") && !u.startsWith("https://")) {
                msg = "⚠ " + "Le lien doit commencer par https://"
            } else {
                store.addVideo(VideoItem(store.makeId(u), course, chap, title.trim().ifBlank { "Vidéo" }, u))
                title = ""; url = ""
                msg = "✅ OK"
                tick++
            }
        }) { Text(T("Ajouter", "Fara a kan")) }
        if (msg.isNotEmpty()) Text(msg)
        Spacer(Modifier.height(20.dp))
    }
}

@Composable
fun PlayerScreen(id: String, onBack: () -> Unit) {
    val store = LocalStore.current
    val v = remember(id) { store.allVideos().firstOrNull { it.id == id } }
    Page("▶ " + (v?.title ?: ""), onBack) {
        if (v == null || !store.isDownloaded(v)) {
            Text(T("Vidéo introuvable. Télécharge-la d'abord.", "Vidéo ma sɔrɔ. A jigin fɔlɔ."))
        } else {
            val f = store.file(v)
            AndroidView(
                factory = { c ->
                    VideoView(c).apply {
                        val mc = MediaController(c)
                        mc.setAnchorView(this)
                        setMediaController(mc)
                        setVideoURI(Uri.fromFile(f))
                        setOnPreparedListener { start() }
                    }
                },
                modifier = Modifier.fillMaxWidth().height(280.dp)
            )
        }
    }
}

@Composable
fun FlashScreen(sp: Speaker, chap: Int, onBack: () -> Unit) {
    val course = LocalCourse.current
    val store = LocalStore.current
    val bm = LocalLang.current == "bm"
    val chaps = chapsOf(course)
    val all = remember(course, chap) { (if (chap == -2) store.starredWords(course) else if (chap >= 0) chaps[chap].words else chaps.flatMap { it.words }).distinctBy { it.en } }
    var onlyReview by remember { mutableStateOf(false) }
    var seed by remember { mutableStateOf(0) }
    var known by remember(course) { mutableStateOf(store.known(course)) }
    val deck = remember(all, onlyReview, seed) { (if (onlyReview) all.filter { it.en !in known } else all).shuffled() }
    var i by remember(deck) { mutableStateOf(0) }
    var flipped by remember(deck) { mutableStateOf(false) }

    Page(T("🃏 Cartes de mots", "🃏 Kuma kartiw"), onBack) {
        Text(T("Mots connus : ", "Kuma minnu lɔnnen bɛ : ") + "${all.count { it.en in known }} / ${all.size}", fontWeight = FontWeight.Bold)
        Row(Modifier.padding(vertical = 6.dp)) {
            if (!onlyReview) Button(onClick = {}) { Text(T("Tous", "Bɛɛ")) } else OutlinedButton(onClick = { onlyReview = false }) { Text(T("Tous", "Bɛɛ")) }
            Spacer(Modifier.width(8.dp))
            if (onlyReview) Button(onClick = {}) { Text(T("À revoir", "A segin")) } else OutlinedButton(onClick = { onlyReview = true }) { Text(T("À revoir", "A segin")) }
        }
        if (deck.isEmpty() || i >= deck.size) {
            Text("🎉 " + T("Série terminée !", "A banna !"), fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Big(T("🔁 Recommencer", "🔁 Segin")) { seed++ }
        } else {
            val w = deck[i]
            LaunchedEffect(i, deck) { sp.say(w.en, course) }
            Text("${i + 1} / ${deck.size}", color = SubText)
            Box1(Color(0xFFFFF8E1)) {
                Column(
                    Modifier.fillMaxWidth().clickable { flipped = !flipped }.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(w.en, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(12.dp))
                    if (flipped) Text(if (bm) w.bm else w.fr, fontSize = 20.sp)
                    else Text(T("Touche pour voir le sens", "Digi ka a kɔrɔ filɛ"), color = SubText)
                }
            }
            Button(onClick = { sp.say(w.en, course) }) { Text("🔊") }
            Row(Modifier.padding(top = 8.dp)) {
                Button(onClick = {
                    store.setKnown(course, w.en, true); known = store.known(course); i++; flipped = false
                }) { Text(T("✅ Je sais", "✅ N b'a lɔn")) }
                Spacer(Modifier.width(8.dp))
                OutlinedButton(onClick = {
                    store.setKnown(course, w.en, false); known = store.known(course); i++; flipped = false
                }) { Text(T("🔁 À revoir", "🔁 A segin")) }
            }
        }
    }
}

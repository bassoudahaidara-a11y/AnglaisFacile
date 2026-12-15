package com.bassouda.anglais

import android.Manifest
import android.content.Intent
import android.speech.tts.TextToSpeech
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun Choice(selected: Boolean, label: String, onClick: () -> Unit) {
    if (selected) Button(onClick = {}, contentPadding = PaddingValues(horizontal = 14.dp)) { Text(label) }
    else OutlinedButton(onClick = onClick, contentPadding = PaddingValues(horizontal = 14.dp)) { Text(label) }
    Spacer(Modifier.width(8.dp))
}

// ------------------------------------------------------------------ Réglages
@Composable
fun SettingsScreen(sp: Speaker, lang: String, setLang: (String) -> Unit, textScale: Float, setTextScale: (Float) -> Unit, theme: Int, setTheme: (Int) -> Unit, onDev: () -> Unit, onBack: () -> Unit) {
    val st = LocalStore.current
    var rate by remember { mutableStateOf(st.rate()) }
    var confirm by remember { mutableStateOf(false) }
    var done by remember { mutableStateOf(false) }
    val ctx = LocalContext.current
    var goal by remember { mutableStateOf(st.dailyGoal()) }
    var soundsOn by remember { mutableStateOf(st.sounds()) }
    var backupText by remember { mutableStateOf("") }
    var backupMsg by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()
    var engine by remember { mutableStateOf(st.ttsEngine()) }
    var online by remember { mutableStateOf(st.preferOnline()) }
    var pause by remember { mutableStateOf(st.pauseMs()) }
    var diag by remember { mutableStateOf("") }
    var accent by remember { mutableStateOf(st.accent()) }
    var voiceTick by remember { mutableStateOf(0) }
    var remindOn by remember { mutableStateOf(st.reminderOn()) }
    var remindHour by remember { mutableStateOf(st.reminderHour()) }
    val permLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { _ -> }

    Page(T("⚙️ Réglages", "⚙️ Sigili"), onBack) {
        Sec(T("Langue des explications", "Ɲɛfɔli kan"))
        Row {
            Choice(lang == "fr", "Français") { setLang("fr") }
            Choice(lang == "bm", "Bamanankan") { setLang("bm") }
        }
        Sec(T("Taille du texte", "Sɛbɛn bonya"))
        Row {
            listOf(0.9f to "A−", 1f to "A", 1.2f to "A+", 1.4f to "A++").forEach { (v, label) ->
                Choice(textScale == v, label) { setTextScale(v) }
            }
        }
        Sec(T("Thème", "Ɲɛnamaya cogo"))
        Row {
            Choice(theme == 0, T("Auto", "Yɛrɛ")) { setTheme(0) }
            Choice(theme == 1, "☀️ " + T("Clair", "Yeelen")) { setTheme(1) }
            Choice(theme == 2, "🌙 " + T("Sombre", "Dibi")) { setTheme(2) }
        }
        Sec(T("Rappel d'étude chaque jour", "Kalan hakilijigin don o don"))
        Box1 {
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Switch(checked = remindOn, onCheckedChange = { on ->
                    remindOn = on
                    st.setReminder(on, remindHour)
                    if (on) {
                        if (Build.VERSION.SDK_INT >= 33) permLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                        Reminder.schedule(ctx, remindHour)
                    } else {
                        Reminder.cancel(ctx)
                    }
                })
                Spacer(Modifier.width(10.dp))
                Text(T("Me rappeler d'étudier", "N hakili jigin kalan na"))
            }
            Row(Modifier.padding(top = 8.dp)) {
                listOf(7, 12, 18, 20).forEach { h ->
                    Choice(remindHour == h, "${h} h") {
                        remindHour = h
                        st.setReminder(remindOn, h)
                        if (remindOn) Reminder.schedule(ctx, h)
                    }
                }
            }
            Text(T("Tu reçois une notification seulement si tu n'as pas encore étudié ce jour-là.", "Notification bɛ na dɔrɔn ni i ma kalan o don na."), color = SubText, fontSize = 13.sp)
        }
        Sec(T("🎯 Objectif quotidien et sons", "🎯 Don o don ɲɛ"))
        Box1 {
            Text(T("Combien d'XP veux-tu gagner chaque jour avec le Parcours ?", "XP joli i b'a fɛ ka sɔrɔ don o don ?"), fontSize = 14.sp)
            Row(Modifier.padding(top = 6.dp)) {
                listOf(10, 20, 50, 100).forEach { v -> Choice(goal == v, "$v XP") { goal = v; st.setDailyGoal(v) } }
            }
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically, modifier = Modifier.padding(top = 4.dp)) {
                Switch(checked = soundsOn, onCheckedChange = { soundsOn = it; st.setSounds(it) })
                Spacer(Modifier.width(10.dp))
                Text(T("Sons et vibrations dans les exercices", "Kan ni jigijigi baara kɔnɔ"))
            }
        }
        Sec(T("Voix et accent (pour bien entendre l'anglais)", "Kan ɲuman sugandi"))
        Box1 {
            Text(T("Accent de l'anglais :", "Angilɛkan cogo :"), fontWeight = FontWeight.Bold)
            Row(Modifier.padding(top = 6.dp)) {
                listOf("US" to "🇺🇸 US", "UK" to "🇬🇧 UK", "AU" to "🇦🇺 AU", "IN" to "🇮🇳 IN").forEach { (code, label) ->
                    Choice(accent == code, label) { accent = code; st.setAccent(code); sp.accent = code; sp.resetVoiceCache(); voiceTick++; sp.say("Hello! This is my voice. How are you today?", "en") }
                }
            }
            OutlinedButton(
                onClick = {
                    try { ctx.startActivity(Intent(TextToSpeech.Engine.ACTION_INSTALL_TTS_DATA).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }
                    catch (e: Exception) {
                        try { ctx.startActivity(Intent("com.android.settings.TTS_SETTINGS").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) } catch (e2: Exception) { }
                    }
                },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
            ) { Text("⬇ " + T("Installer / améliorer les voix", "Kan ɲuman sigi")) }
            OutlinedButton(onClick = { voiceTick++ }, modifier = Modifier.fillMaxWidth()) { Text("🔄 " + T("Actualiser la liste des voix", "Lisɛ kura")) }
            Text(
                T("Conseil : installe les voix de haute qualité (★★★) de « Synthèse vocale Google » pour une voix plus naturelle, puis choisis-en une ci-dessous.",
                    "Laadilikan : kan ɲuman ★★★ sigi, o kɔ i kelen sugandi."),
                color = SubText, fontSize = 13.sp, modifier = Modifier.padding(top = 6.dp)
            )
        }
        Sec(T("Qualité de la lecture", "Kalan ɲumanya"))
        Box1 {
            Text(T("Le moteur « Google » donne en général la voix la plus naturelle. « Auto » choisit Google s'il est installé.", "Google moteur bɛ kan ɲuman di. « Auto » bɛ Google sugandi ni a sigilen bɛ."), fontSize = 14.sp)
            val engs = remember(voiceTick) { sp.engines() }
            Row(
                Modifier.fillMaxWidth().clickable { engine = null; st.setTtsEngine(null); sp.setEngine(null); voiceTick++ }.padding(vertical = 4.dp),
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
            ) {
                RadioButton(selected = engine == null, onClick = null)
                Spacer(Modifier.width(8.dp))
                Text(T("Auto (Google si possible)", "Auto (Google ni a bɛ yen)"))
            }
            engs.forEach { (pkg, label) ->
                Row(
                    Modifier.fillMaxWidth().clickable { engine = pkg; st.setTtsEngine(pkg); sp.setEngine(pkg); voiceTick++ }.padding(vertical = 4.dp),
                    verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                ) {
                    RadioButton(selected = engine == pkg, onClick = null)
                    Spacer(Modifier.width(8.dp))
                    Text(label)
                }
            }
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically, modifier = Modifier.padding(top = 6.dp)) {
                Switch(checked = online, onCheckedChange = { online = it; st.setPreferOnline(it); sp.preferOnline = it; sp.resetVoiceCache() })
                Spacer(Modifier.width(10.dp))
                Text(T("Autoriser les voix en ligne (souvent plus naturelles)", "Kan internɛti la ye ɲuman ye"), fontSize = 14.sp)
            }
            Text(T("Pause entre les phrases (lecture des livres) :", "Lafiya kuma cɛ :"), modifier = Modifier.padding(top = 8.dp), fontSize = 14.sp)
            Row(Modifier.padding(top = 4.dp)) {
                listOf(0, 300, 500, 800).forEach { v ->
                    Choice(pause == v, if (v == 0) "0 s" else "${v / 1000.0} s") { pause = v; st.setPauseMs(v); sp.pauseMs = v }
                }
            }
            Row(Modifier.padding(top = 6.dp)) {
                OutlinedButton(onClick = {
                    scope.launch { sp.readAll(listOf("Good morning. My name is Awa.", "I live in Bamako, and I love learning English.", "Thank you for listening."), "en", 0.85f, sp.pauseMs, { _ -> }) }
                }) { Text("🎧 EN") }
                Spacer(Modifier.width(8.dp))
                OutlinedButton(onClick = {
                    scope.launch { sp.readAll(listOf("Bonjour. Je m'appelle Awa.", "J'habite à Bamako et j'aime apprendre le français.", "Merci de m'avoir écoutée."), "fr", 0.85f, sp.pauseMs, { _ -> }) }
                }) { Text("🎧 FR") }
                Spacer(Modifier.width(8.dp))
                OutlinedButton(onClick = { diag = sp.diagnostic("en") + "\n" + sp.diagnostic("fr") }) { Text("🔍") }
            }
            if (diag.isNotEmpty()) Text(diag, fontSize = 12.sp, color = SubText, modifier = Modifier.padding(top = 6.dp))
        }
        VoiceList("en", sp, voiceTick)
        VoiceList("fr", sp, voiceTick)
        Sec(T("Vitesse de la voix", "Kan teliya"))
        Row {
            listOf(0.5f, 0.75f, 1f, 1.25f).forEach { v ->
                Choice(rate == v, "${v}×") { rate = v; st.setRate(v); sp.userRate = v }
            }
        }
        Text(T("0.5× = très lente · 0.75× = lente (conseillé) · 1× = normale. Plus le nombre est petit, plus la voix est lente.", "0.5× = ka lafiya kosɛbɛ · 1× = cogo ɲuman."), color = SubText, fontSize = 13.sp)
        Row(Modifier.padding(top = 4.dp)) {
            OutlinedButton(onClick = { sp.say("Hello! How are you today?", "en") }) { Text("🔊 English") }
            Spacer(Modifier.width(8.dp))
            OutlinedButton(onClick = { sp.say("Bonjour ! Comment allez-vous aujourd'hui ?", "fr") }) { Text("🔊 Français") }
        }
        Sec(T("🛠 Espace développeur", "🛠 Dɛmɛbaga yɔrɔ"))
        Box1 {
            Text(T("Modifier les fichiers de l'application (chapitres, packs, sauvegardes), les ouvrir dans Termux ou une autre application, et mettre l'application à niveau sans la réinstaller. Protégé par un mot de passe.",
                "Application fichiew yɛlɛma, Termux la a da, ani ka application kura sɔrɔ. Gundo bɛ a la."), fontSize = 14.sp)
            Button(onClick = onDev, modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) { Text("🔐 " + T("Ouvrir (mot de passe)", "Da (gundo)")) }
        }
        Sec(T("💾 Sauvegarde de mes progrès", "💾 N ka ɲɛtaa mara"))
        Box1 {
            Text(T("Sauvegarde tes progrès, tes mots ⭐, tes réglages et tes packs/livres. Utile avant de désinstaller l'application ou de changer de téléphone.",
                "N ka ɲɛtaa, ⭐ kumaw ani packs mara sani i ka application bɔ."), fontSize = 14.sp)
            Button(
                onClick = {
                    val send = Intent(Intent.ACTION_SEND).apply { type = "text/plain"; putExtra(Intent.EXTRA_TEXT, st.exportAll()) }
                    try { ctx.startActivity(Intent.createChooser(send, "Langues Facile").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) } catch (e: Exception) { }
                },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
            ) { Text("📤 " + T("Sauvegarder (envoyer le texte)", "Mara (sɛbɛn ci)")) }
            Text(T("Envoie-toi le texte (WhatsApp, e-mail, Notes…) et garde-le.", "Sɛbɛn ci i yɛrɛ ma ka a mara."), color = SubText, fontSize = 13.sp)
            OutlinedTextField(
                value = backupText, onValueChange = { backupText = it },
                label = { Text(T("Colle ici ta sauvegarde pour restaurer", "Mara sɛbɛn da yan")) },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp).heightIn(min = 80.dp), maxLines = 4
            )
            val restoreSuccessMessage = "✅ " + T("Progrès restaurés. Ferme et rouvre l'application pour tout appliquer.", "A segira. Application datugu ka a da kokura.")
            val restoreErrorMessage = "❌ " + T("Sauvegarde invalide.", "Mara sɛbɛn tɛ ɲi.")
            OutlinedButton(
                onClick = {
                    val ok = st.importAll(backupText.trim())
                    if (ok) {
                        Packs.load(ctx, st)
                        sp.userRate = st.rate()
                        sp.voiceEn = st.voice("en")
                        sp.voiceFr = st.voice("fr")
                        sp.accent = st.accent()
                        sp.resetVoiceCache()
                        backupText = ""
                    }
                    backupMsg = if (ok) restoreSuccessMessage else restoreErrorMessage
                },
                enabled = backupText.isNotBlank(), modifier = Modifier.fillMaxWidth()
            ) { Text("♻️ " + T("Restaurer", "Segin")) }
            if (backupMsg.isNotEmpty()) Text(backupMsg, modifier = Modifier.padding(top = 6.dp))
        }
        Sec(T("Mes données", "N ka fɛnw"))
        Box1 {
            Text(T("Les progrès (chapitres vus, scores, mots connus) sont enregistrés sur ton téléphone.", "I ka ɲɛtaa bɛ to i ka telefɔni kan."))
            if (!confirm) OutlinedButton(onClick = { confirm = true; done = false }, modifier = Modifier.padding(top = 8.dp)) { Text(T("🗑 Effacer mes progrès", "🗑 Ɲɛtaa bɔ")) }
            else Row(Modifier.padding(top = 8.dp)) {
                Button(onClick = { st.resetProgress(); confirm = false; done = true }, colors = ButtonDefaults.buttonColors(containerColor = Red)) { Text(T("Oui, effacer", "Awɔ, a bɔ")) }
                Spacer(Modifier.width(8.dp))
                OutlinedButton(onClick = { confirm = false }) { Text(T("Annuler", "A to")) }
            }
            if (done) Text("✅ " + T("Progrès effacés.", "Ɲɛtaa bɔra."), modifier = Modifier.padding(top = 6.dp))
        }
        Sec(T("À propos", "Kuma kan"))
        Box1 {
            Text("Langues Facile · v2.0", fontWeight = FontWeight.Bold)
            Text(T("Apprendre l'anglais et améliorer son français. Gratuit, sans clé, sans compte. Les chapitres peuvent être ajoutés sans réinstaller (menu Packs).",
                "Angilɛkan kalan ani faransikan ɲɛnabɔ. Fɛn t'a la. Chapitre kura bɛ se ka fara a kan (Packs)."), color = SubText)
        }
        Spacer(Modifier.height(20.dp))
    }
}

// ------------------------------------------------------------------ Packs & mises à jour
@Composable
fun PacksScreen(onBack: () -> Unit) {
    val ctx = LocalContext.current
    val st = LocalStore.current
    val scope = rememberCoroutineScope()
    var msg by remember { mutableStateOf("") }
    var url by remember { mutableStateOf(st.updateUrl()) }
    var pasted by remember { mutableStateOf("") }
    var auto by remember { mutableStateOf(st.autoUpdate()) }
    var busy by remember { mutableStateOf(false) }
    val packs = Packs.installed().also { Packs.version }

    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            msg = try {
                val text = ctx.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() } ?: ""
                Packs.install(ctx, st, text)
            } catch (e: Exception) {
                "❌ Lecture du fichier impossible."
            }
        }
    }

    Page(T("📦 Packs & mises à jour", "📦 Chapitre kura"), onBack) {
        Box1(Color(0xFFE8F5E9)) {
            Text(T("Ajoute de nouveaux chapitres SANS réinstaller l'application : importe un fichier pack (.json), colle son texte, ou active les mises à jour automatiques avec un lien.",
                "Chapitre kura fara a kan fɔlɔ ka application sigi kokura : pack (.json) don, walima lien da a la."), fontSize = 15.sp)
        }

        Sec(T("Packs installés", "Pack sigilenw"))
        if (packs.isEmpty()) Text(T("Aucun pack pour l'instant.", "Pack si tɛ yen fɔlɔ."), color = SubText)
        packs.forEach { p ->
            Box1 {
                Text(p.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text((if (p.course == "fr") "🇫🇷 " else "🇬🇧 ") + "${p.chapters.size} " + T("chapitre(s)", "chapitre") + " · ${p.books.size} " + T("livre(s)", "gafe") + " · v${p.version}", color = SubText, fontSize = 13.sp)
                TextButton(onClick = { Packs.remove(ctx, st, p.id); msg = "🗑 " + p.title }) { Text(T("Supprimer ce pack", "A bɔ")) }
            }
        }

        Sec(T("Importer un pack", "Pack don"))
        Button(onClick = { picker.launch(arrayOf("application/json", "text/plain", "*/*")) }) { Text(T("📂 Choisir un fichier .json", "📂 Fichier .json sugandi")) }
        OutlinedTextField(
            value = pasted, onValueChange = { pasted = it },
            label = { Text(T("Ou colle le texte du pack ici", "Walima pack sɛbɛn da yan")) },
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp).heightIn(min = 90.dp), maxLines = 6
        )
        Button(onClick = { msg = Packs.install(ctx, st, pasted.trim()); if (msg.startsWith("✅")) pasted = "" }, enabled = pasted.isNotBlank(), modifier = Modifier.padding(top = 6.dp)) {
            Text(T("Installer", "Sigi"))
        }

        Sec(T("🌐 Mises à jour automatiques", "🌐 Kura-kura"))
        OutlinedTextField(
            value = url, onValueChange = { url = it }, singleLine = true,
            label = { Text("https://…/packs/index.json") }, modifier = Modifier.fillMaxWidth()
        )
        Row(Modifier.padding(top = 6.dp), verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            Switch(checked = auto, onCheckedChange = { auto = it; st.setAutoUpdate(it) })
            Spacer(Modifier.width(8.dp))
            Text(T("Vérifier au démarrage", "A lajɛ daminɛ la"))
        }
        Button(
            onClick = {
                st.setUpdateUrl(url.trim())
                if (!busy && url.isNotBlank()) {
                    busy = true
                    msg = "⏳ …"
                    scope.launch(Dispatchers.IO) {
                        val log = Packs.checkUpdates(ctx, st, url.trim())
                        st.setLastCheck(SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.FRANCE).format(Date()))
                        msg = log.joinToString("\n")
                        busy = false
                    }
                }
            },
            enabled = !busy && url.isNotBlank(), modifier = Modifier.padding(top = 6.dp)
        ) { Text(T("🔄 Vérifier maintenant", "🔄 Lajɛ sisan")) }
        if (st.lastCheck().isNotEmpty()) Text(T("Dernière vérification : ", "Laban lajɛ : ") + st.lastCheck(), color = SubText, fontSize = 13.sp, modifier = Modifier.padding(top = 4.dp))
        if (msg.isNotEmpty()) Box1(Color(0xFFFFF8E1)) { Text(msg) }

        Sec(T("ℹ️ Comment faire ?", "ℹ️ A kɛ cogo di ?"))
        Box1 {
            Text(T("1) Demande un pack à Claude (« fais-moi un pack JSON de 5 chapitres sur… ») ou utilise le fichier exemple du dossier packs du projet.\n2) Enregistre le fichier .json sur ton téléphone puis importe-le ici.\n3) Pour les mises à jour automatiques : mets index.json et tes packs dans un dépôt GitHub public, puis colle le lien « raw » de index.json.\nLe guide complet est dans packs/LISEZMOI.md.",
                "1) Claude ɲini pack kan. 2) Fichier .json mara telefɔni kan, ka a don yan. 3) Kura-kura kama : GitHub la lien raw da yan. Guide bɛ packs/LISEZMOI.md la."), fontSize = 14.sp)
        }
        Spacer(Modifier.height(20.dp))
    }
}

// ------------------------------------------------------------------ Recherche
private data class Hit(val chap: Int, val w: Word)

@Composable
fun SearchScreen(sp: Speaker, onBack: () -> Unit, onOpen: (Int) -> Unit) {
    val course = LocalCourse.current
    val bm = LocalLang.current == "bm"
    val chaps = chapsOf(course)
    var query by remember { mutableStateOf("") }
    val hits = remember(query, course, Packs.version) {
        val qn = Tools.norm(query, false)
        if (qn.length < 2) emptyList()
        else chaps.flatMapIndexed { i, c ->
            (c.words + c.phrases).filter { Tools.norm(it.en, false).contains(qn) || Tools.norm(it.fr, false).contains(qn) || Tools.norm(it.bm, false).contains(qn) }.map { Hit(i, it) }
        }.take(60)
    }
    Page(T("🔍 Chercher un mot", "🔍 Kuma ɲini"), onBack) {
        OutlinedTextField(
            value = query, onValueChange = { query = it }, singleLine = true,
            label = { Text(T("Mot ou phrase (anglais, français, bambara)", "Kuma (angilɛkan, faransikan, bamanankan)")) },
            modifier = Modifier.fillMaxWidth()
        )
        if (query.length >= 2 && hits.isEmpty()) Text(T("Aucun résultat.", "Foyi ma sɔrɔ."), color = SubText, modifier = Modifier.padding(top = 10.dp))
        hits.forEach { h ->
            Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Column(Modifier.weight(1f).clickable { sp.say(h.w.en, course) }) {
                    Text("🔊 ${h.w.en}", fontWeight = FontWeight.Bold)
                    Text(if (bm) h.w.bm else h.w.fr, color = SubText, fontSize = 14.sp)
                    Text("${chaps[h.chap].emoji} ${h.chap + 1}. ${chTitle(chaps[h.chap], bm)}", color = Green, fontSize = 12.sp)
                }
                TextButton(onClick = { onOpen(h.chap) }) { Text("📚") }
            }
        }
        Spacer(Modifier.height(20.dp))
    }
}

// ------------------------------------------------------------------ Progrès
@Composable
fun StatsScreen(onBack: () -> Unit) {
    val st = LocalStore.current
    Page(T("📊 Mes progrès", "📊 N ka ɲɛtaa"), onBack) {
        Box1(Color(0xFFFFEBEE)) { Text("🔥 " + T("Série d'étude : ${st.streak()} jour(s)", "Kalan don : ${st.streak()}"), fontSize = 18.sp, fontWeight = FontWeight.Bold) }
        val days = st.activeDays()
        val fmt = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US)
        val last14 = (13 downTo 0).map { off ->
            val cal = java.util.Calendar.getInstance()
            cal.add(java.util.Calendar.DAY_OF_YEAR, -off)
            fmt.format(cal.time)
        }
        Box1 {
            Text(T("Activité des 14 derniers jours", "Don 14 laban baara"), fontWeight = FontWeight.Bold)
            Row(Modifier.padding(top = 8.dp)) {
                last14.forEach { dte -> Box(Modifier.padding(1.5.dp).size(16.dp).background(if (dte in days) Green else tint(Color(0xFFE0E0E0)), androidx.compose.foundation.shape.RoundedCornerShape(4.dp))) }
            }
            Text("📅 ${days.size} " + T("jour(s) d'étude au total", "kalan don bɛɛ"), color = SubText, fontSize = 13.sp, modifier = Modifier.padding(top = 6.dp))
        }
        val last7 = (6 downTo 0).map { off ->
            val cal = java.util.Calendar.getInstance()
            cal.add(java.util.Calendar.DAY_OF_YEAR, -off)
            fmt.format(cal.time)
        }
        val xps = last7.map { st.xpOn(it) }
        val goalXp = st.dailyGoal()
        val maxXp = maxOf(xps.maxOrNull() ?: 0, goalXp)
        Box1 {
            Text("⚡ " + T("XP des 7 derniers jours", "XP don 7 laban"), fontWeight = FontWeight.Bold)
            Row(Modifier.fillMaxWidth().height(100.dp).padding(top = 8.dp), verticalAlignment = androidx.compose.ui.Alignment.Bottom, horizontalArrangement = Arrangement.SpaceEvenly) {
                xps.forEach { v ->
                    Column(horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally, verticalArrangement = Arrangement.Bottom) {
                        Text("$v", fontSize = 10.sp, color = SubText)
                        Box(Modifier.width(24.dp).height((6 + 60f * v / maxXp).dp).background(if (v >= goalXp) Green else Gold, androidx.compose.foundation.shape.RoundedCornerShape(4.dp)))
                    }
                }
            }
        }
        listOf("en" to "🇬🇧 " + T("Anglais", "Angilɛkan"), "fr" to "🇫🇷 " + T("Français", "Faransikan")).forEach { (course, label) ->
            val chaps = chapsOf(course)
            val n = chaps.size
            val done = (0 until n).count { st.done(course, it) }
            val bests = (0 until n).map { st.best(course, it) }.filter { it >= 0 }
            val avg = if (bests.isEmpty()) 0 else bests.sum() / bests.size
            val allWords = chaps.flatMap { it.words }.map { it.en }.distinct()
            val known = st.known(course).count { it in allWords }
            Sec(label)
            Box1 {
                Text(T("Chapitres vus : $done / $n", "Chapitre ye : $done / $n"))
                LinearProgressIndicator(progress = { if (n == 0) 0f else done / n.toFloat() }, modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp))
                Text(T("Score moyen aux quiz : $avg %", "Quiz score : $avg %"))
                Text(T("Mots connus : $known / ${allWords.size}", "Kuma lɔnnen : $known / ${allWords.size}"))
                LinearProgressIndicator(progress = { if (allWords.isEmpty()) 0f else known / allWords.size.toFloat() }, modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp))
            }
        }
        Spacer(Modifier.height(20.dp))
    }
}

@Composable
fun VoiceList(course: String, sp: Speaker, refresh: Int) {
    val st = LocalStore.current
    var chosen by remember(course) { mutableStateOf(st.voice(course)) }
    val voices = remember(course, refresh) { sp.voicesFor(course) }
    val test = if (course == "fr") "Bonjour ! Ceci est ma voix. Comment allez-vous aujourd'hui ?" else "Hello! This is my voice. How are you today?"
    Text(if (course == "fr") "🇫🇷 " + T("Voix françaises", "Faransi kanw") else "🇬🇧 " + T("Voix anglaises", "Angilɛ kanw"), fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 8.dp))
    if (voices.isEmpty()) {
        Text(T("Aucune voix trouvée. Appuie sur « Installer / améliorer les voix ».", "Kan si ma sɔrɔ. « Kan ɲuman sigi » digi."), color = SubText, fontSize = 13.sp)
    } else {
        Row(Modifier.fillMaxWidth().clickable { chosen = null; st.setVoice(course, null); sp.setVoiceName(course, null); sp.say(test, course) }.padding(vertical = 4.dp), verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            RadioButton(selected = chosen == null, onClick = null)
            Spacer(Modifier.width(8.dp))
            Text(T("Automatique (la meilleure voix)", "Yɛrɛ (kan ɲuman)"))
        }
        voices.take(14).forEach { v ->
            Row(Modifier.fillMaxWidth().clickable { chosen = v.name; st.setVoice(course, v.name); sp.setVoiceName(course, v.name); sp.say(test, course) }.padding(vertical = 4.dp), verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                RadioButton(selected = chosen == v.name, onClick = null)
                Spacer(Modifier.width(8.dp))
                Text(v.label, fontSize = 14.sp)
            }
        }
    }
}

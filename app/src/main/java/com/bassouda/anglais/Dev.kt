package com.bassouda.anglais

import android.content.ClipData
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.FileProvider
import androidx.documentfile.provider.DocumentFile
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

// Espace développeur : protégé par un mot de passe (créé à la première ouverture, stocké haché sur le téléphone).
@Composable
fun DevScreen(sp: Speaker, onBack: () -> Unit) {
    var unlocked by remember { mutableStateOf(false) }
    if (unlocked) DevPanel(sp, onBack) else DevGate(onBack) { unlocked = true }
}

@Composable
fun DevGate(onBack: () -> Unit, onOk: () -> Unit) {
    val st = LocalStore.current
    val hasPw = st.hasDevPassword()
    var pw by remember { mutableStateOf("") }
    var pw2 by remember { mutableStateOf("") }
    var err by remember { mutableStateOf("") }
    var fails by remember { mutableStateOf(0) }
    var lockUntil by remember { mutableStateOf(0L) }
    val tooManyAttempts = "⏳ " + T("Trop d'essais. Attends quelques secondes.", "Nɔɔni caman. I ka kɔrɔ dɔɔnin.")
    val minimumPassword = "❌ " + T("4 caractères minimum.", "4 bɛɛ ka dɔgɔ.")
    val passwordMismatch = "❌ " + T("Les deux mots de passe sont différents.", "Gundo fila tɛ kelen ye.")
    val wrongPassword = "❌ " + T("Mot de passe incorrect.", "Gundo tɛ ɲuman.")
    Page(T("🔐 Espace développeur", "🔐 Dɛmɛbaga yɔrɔ"), onBack) {
        Box1(Color(0xFFFFF8E1)) {
            Text(
                if (hasPw) T("Entre ton mot de passe pour ouvrir l'espace développeur.", "I ka gundo da walasa ka da.")
                else T("Première ouverture : crée ton mot de passe (4 caractères minimum). Garde-le bien : il n'est pas récupérable (il est stocké de façon chiffrée sur ce téléphone).", "A fɔlɔ la : i ka gundo da (4 bɛɛ ka dɔgɔ). I k'a mara ɲuman."),
                fontSize = 15.sp
            )
        }
        OutlinedTextField(
            value = pw, onValueChange = { pw = it }, singleLine = true,
            label = { Text(T("Mot de passe", "Gundo")) },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
        )
        if (!hasPw) OutlinedTextField(
            value = pw2, onValueChange = { pw2 = it }, singleLine = true,
            label = { Text(T("Confirme le mot de passe", "Gundo sɛmɛntiya")) },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth().padding(top = 6.dp)
        )
        Button(
            onClick = {
                val now = System.currentTimeMillis()
                if (now < lockUntil) {
                    err = tooManyAttempts
                } else if (!hasPw) {
                    if (pw.length < 4) err = minimumPassword
                    else if (pw != pw2) err = passwordMismatch
                    else { st.setDevPassword(pw); onOk() }
                } else if (st.checkDevPassword(pw)) {
                    onOk()
                } else {
                    fails++
                    err = wrongPassword
                    if (fails >= 5) { lockUntil = now + 30000L; fails = 0 }
                    pw = ""
                }
            },
            modifier = Modifier.fillMaxWidth().padding(top = 10.dp)
        ) { Text(if (hasPw) T("Ouvrir", "Da") else T("Créer et ouvrir", "Da ani da")) }
        if (err.isNotEmpty()) Text(err, color = Red, modifier = Modifier.padding(top = 8.dp))
    }
}

@Composable
fun DevPanel(sp: Speaker, onBack: () -> Unit) {
    val ctx = LocalContext.current
    val st = LocalStore.current
    val scope = rememberCoroutineScope()
    val clipboard = LocalClipboardManager.current
    var msg by remember { mutableStateOf("") }
    var tick by remember { mutableStateOf(0) }
    var editing by remember { mutableStateOf<File?>(null) }
    var workDir by remember { mutableStateOf(st.workDir()) }
    var includeBackup by remember { mutableStateOf(false) }
    var hideB by remember { mutableStateOf(st.hideBuiltin()) }
    var repo by remember { mutableStateOf(st.updateRepo()) }
    var info by remember { mutableStateOf<Updater.Info?>(null) }
    var progress by remember { mutableStateOf(-1) }
    var busy by remember { mutableStateOf(false) }
    var oldPw by remember { mutableStateOf("") }
    var newPw by remember { mutableStateOf("") }
    val dir = File(ctx.filesDir, "packs").apply { mkdirs() }
    val files = remember(tick, Packs.version) { dir.listFiles()?.filter { it.extension == "json" }?.sortedBy { it.name } ?: emptyList() }

    val treeLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocumentTree()) { uri ->
        if (uri != null) {
            try {
                ctx.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION)
            } catch (e: Exception) { }
            st.setWorkDir(uri.toString())
            workDir = uri.toString()
        }
    }

    fun exportToFolder(): String {
        val u = workDir ?: return "❌ Choisis d'abord un dossier."
        return try {
            val root = DocumentFile.fromTreeUri(ctx, Uri.parse(u)) ?: return "❌ Dossier introuvable."
            val items = (dir.listFiles()?.filter { it.extension == "json" }?.map { it.name to it.readText() } ?: emptyList()) + listOf("sauvegarde.json" to st.exportAll())
            var n = 0
            for ((name, content) in items) {
                root.findFile(name)?.delete()
                val doc = root.createFile("application/json", name) ?: continue
                ctx.contentResolver.openOutputStream(doc.uri, "wt")?.use { it.write(content.toByteArray()) }
                n++
            }
            "✅ $n fichier(s) exporté(s) dans le dossier."
        } catch (e: Exception) {
            "❌ Échec de l'export."
        }
    }

    fun importFromFolder(): String {
        val u = workDir ?: return "❌ Choisis d'abord un dossier."
        return try {
            val root = DocumentFile.fromTreeUri(ctx, Uri.parse(u)) ?: return "❌ Dossier introuvable."
            var ok = 0
            var bad = 0
            for (f in root.listFiles()) {
                val name = f.name ?: continue
                if (!name.endsWith(".json")) continue
                val txt = ctx.contentResolver.openInputStream(f.uri)?.bufferedReader()?.use { it.readText() } ?: continue
                if (name == "sauvegarde.json") {
                    if (includeBackup) { if (st.importAll(txt)) ok++ else bad++ }
                } else {
                    if (Packs.install(ctx, st, txt).startsWith("✅")) ok++ else bad++
                }
            }
            Packs.load(ctx, st)
            "✅ $ok fichier(s) importé(s)" + (if (bad > 0) ", $bad invalide(s)." else ".")
        } catch (e: Exception) {
            "❌ Échec de l'import."
        }
    }

    fun openTermux() {
        val i = ctx.packageManager.getLaunchIntentForPackage("com.termux")
        if (i == null) {
            Toast.makeText(ctx, "Termux n'est pas installé.", Toast.LENGTH_LONG).show()
            return
        }
        clipboard.setText(AnnotatedString("termux-setup-storage; cd ~/storage/shared && ls"))
        ctx.startActivity(i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    }

    val ed = editing
    if (ed != null) {
        FileEditor(ed) { editing = null; tick++ }
    } else {
        Page(T("🛠 Espace développeur", "🛠 Dɛmɛbaga yɔrɔ"), onBack) {
            if (msg.isNotEmpty()) Box1(Color(0xFFE8F5E9)) { Text(msg) }

            Sec(T("📝 Fichiers de l'application (packs)", "📝 Application fichiew"))
            if (files.isEmpty()) Text(T("Aucun pack installé.", "Pack si tɛ yen."), color = SubText)
            files.forEach { f ->
                Box1 {
                    Text(f.name, fontWeight = FontWeight.Bold)
                    Text("${f.length() / 1024} Ko", color = SubText, fontSize = 12.sp)
                    Row {
                        TextButton(onClick = { editing = f }) { Text("✏️ " + T("Modifier", "Yɛlɛma")) }
                        TextButton(onClick = { openExternalEditor(ctx, f) }) { Text("📤 " + T("Ouvrir avec…", "Da ni…")) }
                        TextButton(onClick = { Packs.remove(ctx, st, f.nameWithoutExtension); tick++; msg = "🗑 " + f.name }) { Text("🗑") }
                    }
                }
            }
            val packsReloadedMessage = "🔄 " + T("Packs rechargés.", "Pack segira.")
            Row {
                OutlinedButton(onClick = {
                    val id = "mon-pack-" + System.currentTimeMillis()
                    val tpl = "{\n \"id\": \"" + id + "\",\n \"version\": 1,\n \"course\": \"en\",\n \"title\": \"Mon pack\",\n \"chapters\": [\n  {\n   \"emoji\": \"📘\",\n   \"title\": \"Mon chapitre\",\n   \"explFr\": \"Explication\",\n   \"words\": [ { \"en\": \"hello\", \"fr\": \"bonjour\" } ],\n   \"phrases\": [ { \"en\": \"Hello, how are you?\", \"fr\": \"Bonjour, comment vas-tu ?\" } ]\n  }\n ]\n}"
                    msg = Packs.install(ctx, st, tpl)
                    tick++
                }) { Text("➕ " + T("Nouveau pack (modèle)", "Pack kura")) }
                Spacer(Modifier.width(8.dp))
                OutlinedButton(onClick = { Packs.load(ctx, st); tick++; msg = packsReloadedMessage }) { Text("🔄 " + T("Recharger", "Segin")) }
            }

            Sec(T("📂 Dossier partagé (Termux et autres applications)", "📂 Dosiye (Termux ni tɔw)"))
            Box1 {
                Text(
                    T("Choisis un dossier du téléphone (ex. Documents/LanguesFacile). L'application y copie tous ses fichiers modifiables ; tu les modifies avec Termux ou n'importe quel éditeur, puis tu les réimportes.",
                        "Dosiye sugandi telefɔni kan. Application bɛ a ka fichiew bɛɛ ci yen ; i bɛ u yɛlɛma ni Termux ye, o kɔ i bɛ u segin."),
                    fontSize = 14.sp
                )
                val wname = workDir?.let { DocumentFile.fromTreeUri(ctx, Uri.parse(it))?.name }
                Text(if (wname != null) "📁 $wname" else T("Aucun dossier choisi.", "Dosiye ma sugandi."), color = SubText, modifier = Modifier.padding(top = 4.dp))
                Row(Modifier.padding(top = 6.dp)) {
                    OutlinedButton(onClick = { treeLauncher.launch(null) }) { Text("📁 " + T("Choisir", "Sugandi")) }
                    Spacer(Modifier.width(6.dp))
                    OutlinedButton(onClick = { msg = exportToFolder() }, enabled = workDir != null) { Text("⬆ " + T("Exporter", "Ci")) }
                    Spacer(Modifier.width(6.dp))
                    OutlinedButton(onClick = { msg = importFromFolder(); tick++ }, enabled = workDir != null) { Text("⬇ " + T("Importer", "Don")) }
                }
                Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically, modifier = Modifier.padding(top = 4.dp)) {
                    Switch(checked = includeBackup, onCheckedChange = { includeBackup = it })
                    Spacer(Modifier.width(8.dp))
                    Text(T("Importer aussi sauvegarde.json (progrès, réglages)", "sauvegarde.json fana don"), fontSize = 13.sp)
                }
                Button(onClick = { openTermux() }, modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) { Text("💻 " + T("Ouvrir Termux", "Termux da")) }
                Text(T("La commande pour aller dans le dossier est copiée : colle-la dans Termux. (Au premier usage, accepte l'accès au stockage.)", "Komandi bɛ kopi ye : a da Termux kɔnɔ."), color = SubText, fontSize = 12.sp, modifier = Modifier.padding(top = 4.dp))
            }

            Sec(T("🧩 Contenu intégré modifiable", "🧩 Chapitre dɔw yɛlɛma"))
            Box1 {
                Text(
                    T("Les chapitres fournis avec l'application sont dans son code. Exporte-les comme packs (un fichier par chapitre : contenu-en-01.json…), modifie-les, puis active « Utiliser mes copies » pour qu'ils remplacent les originaux.",
                        "Chapitre minnu bɛ application kɔnɔ, i bɛ u ci pack ye ka u yɛlɛma."),
                    fontSize = 14.sp
                )
                Button(
                    onClick = {
                        if (!busy) {
                            busy = true
                            msg = "⏳ …"
                            scope.launch(Dispatchers.IO) {
                                val n = Packs.exportBuiltin(ctx, st)
                                msg = "✅ $n chapitres exportés comme packs modifiables."
                                busy = false
                                tick++
                            }
                        }
                    },
                    enabled = !busy, modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                ) { Text("🧩 " + T("Exporter les chapitres intégrés", "Chapitre ci")) }
                Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically, modifier = Modifier.padding(top = 6.dp)) {
                    Switch(checked = hideB, onCheckedChange = { hideB = it; st.setHideBuiltin(it); Packs.hideBuiltin = it })
                    Spacer(Modifier.width(8.dp))
                    Text(T("Utiliser mes copies à la place des chapitres intégrés", "N ka kopiw baara"), fontSize = 14.sp)
                }
                Text(T("Attention : si tu changes cela, l'ordre des chapitres peut changer et tes étoiles du Parcours ne correspondront plus. Fais une sauvegarde avant.", "A yɛlɛma kɔfɛ chapitre ɲɔgɔn bɛ se ka yɛlɛma."), color = SubText, fontSize = 12.sp)
            }

            Sec(T("⬆️ Mise à niveau de l'application", "⬆️ Application kura"))
            Box1 {
                Text(
                    T("Après avoir modifié le code (par exemple dans Termux) et l'avoir envoyé sur GitHub, l'application est reconstruite toute seule. Ici, tu la télécharges et tu l'installes par-dessus l'ancienne, sans rien perdre.",
                        "Ni i ye code yɛlɛma ka a ci GitHub la, application bɛ dilan yɛrɛ ma. Yan i bɛ a jigin ka a sigi."),
                    fontSize = 14.sp
                )
                OutlinedTextField(
                    value = repo, onValueChange = { repo = it }, singleLine = true,
                    label = { Text(T("Dépôt GitHub (propriétaire/dépôt)", "GitHub (mɔgɔ/dépôt)")) },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                )
                Row(Modifier.padding(top = 6.dp)) {
                    Button(
                        onClick = {
                            st.setUpdateRepo(repo.trim())
                            if (!busy && repo.contains("/")) {
                                busy = true
                                msg = "⏳ …"
                                scope.launch(Dispatchers.IO) {
                                    val r = Updater.latest(repo)
                                    info = r
                                    msg = if (r == null) "❌ Impossible de lire la dernière version (vérifie le nom du dépôt, qu'il est public, et que la compilation GitHub est terminée)."
                                    else if (r.stamp > Updater.installedTime(ctx)) "🆕 Nouvelle version disponible : ${r.name}"
                                    else "✅ Tu as déjà la dernière version."
                                    busy = false
                                }
                            }
                        },
                        enabled = !busy && repo.contains("/")
                    ) { Text("🔎 " + T("Vérifier", "Lajɛ")) }
                    Spacer(Modifier.width(8.dp))
                    val i = info
                    if (i != null) Button(
                        onClick = {
                            if (!busy) {
                                busy = true
                                progress = 0
                                scope.launch(Dispatchers.IO) {
                                    val f = Updater.download(ctx, i.apkUrl) { p -> progress = p }
                                    withContext(Dispatchers.Main) {
                                        progress = -1
                                        busy = false
                                        if (f == null) msg = "❌ Téléchargement impossible."
                                        else {
                                            val m = Updater.install(ctx, f)
                                            msg = m ?: "📲 Installation lancée : confirme dans la fenêtre Android."
                                        }
                                    }
                                }
                            }
                        },
                        enabled = !busy
                    ) { Text("⬇ " + T("Installer", "Sigi")) }
                }
                if (progress >= 0) LinearProgressIndicator(progress = { progress / 100f }, modifier = Modifier.fillMaxWidth().padding(top = 8.dp))
            }

            Sec(T("🔑 Changer le mot de passe", "🔑 Gundo yɛlɛma"))
            Box1 {
                val passwordChangedMessage = "✅ " + T("Mot de passe changé.", "Gundo yɛlɛmana.")
                val passwordChangeError = "❌ " + T("Ancien mot de passe incorrect ou nouveau trop court.", "Gundo kɔrɔ tɛ ɲuman walima kura dɔgɔ.")
                OutlinedTextField(
                    value = oldPw, onValueChange = { oldPw = it }, singleLine = true, label = { Text(T("Ancien mot de passe", "Gundo kɔrɔ")) },
                    visualTransformation = PasswordVisualTransformation(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password), modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = newPw, onValueChange = { newPw = it }, singleLine = true, label = { Text(T("Nouveau mot de passe (4 min.)", "Gundo kura")) },
                    visualTransformation = PasswordVisualTransformation(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password), modifier = Modifier.fillMaxWidth().padding(top = 6.dp)
                )
                Button(
                    onClick = {
                        if (newPw.length >= 4 && st.checkDevPassword(oldPw)) {
                            st.setDevPassword(newPw)
                            oldPw = ""
                            newPw = ""
                            msg = passwordChangedMessage
                        } else {
                            msg = passwordChangeError
                        }
                    },
                    modifier = Modifier.padding(top = 8.dp)
                ) { Text(T("Changer", "Yɛlɛma")) }
            }
            Spacer(Modifier.height(20.dp))
        }
    }
}

// Ouvre un fichier du dossier privé de l'application dans une autre application (éditeur de texte…) avec droit d'écriture.
fun openExternalEditor(ctx: android.content.Context, f: File) {
    try {
        val uri = FileProvider.getUriForFile(ctx, ctx.packageName + ".files", f)
        val i = Intent(Intent.ACTION_EDIT).setDataAndType(uri, "text/plain")
            .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION)
        i.clipData = ClipData.newRawUri("pack", uri)
        ctx.startActivity(Intent.createChooser(i, "Modifier avec…").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    } catch (e: Exception) {
        Toast.makeText(ctx, "Aucune application disponible pour ouvrir ce fichier.", Toast.LENGTH_LONG).show()
    }
}

@Composable
fun FileEditor(f: File, onClose: () -> Unit) {
    val ctx = LocalContext.current
    val st = LocalStore.current
    val big = f.length() > 200_000
    var text by remember(f) { mutableStateOf(if (big) "" else f.readText()) }
    var msg by remember { mutableStateOf("") }
    val invalidPackMessage = "❌ " + T("JSON invalide ou format de pack incorrect (id, course « en » ou « fr », chapters ou books).", "JSON tɛ ɲuman.")
    Page("📝 " + f.name, onClose) {
        if (big) {
            Text(T("Fichier trop gros pour l'éditeur intégré (${f.length() / 1024} Ko). Utilise « Ouvrir avec… » ou Termux.", "Fichier bon kosɛbɛ. Termux baara."), color = SubText)
            Button(onClick = { openExternalEditor(ctx, f) }, modifier = Modifier.padding(top = 8.dp)) { Text("📤 " + T("Ouvrir avec…", "Da ni…")) }
        } else {
            OutlinedTextField(
                value = text, onValueChange = { text = it },
                textStyle = TextStyle(fontFamily = FontFamily.Monospace, fontSize = 12.sp),
                modifier = Modifier.fillMaxWidth().heightIn(min = 340.dp)
            )
            Row(Modifier.padding(top = 8.dp)) {
                Button(onClick = {
                    val p = Packs.parse(text)
                    if (p == null) {
                        msg = invalidPackMessage
                    } else {
                        val oldId = f.nameWithoutExtension
                        msg = Packs.install(ctx, st, text)
                        if (p.id != oldId) Packs.remove(ctx, st, oldId)
                    }
                }) { Text("💾 " + T("Enregistrer", "Mara")) }
                Spacer(Modifier.width(8.dp))
                OutlinedButton(onClick = { openExternalEditor(ctx, f) }) { Text("📤") }
            }
        }
        if (msg.isNotEmpty()) Box1(Color(0xFFFFF8E1)) { Text(msg) }
        Spacer(Modifier.height(20.dp))
    }
}

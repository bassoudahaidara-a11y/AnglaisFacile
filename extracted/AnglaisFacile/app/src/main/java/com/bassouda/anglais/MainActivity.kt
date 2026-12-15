package com.bassouda.anglais

import android.app.Activity
import android.content.Context
import android.os.Bundle
import android.media.AudioAttributes
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withTimeoutOrNull
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.concurrent.ConcurrentHashMap
import java.util.Date
import java.util.Locale

data class VoiceInfo(val name: String, val label: String, val quality: Int, val network: Boolean)

// Voix d'Android : choix du moteur (Google de préférence), voix, accent, lecture fluide et texte nettoyé
class Speaker(ctx: Context, enginePref: String? = null) {
    private val app = ctx.applicationContext
    private val google = "com.google.android.tts"
    private var ready = false
    private var tts: TextToSpeech? = null
    var userRate = 0.75f
    var voiceEn: String? = null
    var voiceFr: String? = null
    var accent: String = "US"
    var preferOnline = false
    var pauseMs = 500
    var activeEngine: String = ""
    private var engineChoice: String? = enginePref
    private var autoTried = false
    private var fallbackDone = false
    private val waiters = ConcurrentHashMap<String, CompletableDeferred<Unit>>()
    private val voiceCache = HashMap<String, Voice?>()
    @Volatile private var rangeCb: ((Int, Int) -> Unit)? = null
    @Volatile private var startCb: ((String) -> Unit)? = null
    private var counter = 0

    init { createTts(engineChoice) }

    private fun createTts(pkg: String?) {
        ready = false
        val old = tts
        tts = null
        try { old?.stop(); old?.shutdown() } catch (e: Exception) { }
        voiceCache.clear()
        val listener = TextToSpeech.OnInitListener { status ->
            if (status == TextToSpeech.SUCCESS) {
                onReady(pkg)
            } else if (pkg != null && !fallbackDone) {
                fallbackDone = true
                engineChoice = null
                autoTried = true
                createTts(null)
            }
        }
        tts = if (pkg == null) TextToSpeech(app, listener) else TextToSpeech(app, listener, pkg)
    }

    private fun onReady(pkg: String?) {
        val t = tts ?: return
        if (engineChoice == null && pkg == null && !autoTried) {
            autoTried = true
            val hasGoogle = try { t.engines.any { it.name == google } } catch (e: Exception) { false }
            val def = try { t.defaultEngine } catch (e: Exception) { null }
            if (hasGoogle && def != google) {
                createTts(google)
                return
            }
        }
        activeEngine = pkg ?: (try { t.defaultEngine } catch (e: Exception) { null }) ?: ""
        try {
            t.setAudioAttributes(AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_MEDIA).setContentType(AudioAttributes.CONTENT_TYPE_SPEECH).build())
        } catch (e: Exception) { }
        t.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) { if (utteranceId != null) startCb?.invoke(utteranceId) }
            override fun onDone(utteranceId: String?) { finish(utteranceId) }
            override fun onError(utteranceId: String?) { finish(utteranceId) }
            override fun onError(utteranceId: String?, errorCode: Int) { finish(utteranceId) }
            override fun onStop(utteranceId: String?, interrupted: Boolean) { finish(utteranceId) }
            override fun onRangeStart(utteranceId: String?, start: Int, end: Int, frame: Int) { rangeCb?.invoke(start, end) }
        })
        ready = true
    }

    private fun finish(id: String?) {
        if (id != null) waiters.remove(id)?.complete(Unit)
    }

    fun engines(): List<Pair<String, String>> =
        try { tts?.engines?.map { it.name to it.label } ?: emptyList() } catch (e: Exception) { emptyList() }

    fun setEngine(pkg: String?) {
        engineChoice = pkg
        autoTried = pkg != null
        fallbackDone = false
        createTts(pkg)
    }

    fun resetVoiceCache() { voiceCache.clear() }

    fun setVoiceName(course: String, name: String?) {
        if (course == "fr") voiceFr = name else voiceEn = name
        voiceCache.clear()
    }

    private fun localeFor(course: String): Locale =
        if (course == "fr") Locale.FRANCE
        else when (accent) {
            "UK" -> Locale.UK
            "AU" -> Locale("en", "AU")
            "IN" -> Locale("en", "IN")
            else -> Locale.US
        }

    private fun installedVoices(lang: String): List<Voice> {
        val t = tts ?: return emptyList()
        val all = try { t.voices?.toList() ?: emptyList() } catch (e: Exception) { emptyList() }
        return all.filter { it.locale.language == lang && !it.features.contains(TextToSpeech.Engine.KEY_FEATURE_NOT_INSTALLED) }
    }

    // Meilleure voix : celle choisie, sinon la plus qualitative pour l'accent choisi (hors ligne de préférence)
    private fun pickVoice(course: String): Voice? {
        val chosen = if (course == "fr") voiceFr else voiceEn
        val key = "$course|$accent|$chosen|$preferOnline"
        if (voiceCache.containsKey(key)) return voiceCache[key]
        val ok = installedVoices(if (course == "fr") "fr" else "en")
        var v: Voice? = null
        if (chosen != null) v = ok.firstOrNull { it.name == chosen }
        if (v == null) {
            val country = if (course == "fr") "FR" else accent
            val exact = ok.filter { it.locale.country == country }
            val pool = if (exact.isNotEmpty()) exact else ok
            v = if (preferOnline) pool.maxByOrNull { it.quality }
            else pool.filter { !it.isNetworkConnectionRequired }.maxByOrNull { it.quality } ?: pool.maxByOrNull { it.quality }
        }
        voiceCache[key] = v
        return v
    }

    // Voix différentes pour les deux personnages (une voix de femme, une voix d'homme) : plus naturel qu'un changement de hauteur
    private fun roleVoice(course: String, role: Int): Voice? {
        val key = "role$role|$course|$accent"
        if (voiceCache.containsKey(key)) return voiceCache[key]
        val lang = if (course == "fr") "fr" else "en"
        val country = if (course == "fr") "FR" else accent
        val all = installedVoices(lang)
        val same = all.filter { it.locale.country == country }.ifEmpty { all }
        val offline = same.filter { !it.isNetworkConnectionRequired }.ifEmpty { same }
        val sorted = offline.sortedByDescending { it.quality }
        val fem = sorted.firstOrNull { it.name.contains("female", true) }
        val mal = sorted.firstOrNull { it.name.contains("male", true) && !it.name.contains("female", true) }
        val v = if (role == 0) fem ?: sorted.firstOrNull() else mal ?: sorted.getOrNull(1)
        voiceCache[key] = v
        return v
    }

    fun voicesFor(course: String): List<VoiceInfo> {
        return installedVoices(if (course == "fr") "fr" else "en")
            .sortedWith(compareByDescending<Voice> { it.quality }.thenBy { it.name })
            .map { v ->
                val star = when {
                    v.quality >= Voice.QUALITY_VERY_HIGH -> "★★★"
                    v.quality >= Voice.QUALITY_HIGH -> "★★"
                    else -> "★"
                }
                val extra = v.name.substringAfter('#', "").substringBefore('-')
                val country = v.locale.displayCountry.ifBlank { v.locale.country }
                VoiceInfo(v.name, "$country · $star" + (if (extra.isNotBlank()) " · $extra" else "") + (if (v.isNetworkConnectionRequired) " · internet" else ""), v.quality, v.isNetworkConnectionRequired)
            }
    }

    fun diagnostic(course: String): String {
        val v = pickVoice(course)
        val lang = if (course == "fr") "Français" else "English"
        return "$lang · moteur : ${if (activeEngine.isBlank()) "?" else activeEngine}\n" +
            "voix : ${v?.name ?: "(voix par défaut)"} · qualité : ${v?.quality ?: 0}/500 · " +
            (if (v?.isNetworkConnectionRequired == true) "en ligne" else "hors ligne")
    }

    // ---- nettoyage du texte avant lecture (évite les voix qui bafouillent sur les symboles)
    fun prepare(text: String, course: String): String {
        var s = text.replace('’', '\'').replace('‘', '\'')
        s = s.replace(Regex("[\\p{So}\\p{Cs}\\u200d\\uFE0F]"), " ")
        s = s.replace("→", ", ").replace("–", ", ").replace("—", ", ").replace(" / ", ", ").replace("·", ", ")
        s = s.replace("«", "").replace("»", "").replace("“", "").replace("”", "").replace("\"", "")
        s = s.replace("…", "...")
        if (course == "fr") {
            s = s.replace("&", " et ").replace("%", " pour cent")
            s = s.replace(Regex("""(\d)\s?h\s?(\d{2})"""), "$1 heures $2").replace(Regex("""(\d)\s?h\b"""), "$1 heures")
            s = s.replace(Regex("""\bM\.\s"""), "Monsieur ").replace(Regex("""\bMme\b\.?"""), "Madame").replace(Regex("""\bDr\b\.?"""), "docteur")
            s = s.replace(Regex("""\betc\."""), "et cetera").replace("n°", "numéro ")
            s = s.replace("Wi-Fi", "ouifi").replace("SMS", "S M S").replace("e-mail", "imèl").replace("smartphone", "smartfone").replace("WhatsApp", "ouatsapp")
        } else {
            s = s.replace("&", " and ").replace("%", " percent")
            s = s.replace(Regex("""\bMr\.?\s"""), "Mister ").replace(Regex("""\bMrs\.?\s"""), "Missus ").replace(Regex("""\bDr\.?\s"""), "Doctor ")
            s = s.replace(Regex("""\be\.g\."""), "for example").replace(Regex("""\betc\."""), "et cetera")
            s = s.replace("Wi-Fi", "why fy").replace("SMS", "S M S").replace(Regex("""\bCV\b"""), "C V").replace("WhatsApp", "whats app")
        }
        s = s.replace(Regex("\\s+"), " ").trim()
        return if (s.isEmpty()) text else s
    }

    // Numéro du mot de l'original correspondant à la position lue dans le texte nettoyé
    fun wordIndex(orig: String, course: String, pos: Int): Int {
        val prep = prepare(orig, course)
        val pi = tokenIndex(prep, pos)
        val on = orig.trim().split(Regex("\\s+")).size
        val pn = prep.trim().split(Regex("\\s+")).size
        if (pn == on) return pi
        return (pi * on / maxOf(pn, 1)).coerceIn(0, maxOf(on - 1, 0))
    }

    private fun configure(course: String, pitch: Float, rate: Float, role: Int): Boolean {
        val t = tts ?: return false
        if (!ready) return false
        val loc = localeFor(course)
        var r = t.setLanguage(loc)
        if (r == TextToSpeech.LANG_MISSING_DATA || r == TextToSpeech.LANG_NOT_SUPPORTED) r = t.setLanguage(Locale(loc.language))
        if (r == TextToSpeech.LANG_MISSING_DATA || r == TextToSpeech.LANG_NOT_SUPPORTED) {
            Toast.makeText(app, if (course == "fr") "Installe la voix française (Réglages > Voix)" else "Install the English voice (Settings > Voices)", Toast.LENGTH_LONG).show()
            return false
        }
        var p = pitch
        var voice = pickVoice(course)
        if (role >= 0) {
            val a = roleVoice(course, role)
            val b = roleVoice(course, 1 - role)
            if (a != null && b != null && a.name != b.name) voice = a
            else p = if (role == 0) 1.1f else 0.9f
        }
        voice?.let { try { t.setVoice(it) } catch (e: Exception) { } }
        t.setPitch(p)
        t.setSpeechRate((rate * userRate).coerceIn(0.45f, 1.6f))
        return true
    }

    private fun start(text: String, course: String, pitch: Float, rate: Float, id: String, role: Int, onRange: ((Int, Int) -> Unit)?): Boolean {
        val t = tts ?: return false
        if (!configure(course, pitch, rate, role)) return false
        rangeCb = onRange
        return t.speak(prepare(text, course), TextToSpeech.QUEUE_FLUSH, null, id) == TextToSpeech.SUCCESS
    }

    // Dit le texte sans attendre
    fun say(text: String, course: String, pitch: Float = 1f, rate: Float = 0.85f, role: Int = -1, onRange: ((Int, Int) -> Unit)? = null) {
        start(text, course, pitch, rate, "u", role, onRange)
    }

    // Dit le texte ET attend la fin avant de continuer (évite de couper les phrases)
    suspend fun sayAwait(text: String, course: String, pitch: Float = 1f, rate: Float = 0.85f, role: Int = -1, onRange: ((Int, Int) -> Unit)? = null) {
        val id = "w" + (counter++)
        val d = CompletableDeferred<Unit>()
        waiters[id] = d
        try {
            if (!start(text, course, pitch, rate, id, role, onRange)) {
                delay(400)
                return
            }
            withTimeoutOrNull(maxOf(6000L, text.length * 500L)) { d.await() }
        } finally {
            waiters.remove(id)
        }
    }

    // Lecture continue de plusieurs phrases, sans coupure, avec une petite pause entre elles
    suspend fun readAll(
        sentences: List<String>, course: String, rate: Float, pause: Int,
        onSentence: (Int) -> Unit, onWord: ((Int, Int) -> Unit)? = null
    ) {
        val t = tts ?: return
        if (sentences.isEmpty() || !configure(course, 1f, rate, -1)) return
        val uid = "r" + (counter++)
        val last = sentences.size - 1
        val d = CompletableDeferred<Unit>()
        val lastId = uid + "_" + last
        var cur = 0
        startCb = { id ->
            if (id.startsWith(uid + "_")) {
                val k = id.substringAfter(uid + "_").toIntOrNull()
                if (k != null) { cur = k; onSentence(k) }
            }
        }
        rangeCb = if (onWord != null) { s0, _ -> onWord(cur, s0) } else null
        waiters[lastId] = d
        try {
            sentences.forEachIndexed { k, snt ->
                t.speak(prepare(snt, course), if (k == 0) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD, null, uid + "_" + k)
                if (k < last && pause > 0) t.playSilentUtterance(pause.toLong(), TextToSpeech.QUEUE_ADD, uid + "_p" + k)
            }
            withTimeoutOrNull(sentences.size * 25000L) { d.await() }
        } finally {
            startCb = null
            waiters.remove(lastId)
        }
    }

    // Lit mot par mot (pour s'entraîner), en appelant onWord(index) pour surligner le mot
    suspend fun wordByWord(text: String, course: String, rate: Float = 0.6f, onWord: (Int) -> Unit) {
        val words = text.trim().split(Regex("\\s+")).filter { it.isNotBlank() }
        try {
            for ((i, w) in words.withIndex()) {
                onWord(i)
                sayAwait(w.trim(',', '.', '!', '?', ';', ':', '"', '«', '»'), course, 1f, rate)
                delay(250)
            }
        } finally {
            onWord(-1)
        }
    }

    // Épelle lettre par lettre
    suspend fun spell(word: String, course: String, onLetter: (Int) -> Unit) {
        val letters = word.filter { it.isLetter() }.uppercase()
        try {
            for ((i, ch) in letters.withIndex()) {
                onLetter(i)
                sayAwait(ch.toString(), course, 1f, 0.6f)
                delay(150)
            }
        } finally {
            onLetter(-1)
        }
    }

    fun stop() { tts?.stop() }

    fun shutdown() {
        try { tts?.stop(); tts?.shutdown() } catch (e: Exception) { }
    }
}

// Numéro du mot (séparé par des espaces) qui contient le caractère n° pos
fun tokenIndex(text: String, pos: Int): Int {
    var idx = -1
    var inWord = false
    val last = minOf(pos, text.length - 1)
    for (i in 0..last) {
        if (text[i].isWhitespace()) inWord = false
        else if (!inWord) { inWord = true; idx++ }
    }
    return idx
}

class MainActivity : ComponentActivity() {
    private var speaker: Speaker? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = 0xFF1B7F3B.toInt()
        window.navigationBarColor = 0xFFFFFBF0.toInt()
        val store = Store(this)
        val sp = Speaker(this, store.ttsEngine())
        speaker = sp
        Packs.load(this, store)
        sp.userRate = store.rate()
        sp.voiceEn = store.voice("en")
        sp.voiceFr = store.voice("fr")
        sp.accent = store.accent()
        sp.preferOnline = store.preferOnline()
        Packs.hideBuiltin = store.hideBuiltin()
        sp.pauseMs = store.pauseMs()
        setContent { App(sp, store) }
    }

    override fun onDestroy() {
        speaker?.shutdown()
        super.onDestroy()
    }
}

@Composable
fun App(sp: Speaker, store: Store) {
    val context = LocalContext.current
    val streak = remember { store.touchToday() }
    var lang by rememberSaveable { mutableStateOf(store.lang()) }
    var course by rememberSaveable { mutableStateOf("en") }
    var chap by rememberSaveable { mutableStateOf(0) }
    var playId by rememberSaveable { mutableStateOf("") }
    var textScale by rememberSaveable { mutableStateOf(store.textScale()) }
    var theme by rememberSaveable { mutableStateOf(store.theme()) }
    var readIdx by rememberSaveable { mutableStateOf(0) }
    var bookIdx by rememberSaveable { mutableStateOf(0) }
    val dark = when (theme) { 1 -> false; 2 -> true; else -> isSystemInDarkTheme() }
    SideEffect { (context as? Activity)?.window?.navigationBarColor = if (dark) 0xFF121212.toInt() else 0xFFFFFBF0.toInt() }
    val stack = remember { mutableStateListOf("home") }

    // Mises à jour automatiques des packs (si un lien est enregistré)
    LaunchedEffect(Unit) {
        if (store.autoUpdate() && store.updateUrl().isNotBlank()) {
            withContext(Dispatchers.IO) {
                Packs.checkUpdates(context, store, store.updateUrl())
                store.setLastCheck(SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.FRANCE).format(Date()))
            }
        }
    }

    val go: (String) -> Unit = { stack.add(it) }
    val back: () -> Unit = {
        if (stack.size > 1) {
            sp.stop()
            stack.removeAt(stack.lastIndex)
        }
    }
    BackHandler(enabled = stack.size > 1) { back() }

    val dens = LocalDensity.current
    CompositionLocalProvider(
        LocalLang provides lang, LocalCourse provides course, LocalStore provides store, LocalDark provides dark,
        LocalDensity provides Density(dens.density, textScale)
    ) {
        val scheme = if (dark) darkColorScheme(primary = Green, onPrimary = Color.White, secondary = Gold, tertiary = Red, background = Color(0xFF121212), surface = Color(0xFF121212), onBackground = Color(0xFFEDEDED), onSurface = Color(0xFFEDEDED), onSurfaceVariant = Color(0xFFBDBDBD))
        else lightColorScheme(primary = Green, secondary = Gold, tertiary = Red, background = Cream, surface = Cream)
        MaterialTheme(colorScheme = scheme) {
            Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                val chaps = chapsOf(course)
                val ci = chap.coerceIn(0, maxOf(chaps.size - 1, 0))
                val prev = stack.getOrNull(stack.size - 2)
                AnimatedContent(
                    targetState = stack.last(),
                    transitionSpec = { (fadeIn(tween(220)) + slideInHorizontally(tween(220)) { it / 14 }) togetherWith fadeOut(tween(120)) },
                    label = "route"
                ) { route ->
                when (route) {
                    "home" -> Home(sp, lang, { lang = it; store.setLang(it) }, streak, go) { course = it; chap = 0; go("menu") }
                    "menu" -> Menu(back, go) { i -> chap = i; go("lesson") }
                    "chapters" -> Picker(T("📚 Chapitres", "📚 Chapitre"), back, { go("packs") }) { chap = it; go("lesson") }
                    "lesson" -> Lesson(chaps[ci], ci, sp, back, go)
                    "pickVocal" -> Picker(T("🎤 Choisis un dialogue", "🎤 Dialogue sugandi"), back) { chap = it; go("vocal") }
                    "vocal" -> VocalScreen(sp, ci, back)
                    "pickAnim" -> Picker(T("🎬 Choisis une scène", "🎬 Scène sugandi"), back) { chap = it; go("anim") }
                    "anim" -> AnimScreen(sp, ci, back, go)
                    "quiz" -> QuizScreen(sp, if (prev == "lesson") ci else -1, back)
                    "exam" -> QuizScreen(sp, -1, back, 20)
                    "write" -> WriteScreen(sp, if (prev == "lesson") ci else -1, back)
                    "conj" -> ConjScreen(sp, back)
                    "games" -> GamesScreen(sp, back)
                    "flashAll" -> FlashScreen(sp, -1, back)
                    "flashChap" -> FlashScreen(sp, ci, back)
                    "videosAll" -> VideosScreen(-1, back) { playId = it; go("player") }
                    "videosChap" -> VideosScreen(ci, back) { playId = it; go("player") }
                    "player" -> PlayerScreen(playId, back)
                    "settings" -> SettingsScreen(sp, lang, { lang = it; store.setLang(it) }, textScale, { textScale = it; store.setTextScale(it) }, theme, { theme = it; store.setTheme(it) }, { go("dev") }, back)
                    "packs" -> PacksScreen(back)
                    "search" -> SearchScreen(sp, back) { i ->
                        if (stack.getOrNull(1) != null) { chap = i; go("lesson") }
                    }
                    "stats" -> StatsScreen(back)
                    "notebook" -> NotebookScreen(sp, back, go)
                    "review" -> ReviewScreen(sp, back)
                    "dev" -> DevScreen(sp, back)
                    "path" -> PathScreen(sp, back, { i -> chap = i; go("practice") }, go)
                    "placement" -> PlacementScreen(sp, back)
                    "practiceMistakes" -> PracticeScreen(sp, -3, back)
                    "practice" -> PracticeScreen(sp, ci, back)
                    "pickSpeak" -> Picker(T("🗣️ Choisis un chapitre", "🗣️ Chapitre sugandi"), back) { chap = it; go("speak") }
                    "speak" -> SpeakScreen(sp, ci, back)
                    "flashStar" -> FlashScreen(sp, -2, back)
                    "library" -> LibraryScreen(back, go) { i -> bookIdx = i; go("book") }
                    "book" -> BookScreen(bookIdx, back) { i -> readIdx = i; go("reading") }
                    "reading" -> ReadingScreen(sp, bookIdx, readIdx, back)
                }
                }
            }
        }
    }
}

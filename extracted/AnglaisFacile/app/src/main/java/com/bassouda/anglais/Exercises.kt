package com.bassouda.anglais

// Exercices courts « façon jeu » générés automatiquement à partir des mots, phrases et quiz d'un chapitre.
enum class ExKind { MEANING, WORD, LISTEN_CHOOSE, LISTEN_TYPE, BUILD, LISTEN_BUILD, MATCH, QUIZ, SPEAK }

data class Exercise(
    val kind: ExKind,
    val prompt: String,
    val main: String = "",
    val speak: String? = null,
    val options: List<String> = emptyList(),
    val answerIndex: Int = 0,
    val answerText: String = "",
    val tokens: List<String> = emptyList(),
    val pairs: List<Pair<String, String>> = emptyList(),
    val explain: String = "",
    val word: String = ""
)

fun meaningOf(w: Word, bm: Boolean): String = if (bm && w.bm.isNotBlank()) w.bm else w.fr

fun levenshtein(a: String, b: String): Int {
    val dp = IntArray(b.length + 1) { it }
    for (i in 1..a.length) {
        var prev = dp[0]
        dp[0] = i
        for (j in 1..b.length) {
            val tmp = dp[j]
            dp[j] = minOf(dp[j] + 1, dp[j - 1] + 1, prev + (if (a[i - 1] == b[j - 1]) 0 else 1))
            prev = tmp
        }
    }
    return dp[b.length]
}

// Réponse « presque juste » acceptée : majuscules, ponctuation, accents et une petite faute de frappe sont tolérés.
fun sameAnswer(course: String, a: String, b: String): Boolean {
    val x = if (course == "en") Tools.expandEn(a) else Tools.norm(a, false)
    val y = if (course == "en") Tools.expandEn(b) else Tools.norm(b, false)
    if (x == y) return true
    return y.length >= 7 && levenshtein(x, y) <= 1
}

fun buildLesson(course: String, chapter: Chapter, allWords: List<Word>, bm: Boolean): List<Exercise> {
    fun t(fr: String, b: String) = if (bm) b else fr
    val words = chapter.words.filter { it.en.isNotBlank() && meaningOf(it, bm).isNotBlank() && it.en.length <= 40 }.distinctBy { it.en }.shuffled()
    val phrases = chapter.phrases.filter { it.en.trim().split(" ").size in 2..12 }.distinctBy { it.en }.shuffled()
    val pool = (chapter.words + allWords).filter { meaningOf(it, bm).isNotBlank() }.distinctBy { meaningOf(it, bm) }
    val poolEn = (chapter.words + allWords).map { it.en }.distinct()
    val out = mutableListOf<Exercise>()

    fun meaningOptions(w: Word): Pair<List<String>, Int> {
        val correct = meaningOf(w, bm)
        val others = pool.map { meaningOf(it, bm) }.filter { it != correct }.shuffled().take(3)
        val opts = (others + correct).shuffled()
        return opts to opts.indexOf(correct)
    }
    fun wordOptions(w: Word): Pair<List<String>, Int> {
        val others = poolEn.filter { it != w.en }.shuffled().take(3)
        val opts = (others + w.en).shuffled()
        return opts to opts.indexOf(w.en)
    }
    fun meaning(w: Word) {
        val (o, a) = meaningOptions(w)
        out.add(Exercise(ExKind.MEANING, t("Que veut dire ce mot ?", "Nin kuma kɔrɔ ye mun ye ?"), w.en, w.en, o, a, word = w.en))
    }
    fun listenChoose(w: Word) {
        val (o, a) = wordOptions(w)
        out.add(Exercise(ExKind.LISTEN_CHOOSE, t("Écoute et choisis le mot", "Lamɛn ka kuma sugandi"), "", w.en, o, a, word = w.en))
    }
    fun wordFromMeaning(w: Word) {
        val (o, a) = wordOptions(w)
        out.add(Exercise(ExKind.WORD, t("Comment dit-on… ?", "A fɔ cogo di… ?"), meaningOf(w, bm), w.en, o, a, word = w.en))
    }

    val picks = words.take(6)
    picks.getOrNull(0)?.let { meaning(it) }
    picks.getOrNull(1)?.let { listenChoose(it) }
    picks.getOrNull(2)?.let { wordFromMeaning(it) }
    if (words.size >= 4) {
        out.add(Exercise(ExKind.MATCH, t("Associe les paires", "Ɲɔgɔn sugandi"), pairs = words.take(5).map { it.en to meaningOf(it, bm) }))
    }
    picks.getOrNull(3)?.let { meaning(it) }
    picks.getOrNull(4)?.let { listenChoose(it) }
    picks.getOrNull(5)?.let { wordFromMeaning(it) }

    phrases.take(2).forEachIndexed { i, p ->
        val toks = p.en.trim().split(Regex("\\s+"))
        val extra = phrases.filter { it.en != p.en }.flatMap { it.en.trim().split(Regex("\\s+")) }.filter { it !in toks }.distinct().shuffled().take(2)
        val bank = (toks + extra).shuffled()
        if (course == "en" && p.fr.isNotBlank() && i == 0) {
            out.add(Exercise(ExKind.BUILD, t("Traduis cette phrase en anglais", "Nin kuma tafa angilɛkan na"), p.fr, p.en, tokens = bank, answerText = p.en))
        } else {
            out.add(Exercise(ExKind.LISTEN_BUILD, t("Écoute et reconstitue la phrase", "Lamɛn ka kuma da ɲɔgɔn na"), "", p.en, tokens = bank, answerText = p.en))
        }
    }
    phrases.getOrNull(2)?.let { p ->
        out.add(Exercise(ExKind.LISTEN_TYPE, t("Écoute et écris ce que tu entends", "Lamɛn ka sɛbɛn"), "", p.en, answerText = p.en))
    }
    phrases.firstOrNull { it.en.trim().split(" ").size in 3..10 }?.let { p ->
        out.add(Exercise(ExKind.SPEAK, t("Dis cette phrase à voix haute", "Nin kuma fɔ kan jan na"), p.en, p.en, answerText = p.en))
    }
    chapter.quiz.shuffled().take(2).forEach { qz ->
        out.add(Exercise(ExKind.QUIZ, t("Choisis la bonne réponse", "Jaabi ɲuman sugandi"), qz.q, null, qz.opts, qz.ans, explain = qz.why))
    }
    return out
}

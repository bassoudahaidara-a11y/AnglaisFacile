package com.bassouda.anglais

import java.text.Normalizer

// ------------------------------------------------------------------
// Outils généraux : normalisation de texte et comparaison de prononciation
// ------------------------------------------------------------------
object Tools {
    fun norm(s: String, keepAccents: Boolean): String {
        var x = s.lowercase().replace("’", "'")
        if (!keepAccents) x = Normalizer.normalize(x, Normalizer.Form.NFD).replace(Regex("\\p{M}"), "")
        return x.replace(Regex("[^\\p{L}0-9' ]"), " ").replace(Regex("\\s+"), " ").trim()
    }

    private val contractions = listOf(
        "i'm" to "i am", "you're" to "you are", "he's" to "he is", "she's" to "she is", "it's" to "it is",
        "we're" to "we are", "they're" to "they are", "don't" to "do not", "doesn't" to "does not",
        "didn't" to "did not", "isn't" to "is not", "aren't" to "are not", "can't" to "can not",
        "won't" to "will not", "i've" to "i have", "that's" to "that is", "let's" to "let us"
    )

    fun expandEn(s: String): String {
        var x = norm(s, true)
        for ((a, b) in contractions) x = x.replace(a, b)
        return x
    }

    // Retourne (pourcentage de mots justes, mots manquants)
    fun similarity(heard: String, target: String): Pair<Int, List<String>> {
        val tw = norm(target, false).split(" ").filter { it.isNotEmpty() }
        val hw = norm(heard, false).split(" ").filter { it.isNotEmpty() }.toMutableList()
        if (tw.isEmpty()) return 0 to emptyList()
        val missing = mutableListOf<String>()
        var ok = 0
        for (w in tw) {
            if (hw.remove(w)) ok++ else missing.add(w)
        }
        return (ok * 100 / tw.size) to missing
    }
}

// ------------------------------------------------------------------
// Correcteur par règles (hors ligne, gratuit)
// ------------------------------------------------------------------
class Rule(val re: Regex, val msg: String, val noteOnly: Boolean = false, val fn: (MatchResult) -> String)

private fun r(p: String, msg: String, rep: String) =
    Rule(Regex(p), msg) { m ->
        var s = rep
        for (i in 1 until m.groupValues.size) s = s.replace("\$" + i, m.groupValues[i])
        s
    }

object Corrector {
    data class Result(val fixed: String, val notes: List<String>)

    private val regVerbsEn = setOf(
        "work", "play", "walk", "cook", "watch", "help", "visit", "clean", "listen", "talk",
        "want", "need", "like", "live", "call", "start", "open", "ask", "learn", "stay"
    )
    private const val enVerbs = "work|like|play|live|want|need|eat|speak|read|write|walk|run|sell|buy|know|love|help|cook|drink|come|make|take|see|get|sleep"
    private val spell = mapOf(
        "frend" to "friend", "freind" to "friend", "becouse" to "because", "becuase" to "because",
        "wich" to "which", "tomorow" to "tomorrow", "tommorow" to "tomorrow", "beautifull" to "beautiful",
        "wensday" to "Wednesday", "diffrent" to "different", "intresting" to "interesting",
        "excelent" to "excellent", "writting" to "writing", "comming" to "coming",
        "definately" to "definitely", "recieve" to "receive", "thier" to "their"
    )

    val EN: List<Rule> = listOf(
        r("\\bi\\b", "« I » (je) s'écrit toujours avec une majuscule.", "I"),
        r("\\bI (is|are)\\b", "Avec « I » on dit « I am ».", "I am"),
        r("\\b(you|we|they|You|We|They) (is|am)\\b", "Avec you / we / they on dit « are ».", "\$1 are"),
        r("\\b(he|she|it|He|She|It) (are|am)\\b", "Avec he / she / it on dit « is ».", "\$1 is"),
        r("\\b(he|she|it|He|She|It) have\\b", "He / she / it → « has » (pas have).", "\$1 has"),
        r("\\b(he|she|it|He|She|It) (go|do|watch|teach|wash|fix|miss|finish)\\b", "He / she / it : on ajoute -es (goes, does, watches).", "\$1 \$2es"),
        r("\\b(he|she|it|He|She|It) study\\b", "study → studies (consonne + y → ies).", "\$1 studies"),
        r("\\b(he|she|it|He|She|It) ($enVerbs)\\b", "Présent simple : he / she / it + verbe + S (he works).", "\$1 \$2s"),
        r("\\b(he|she|it|He|She|It) don't\\b", "He / she / it → doesn't (pas don't).", "\$1 doesn't"),
        r("\\bDo (he|she|it)\\b", "Question avec he / she / it : « Does ».", "Does \$1"),
        r("\\bdo (he|she|it)\\b", "Question avec he / she / it : « does ».", "does \$1"),
        r("\\b(Does|does|doesn't) (he|she|it) ($enVerbs)s\\b", "Après does / doesn't : le verbe reste simple, sans S.", "\$1 \$2 \$3"),
        Rule(Regex("\\b((?i:did|didn't)) (\\w+?)ed\\b"), "Après did / didn't : le verbe reste à la forme de base (did work, pas did worked).") { m ->
            var v = m.groupValues[2]
            if (v.endsWith("i")) v = v.dropLast(1) + "y"
            m.groupValues[1] + " " + v
        },
        r("\\bI am agree\\b", "« I agree » (pas « I am agree »).", "I agree"),
        r("\\bI have (\\d+) years?( old)?\\b", "L'âge : « I am 20 years old » (verbe to be).", "I am \$1 years old"),
        r("\\bI am (\\d+) years\\b(?! old)", "N'oublie pas « old » : I am 20 years old.", "I am \$1 years old"),
        r("\\bI have (hunger|hungry)\\b", "« I am hungry » (to be, pas to have).", "I am hungry"),
        r("\\bI have (thirst|thirsty)\\b", "« I am thirsty » (to be, pas to have).", "I am thirsty"),
        r("\\bI have (cold|hot)\\b", "« I am cold / hot » (to be, pas to have).", "I am \$1"),
        r("\\ba (?!(?:uni|use|usu|eu|one|once))([aeiouAEIOU]\\w*)", "Devant une voyelle on écrit « an » (an apple).", "an \$1"),
        r("\\ban ((?!hour|honest|honor|heir)[^aeiouAEIOU\\s]\\w*)", "Devant une consonne on écrit « a » (a book).", "a \$1"),
        r("\\bpeoples\\b", "« people » n'a pas de S.", "people"),
        r("\\bchilds\\b", "Pluriel de child : children.", "children"),
        r("\\bchildrens\\b", "Pluriel de child : children (sans S en plus).", "children"),
        r("\\bmans\\b", "Pluriel de man : men.", "men"),
        r("\\bwomans\\b", "Pluriel de woman : women.", "women"),
        r("\\b([Hh])ow many cost\\b", "Pour un prix : « How much does it cost? ».", "\$1ow much does it cost"),
        r("\\bmore (better|good)\\b", "« better » suffit (pas « more better »).", "better"),
        Rule(Regex("\\bI am (go|work|eat|play|read|walk|cook|buy|sell|study|speak)\\b(?!ing)"), "Après « I am » on ajoute -ing : I am going, I am working.") { m ->
            "I am " + Conj.ing(m.groupValues[1])
        },
        Rule(Regex("\\b((?i:yesterday)|last (?:week|night|month|year))(,?) ((?i:I|you|we|they|he|she)) (\\w+)\\b"), "Avec yesterday / last…, le verbe est au passé (went, ate, worked).") { m ->
            val v = m.groupValues[4].lowercase()
            val p = when {
                v != "be" && Conj.irr.containsKey(v) -> Conj.irr[v]!!.first
                v in regVerbsEn -> Conj.past(v)
                else -> null
            }
            if (p == null) m.value else m.groupValues[1] + m.groupValues[2] + " " + m.groupValues[3] + " " + p
        },
        Rule(Regex("^(You|They|We) (like|want|need|speak|have|live|work|know|eat) (.+)\\?$"), "Pour une question : « Do you …? » (Do + sujet + verbe).") { m ->
            "Do " + m.groupValues[1].lowercase() + " " + m.groupValues[2] + " " + m.groupValues[3] + "?"
        },
        r("\\bin ((?:Mon|Tues|Wednes|Thurs|Fri|Satur|Sun)day)\\b", "Les jours : « on Monday » (pas in).", "on \$1"),
        r("\\bto home\\b", "« go home » (sans to).", "home"),
        r("\\b(I|you|we|they) like very much (\\w+)", "On dit « I really like … » (pas « like very much »).", "\$1 really like \$2"),
        Rule(Regex("\\b(" + spell.keys.joinToString("|") + ")\\b"), "Faute d'orthographe corrigée.") { m -> spell[m.groupValues[1]] ?: m.value }
    )

    private const val stems = "parl|mang|travaill|habit|aim|regard|cherch|donn|jou|écout|march|cuisin|étudi|achèt|trouv|pens|demand|arriv|rest|chant|visit|prépar|utilis|montr|pass|tomb|entr|port|dans"
    private val frSpell = mapOf(
        "ecole" to "école", "tres" to "très", "deja" to "déjà", "apres" to "après", "francais" to "français",
        "garcon" to "garçon", "beacoup" to "beaucoup", "beaucou" to "beaucoup", "aujourdhui" to "aujourd'hui",
        "dabord" to "d'abord", "mersi" to "merci", "bonjours" to "bonjour", "sil vous plait" to "s'il vous plaît",
        "sil te plait" to "s'il te plaît", "ete" to "été", "mere" to "mère", "pere" to "père", "frere" to "frère"
    )

    val FR: List<Rule> = listOf(
        r("\\bje (est|es)\\b", "Avec « je » : « je suis ».", "je suis"),
        r("\\btu (suis|est)\\b", "Avec « tu » : « tu es ».", "tu es"),
        r("\\b(il|elle|on) (suis|es)\\b", "Avec il / elle / on : « est ».", "\$1 est"),
        r("\\b(ils|elles) (est|es|suis)\\b", "Avec ils / elles : « sont ».", "\$1 sont"),
        r("\\bnous (es|suis)\\b", "Avec « nous » : « nous sommes ».", "nous sommes"),
        r("\\bvous (es|suis)\\b", "Avec « vous » : « vous êtes ».", "vous êtes"),
        r("\\bje (a|as)\\b", "Avec « je » : « j'ai ».", "j'ai"),
        r("\\btu (a|ai)\\b", "Avec « tu » : « tu as ».", "tu as"),
        r("\\b(il|elle|on) (as|ai|ont)\\b", "Avec il / elle / on : « a ».", "\$1 a"),
        r("\\b(ils|elles) (a|as|ai)\\b", "Avec ils / elles : « ont ».", "\$1 ont"),
        r("\\bnous (avez|ont)\\b", "Avec « nous » : « nous avons ».", "nous avons"),
        r("\\bvous (avons|ont)\\b", "Avec « vous » : « vous avez ».", "vous avez"),
        r("\\bje suis (\\d+) ans\\b", "L'âge : « j'ai 20 ans » (verbe avoir).", "j'ai \$1 ans"),
        r("\\bje suis (faim|soif|froid|chaud|peur|honte|sommeil)\\b", "On dit « j'ai faim / soif / froid… » (avoir).", "j'ai \$1"),
        r("\\bj'ai (allé|venu|parti|sorti|arrivé|resté|tombé|entré|monté|descendu|rentré)\\b", "Avec aller, venir, partir, arriver… on utilise « être » : je suis allé.", "je suis \$1"),
        r("\\b(ils|elles|Ils|Elles) on\\b", "« ont » (avoir) s'écrit avec t : ils ont.", "\$1 ont"),
        r("\\b(ils|elles|Ils|Elles) son\\b", "« sont » (être) s'écrit avec t : ils sont.", "\$1 sont"),
        r("\\b(il|elle|on|ce) et (très|grand|grande|petit|petite|content|contente|gentil|gentille|là|ici|malade|fatigué|fatiguée|beau|belle|bon|bonne|un|une|à|en)\\b", "« est » (être) s'écrit avec -est. « et » sert à lier deux mots.", "\$1 est \$2"),
        r("\\b(Il|Elle|On|il|elle|on) à\\b", "« a » (avoir) s'écrit sans accent. (Astuce : il avait.)", "\$1 a"),
        r("\\b(il|Il) y à\\b", "« il y a » : sans accent.", "il y a"),
        r("\\b(ou|Ou) (est|es|sont|vas|va|vont|allez|habites|habite|habitez|travailles|travaille)\\b", "« où » (lieu) s'écrit avec un accent.", "où \$2"),
        r("\\b(sa|Sa) va\\b", "« Ça va » s'écrit avec ç.", "ça va"),
        r("\\bca\\b", "« ça » s'écrit avec ç.", "ça"),
        r("\\bCa\\b", "« Ça » s'écrit avec Ç.", "Ça"),
        r("\\bce est\\b", "« c'est » : ce + est se contracte.", "c'est"),
        r("\\bsi il\\b", "« s'il » : si + il se contracte.", "s'il"),
        r("\\bde (un|une|il|elle|eau|argent|ici)\\b", "Devant une voyelle : d' (d'un, d'ici).", "d'\$1"),
        r("\\bque (il|elle|on|ils|elles)\\b", "Devant une voyelle : qu' (qu'il, qu'elle).", "qu'\$1"),
        r("\\bne (est|a|ai|as|aime|habite)\\b", "Devant une voyelle : n' (n'est, n'a, n'aime).", "n'\$1"),
        r("\\bje (aime|ai|habite|arrive|étudie|achète|écoute|ouvre|attends|adore|apprends)\\b", "Devant une voyelle : j' (j'aime, j'habite).", "j'\$1"),
        Rule(Regex("\\b(le|la|Le|La) (homme|école|ami|amie|enfant|eau|église|argent|arbre|ordinateur|avion)\\b"), "Devant une voyelle : l' (l'homme, l'école).") { m ->
            (if (m.groupValues[1][0].isUpperCase()) "L'" else "l'") + m.groupValues[2]
        },
        r("\\bune (garçon|homme|livre|stylo|cahier|marché|village|frère|père|ami|bureau|ordinateur)\\b", "Ce nom est masculin : « un ».", "un \$1"),
        r("\\bun (fille|femme|maison|table|chaise|voiture|sœur|mère|amie|école|boutique|famille|classe|ville)\\b", "Ce nom est féminin : « une ».", "une \$1"),
        r("\\ble (maison|femme|fille|table|chaise|voiture|boutique|famille|classe|ville|sœur|mère)\\b", "Ce nom est féminin : « la ».", "la \$1"),
        r("\\bla (garçon|livre|marché|village|cahier|stylo|père|frère|bureau)\\b", "Ce nom est masculin : « le ».", "le \$1"),
        r("\\b(les|des|mes|tes|ses|nos|vos|leurs|ces) (livre|cahier|ami|amie|enfant|garçon|stylo|frère|sœur|marché|village|homme|femme|fille|maison|table|chaise|voiture|boutique|école|mère|père|élève|parent)\\b", "Après les / des / mes… le nom est au pluriel : on ajoute -s.", "\$1 \$2s"),
        Rule(Regex("\\bje ((?:$stems)(?:es|ent|ons|ez))\\b"), "Avec « je », les verbes en -er finissent par -e (je parle).") { m ->
            val w = m.groupValues[1]
            val suf = listOf("ent", "ons", "ez", "es").first { w.endsWith(it) }
            "je " + w.dropLast(suf.length) + "e"
        },
        r("\\btu ((?:$stems)e)\\b", "Avec « tu », les verbes en -er finissent par -es (tu parles).", "tu \$1s"),
        Rule(Regex("\\b(il|elle|on) ((?:$stems)es)\\b"), "Avec il / elle / on : -e (il parle), sans s.") { m ->
            m.groupValues[1] + " " + m.groupValues[2].dropLast(1)
        },
        Rule(Regex("\\bnous ((?:$stems)e)\\b"), "Avec « nous » : -ons (nous parlons, nous mangeons).") { m ->
            val st = m.groupValues[1].dropLast(1)
            "nous " + st + (if (st.endsWith("g")) "eons" else "ons")
        },
        r("\\bnous mangons\\b", "Nous mangeons : on garde le e après g.", "nous mangeons"),
        r("\\bvous ((?:$stems)e)\\b", "Avec « vous » : -ez (vous parlez).", "vous \$1z"),
        r("\\b(ils|elles) ((?:$stems)e)\\b", "Avec ils / elles : -ent (ils parlent).", "\$1 \$2nt"),
        r("\\b(j'ai|tu as|il a|elle a|on a|nous avons|vous avez|ils ont|elles ont) ((?:$stems))er\\b", "Passé composé : avoir + participe en -é (j'ai mangé), pas l'infinitif.", "\$1 \$2é"),
        r("\\b((?:je vais|tu vas|il va|elle va|on va|nous allons|vous allez|ils vont|elles vont)) (\\w+)é\\b", "Après aller (futur proche), on met l'infinitif en -er : je vais manger.", "\$1 \$2er"),
        r("\\bbeaucoup des\\b", "« beaucoup de » (pas « des »).", "beaucoup de"),
        r("\\bplus mieux\\b", "« mieux » suffit (pas « plus mieux »).", "mieux"),
        r("\\bplus meilleur\\b", "« meilleur » suffit (pas « plus meilleur »).", "meilleur"),
        r("\\bau jour d'aujourd'hui\\b", "« aujourd'hui » contient déjà « jour ».", "aujourd'hui"),
        r("\\b(monter|descendre|sortir|entrer) (en haut|en bas|dehors|dedans)\\b", "Répétition inutile : « monter » veut déjà dire « en haut ».", "\$1"),
        Rule(Regex("\\b(je|tu|il|elle|nous|vous|ils|elles|on) (?!ne\\b|n')(?:\\w+ )?pas\\b"), "À l'écrit on garde « ne » : je ne mange pas.", true) { m -> m.value },
        Rule(Regex("\\b(" + frSpell.keys.joinToString("|") + ")\\b"), "Accent oublié ou faute d'orthographe corrigée.") { m -> frSpell[m.groupValues[1]] ?: m.value }
    )

    fun check(input: String, course: String): Result {
        var s = input.trim().replace(Regex("\\s+"), " ")
        if (s.isEmpty()) return Result(s, emptyList())
        val notes = mutableListOf<String>()
        for (rule in if (course == "fr") FR else EN) {
            if (rule.noteOnly) {
                if (rule.re.containsMatchIn(s)) notes.add(rule.msg)
            } else {
                val n = rule.re.replace(s) { rule.fn(it) }
                if (n != s) { notes.add(rule.msg); s = n }
            }
        }
        if (s.first().isLowerCase()) {
            s = s.replaceFirstChar { it.uppercase() }
            notes.add("Une phrase commence par une majuscule.")
        }
        if (s.last() !in ".!?") {
            s += "."
            notes.add("Mets un point (ou ? !) à la fin de la phrase.")
        }
        return Result(s, notes.distinct())
    }
}

// ------------------------------------------------------------------
// Conjugaison anglaise
// ------------------------------------------------------------------
object Conj {
    val irr: Map<String, Pair<String, String>> = mapOf(
        "be" to ("was / were" to "been"), "go" to ("went" to "gone"), "eat" to ("ate" to "eaten"),
        "buy" to ("bought" to "bought"), "see" to ("saw" to "seen"), "have" to ("had" to "had"),
        "come" to ("came" to "come"), "do" to ("did" to "done"), "make" to ("made" to "made"),
        "take" to ("took" to "taken"), "get" to ("got" to "got"), "write" to ("wrote" to "written"),
        "drink" to ("drank" to "drunk"), "sell" to ("sold" to "sold"), "speak" to ("spoke" to "spoken"),
        "meet" to ("met" to "met"), "know" to ("knew" to "known"), "give" to ("gave" to "given"),
        "find" to ("found" to "found"), "think" to ("thought" to "thought"), "say" to ("said" to "said"),
        "tell" to ("told" to "told"), "run" to ("ran" to "run"), "read" to ("read" to "read"),
        "sit" to ("sat" to "sat"), "stand" to ("stood" to "stood"), "leave" to ("left" to "left"),
        "bring" to ("brought" to "brought"), "pay" to ("paid" to "paid"), "sleep" to ("slept" to "slept"),
        "forget" to ("forgot" to "forgotten"), "begin" to ("began" to "begun"), "understand" to ("understood" to "understood")
    )

    private val dbl = setOf("stop", "plan", "shop", "chat", "drop", "skip", "jog", "rub", "hug", "beg", "sit", "run", "get", "put", "cut")
    private fun isV(c: Char) = c in "aeiou"

    fun third(v: String): String = when {
        v == "be" -> "is"
        v == "have" -> "has"
        v == "do" -> "does"
        v == "go" -> "goes"
        v.length > 1 && v.endsWith("y") && !isV(v[v.length - 2]) -> v.dropLast(1) + "ies"
        v.endsWith("s") || v.endsWith("x") || v.endsWith("z") || v.endsWith("ch") || v.endsWith("sh") || v.endsWith("o") -> v + "es"
        else -> v + "s"
    }

    fun past(v: String): String = irr[v]?.first ?: when {
        v.endsWith("e") -> v + "d"
        v.length > 1 && v.endsWith("y") && !isV(v[v.length - 2]) -> v.dropLast(1) + "ied"
        v in dbl -> v + v.last() + "ed"
        else -> v + "ed"
    }

    fun participle(v: String): String = irr[v]?.second ?: past(v)

    fun ing(v: String): String = when {
        v == "be" -> "being"
        v.endsWith("ie") -> v.dropLast(2) + "ying"
        v.endsWith("e") && !v.endsWith("ee") -> v.dropLast(1) + "ing"
        v in dbl -> v + v.last() + "ing"
        else -> v + "ing"
    }

    fun table(raw: String): List<Pair<String, List<String>>> {
        val v = raw.trim().lowercase()
        if (v.isEmpty() || !v.all { it.isLetter() }) return emptyList()
        val subj = listOf("I", "you", "he / she / it", "we", "they")
        val s3 = "he / she / it"
        fun pres(s: String) = when {
            v == "be" -> when (s) { "I" -> "I am"; s3 -> "$s is"; else -> "$s are" }
            s == s3 -> "$s ${third(v)}"
            else -> "$s $v"
        }
        val pastList = subj.map { s ->
            if (v == "be") (if (s == "I" || s == s3) "$s was" else "$s were") else "$s ${past(v)}"
        }
        val cont = subj.map { s ->
            val aux = when (s) { "I" -> "am"; s3 -> "is"; else -> "are" }
            "$s $aux ${ing(v)}"
        }
        val neg = if (v == "be") listOf("I am not", "he isn't", "they aren't", "I wasn't", "I won't be")
        else listOf("I don't $v", "he doesn't $v", "I didn't $v", "I won't $v")
        val ques = if (v == "be") listOf("Are you ready?", "Is he ready?", "Were you ready?", "Will you be ready?")
        else listOf("Do you $v?", "Does he $v?", "Did you $v?", "Will you $v?")
        return listOf(
            "Présent simple (habitude)" to subj.map { pres(it) },
            "Passé simple (fini)" to pastList,
            "Futur (will)" to subj.map { "$it will $v" },
            "En ce moment (présent continu)" to cont,
            "Négation" to neg,
            "Questions" to ques,
            "Les 3 formes" to listOf("$v – ${if (v == "be") "was / were" else past(v)} – ${participle(v)}")
        )
    }
}

// ------------------------------------------------------------------
// Conjugaison française
// ------------------------------------------------------------------
object FrConj {
    val irrPres: Map<String, List<String>> = mapOf(
        "être" to listOf("suis", "es", "est", "sommes", "êtes", "sont"),
        "avoir" to listOf("ai", "as", "a", "avons", "avez", "ont"),
        "aller" to listOf("vais", "vas", "va", "allons", "allez", "vont"),
        "faire" to listOf("fais", "fais", "fait", "faisons", "faites", "font"),
        "pouvoir" to listOf("peux", "peux", "peut", "pouvons", "pouvez", "peuvent"),
        "vouloir" to listOf("veux", "veux", "veut", "voulons", "voulez", "veulent"),
        "venir" to listOf("viens", "viens", "vient", "venons", "venez", "viennent"),
        "dire" to listOf("dis", "dis", "dit", "disons", "dites", "disent"),
        "prendre" to listOf("prends", "prends", "prend", "prenons", "prenez", "prennent"),
        "voir" to listOf("vois", "vois", "voit", "voyons", "voyez", "voient"),
        "savoir" to listOf("sais", "sais", "sait", "savons", "savez", "savent"),
        "devoir" to listOf("dois", "dois", "doit", "devons", "devez", "doivent")
    )
    private val part = mapOf(
        "être" to "été", "avoir" to "eu", "aller" to "allé", "faire" to "fait", "pouvoir" to "pu", "vouloir" to "voulu",
        "venir" to "venu", "dire" to "dit", "prendre" to "pris", "voir" to "vu", "savoir" to "su", "devoir" to "dû"
    )
    private val fstem = mapOf(
        "être" to "ser", "avoir" to "aur", "aller" to "ir", "faire" to "fer", "pouvoir" to "pourr", "vouloir" to "voudr",
        "venir" to "viendr", "dire" to "dir", "prendre" to "prendr", "voir" to "verr", "savoir" to "saur", "devoir" to "devr"
    )
    private val etre = setOf("aller", "venir", "arriver", "partir", "sortir", "entrer", "rester", "tomber", "monter", "descendre", "retourner", "devenir", "rentrer", "naître", "mourir")
    private val pron = listOf("je", "tu", "il / elle / on", "nous", "vous", "ils / elles")
    private const val vow = "aeiouhéèêàâîôûAEIOUH"

    fun present(v: String): List<String>? {
        irrPres[v]?.let { return it }
        return when {
            v.endsWith("er") && v.length > 3 -> {
                val st = v.dropLast(2)
                val nous = when {
                    st.endsWith("g") -> st + "eons"
                    st.endsWith("c") -> st.dropLast(1) + "çons"
                    else -> st + "ons"
                }
                listOf(st + "e", st + "es", st + "e", nous, st + "ez", st + "ent")
            }
            v.endsWith("ir") && v.length > 3 -> {
                val st = v.dropLast(2)
                listOf(st + "is", st + "is", st + "it", st + "issons", st + "issez", st + "issent")
            }
            v.endsWith("re") && v.length > 3 -> {
                val st = v.dropLast(2)
                listOf(st + "s", st + "s", st, st + "ons", st + "ez", st + "ent")
            }
            else -> null
        }
    }

    private fun participle(v: String): String = part[v] ?: when {
        v.endsWith("er") -> v.dropLast(2) + "é"
        v.endsWith("ir") -> v.dropLast(2) + "i"
        else -> v.dropLast(2) + "u"
    }

    private fun sub(i: Int, form: String): String =
        if (i == 0 && form.isNotEmpty() && form[0] in vow) "j'$form" else "${pron[i]} $form"

    fun table(raw: String): List<Pair<String, List<String>>> {
        val v = raw.trim().lowercase()
        val pr = present(v) ?: return emptyList()
        val aux = if (v in etre) irrPres["être"]!! else irrPres["avoir"]!!
        val pp = participle(v)
        val ppTxt = { i: Int ->
            if (v in etre) (if (i >= 3) "$pp(e)s" else "$pp(e)") else pp
        }
        val impStem = if (v == "être") "ét" else pr[3].removeSuffix("ons")
        val impEnd = listOf("ais", "ais", "ait", "ions", "iez", "aient")
        val fs = fstem[v] ?: (if (v.endsWith("re")) v.dropLast(1) else v)
        val fEnd = listOf("ai", "as", "a", "ons", "ez", "ont")
        val go = irrPres["aller"]!!
        return listOf(
            "Présent" to pr.indices.map { sub(it, pr[it]) },
            "Passé composé (fini)" to pr.indices.map { sub(it, aux[it] + " " + ppTxt(it)) },
            "Imparfait (habitude dans le passé)" to pr.indices.map { sub(it, impStem + impEnd[it]) },
            "Futur proche" to pr.indices.map { sub(it, go[it] + " " + v) },
            "Futur simple" to pr.indices.map { sub(it, fs + fEnd[it]) },
            "Négation (présent)" to pr.indices.map {
                val f = pr[it]
                "${pron[it]} " + (if (f[0] in vow) "n'$f" else "ne $f") + " pas"
            },
            "Formes" to listOf("infinitif : $v · participe passé : $pp")
        )
    }
}

package com.bassouda.anglais

data class Tip(val fr: String, val bm: String)
data class Word(val en: String, val fr: String, val bm: String)
data class Line(val who: Int, val en: String, val fr: String)
data class Quiz(val q: String, val opts: List<String>, val ans: Int, val why: String)
data class Chapter(
    val emoji: String, val fr: String, val bm: String,
    val explFr: String, val explBm: String,
    val rules: List<Tip>, val diff: List<Tip>,
    val words: List<Word>, val phrases: List<Word>,
    val dialogue: List<Line>, val quiz: List<Quiz>
)

private fun t(fr: String, bm: String) = Tip(fr, bm)
private fun w(en: String, fr: String, bm: String = fr) = Word(en, fr, bm)
private fun l(who: Int, en: String, fr: String) = Line(who, en, fr)
private fun q(q: String, o: List<String>, a: Int, why: String) = Quiz(q, o, a, why)

val CHAPTERS: List<Chapter> by lazy {
    EN_INTRO + listOf(en1(), en2(), en3(), en4(), en5(), en6(), en7(), en8(), en9(), en10(), en11(), en12(), en13(), en14(), en15(), en16(), en17(), en18(), en19(), en20(), en21(), en22(), en23(), en24(), en25(), en26(), en27(), en28(), en29()).mapIndexed { i, c -> enrich(c, EN_EXTRA.getOrNull(i)) } + EN_MORE
}

private fun en1() =
    Chapter(
        "👋", "Saluer et se présenter", "Ka fo ani ka i yɛrɛ jira",
        "Tu apprends à dire bonjour, demander comment ça va, dire ton nom et d'où tu viens. C'est la base pour parler avec n'importe qui.",
        "I bɛna ka fo, ka ɲininka mɔgɔ ka kɛnɛ, ka i tɔgɔ fɔ ani ka fɔ i bɔra yɔrɔ min. O ye fɔlɔ ye walasa ka angilɛkan kuma.",
        listOf(
            t("« My name is… » ou « I am… » pour dire son nom. « I'm » = « I am ».",
                "« My name is… » walima « I am… » ye ka i tɔgɔ fɔ. « I'm » = « I am »."),
            t("« Where are you from ? » = « Tu viens d'où ? ». Réponse : « I'm from Mali. »",
                "« Where are you from? » ye « I bɔra min? » ye. I ka jaabi ye : « I'm from Mali. »")
        ),
        listOf(
            t("En français : « Comment ça va ? ». En anglais : « How are you? » (mot à mot : « Comment es-tu ? »). On répond : « I'm fine, thank you. »",
                "Faransikan na : « Comment ça va ? ». Angilɛkan na : « How are you? ». I bɛ jaabi : « I'm fine, thank you. »"),
            t("« Hello » va à toute heure. « Good morning » seulement le matin, « Good evening » le soir.",
                "« Hello » bɛ se ka kɛ tile bɛɛ. « Good morning » ye sɔgɔma dɔrɔn ye, « Good evening » ye wula ye.")
        ),
        listOf(
            w("hello", "bonjour / salut", "i ni ce"), w("good morning", "bonjour (matin)", "i ni sɔgɔma"),
            w("good afternoon", "bon après-midi", "i ni tile"), w("good evening", "bonsoir", "i ni wula"),
            w("goodbye", "au revoir", "k'an bɛn"), w("thank you", "merci", "i ni ce, barika"),
            w("please", "s'il vous plaît"), w("yes", "oui", "awɔ"), w("no", "non", "ayi"),
            w("name", "nom", "tɔgɔ"), w("friend", "ami", "teri"), w("sorry", "pardon", "yafa")
        ),
        listOf(
            w("My name is Moussa.", "Je m'appelle Moussa.", "N tɔgɔ ye Moussa ye."),
            w("Nice to meet you.", "Enchanté.", "N nisɔndiyara ka i ye."),
            w("How are you?", "Comment vas-tu ?", "I ka kɛnɛ wa?"),
            w("I'm fine, thank you.", "Je vais bien, merci.", "N ka kɛnɛ, i ni ce."),
            w("Where are you from?", "Tu viens d'où ?", "I bɔra min?"),
            w("I am from Mali.", "Je viens du Mali.", "N bɔra Mali la.")
        ),
        listOf(
            l(0, "Hello! My name is Awa.", "Bonjour ! Je m'appelle Awa."),
            l(1, "Hello Awa! I'm Moussa. Nice to meet you.", "Bonjour Awa ! Je suis Moussa. Enchanté."),
            l(0, "Nice to meet you too. How are you?", "Enchantée aussi. Comment vas-tu ?"),
            l(1, "I'm fine, thank you. And you?", "Je vais bien, merci. Et toi ?"),
            l(0, "I'm fine too. Where are you from?", "Moi aussi. Tu viens d'où ?"),
            l(1, "I'm from Mali. I'm from Bamako.", "Je viens du Mali. Je viens de Bamako."),
            l(0, "Great! Goodbye, see you tomorrow.", "Super ! Au revoir, à demain.")
        ),
        listOf(
            q("How are you?", listOf("I'm fine, thank you.", "My name is Awa.", "I am from Mali."), 0, "On répond à « How are you? » par « I'm fine, thank you. »"),
            q("Which one is for the morning?", listOf("Good evening", "Good morning", "Goodbye"), 1, "« Morning » = le matin."),
            q("Where are you from?", listOf("I'm from Mali.", "I'm fine.", "Thank you."), 0, "« I'm from + pays » dit d'où tu viens."),
            q("Complete: My ___ is Moussa.", listOf("name", "from", "fine"), 0, "« My name is… » = Je m'appelle…")
        )
    )

private fun en2() =
    Chapter(
        "🧍", "Le verbe to be (être)", "« To be » (ka kɛ)",
        "« To be » veut dire « être ». C'est le verbe le plus important : on l'utilise pour dire qui on est, comment on va, son âge.",
        "« To be » ye « ka kɛ » ye (être). A ye angilɛkan na kuma fɛn min bɛɛ ye : n ye, i ye, a ye.",
        listOf(
            t("I am · you are · he/she/it is · we are · they are. Forme courte : I'm, you're, he's, we're, they're.",
                "I am · you are · he/she/it is · we are · they are. Kuncɛ : I'm, you're, he's, we're, they're."),
            t("Négation : am not, isn't, aren't. Question : on inverse → Are you…? Is she…?",
                "Banni : am not, isn't, aren't. Ɲininkali : Are you…? Is she…?")
        ),
        listOf(
            t("En français : « J'ai 20 ans ». En anglais : « I am 20 years old ». Jamais « I have 20 years » !",
                "Faransikan na : « J'ai 20 ans ». Angilɛkan na : « I am 20 years old ». I kana a fɔ « I have 20 years »."),
            t("Faim, soif, froid : « I am hungry / thirsty / cold » (être, pas avoir). Et le sujet est obligatoire : « It is hot » (il fait chaud).",
                "Kɔngɔ, soif, froid : « I am hungry / thirsty / cold » (être, pas avoir). Ani sujet ka kan ka fɔ : « It is hot ».")
        ),
        listOf(
            w("I", "je", "n"), w("you", "tu / vous", "i / aw"), w("he / she / it", "il / elle", "a"),
            w("we", "nous", "an"), w("they", "ils / elles", "u"), w("happy", "content", "nisɔndiya"),
            w("tired", "fatigué", "sɛgɛnnen"), w("hungry", "avoir faim", "kɔngɔ"), w("thirsty", "avoir soif"),
            w("cold", "froid"), w("hot", "chaud", "funteni"), w("student", "élève / étudiant", "kalanden")
        ),
        listOf(
            w("I am a student.", "Je suis étudiant.", "N ye kalanden ye."),
            w("She is happy.", "Elle est contente.", "A nisɔndiyara."),
            w("We are friends.", "Nous sommes amis.", "An ye teriw ye."),
            w("They are not here.", "Ils ne sont pas là.", "U tɛ yan."),
            w("Are you hungry?", "Tu as faim ?", "Kɔngɔ bɛ i la wa?"),
            w("I am twenty years old.", "J'ai vingt ans.", "N ka san ye mugan ye.")
        ),
        listOf(
            l(0, "Are you a student?", "Tu es étudiant ?"),
            l(1, "Yes, I am. I am a student.", "Oui. Je suis étudiant."),
            l(0, "How old are you?", "Quel âge as-tu ?"),
            l(1, "I am twenty years old.", "J'ai vingt ans."),
            l(0, "Are you tired?", "Tu es fatigué ?"),
            l(1, "No, I am not tired. I am hungry!", "Non, je ne suis pas fatigué. J'ai faim !"),
            l(0, "Me too! Let's eat.", "Moi aussi ! Mangeons.")
        ),
        listOf(
            q("She ___ happy.", listOf("am", "is", "are"), 1, "She/he/it → is."),
            q("They ___ friends.", listOf("is", "am", "are"), 2, "You/we/they → are."),
            q("How do you say « J'ai 20 ans » ?", listOf("I have 20 years.", "I am 20 years old.", "I is 20."), 1, "En anglais l'âge se dit avec « to be »."),
            q("« I am hungry » means:", listOf("J'ai faim", "Je suis chaud", "J'ai froid"), 0, "Hungry = avoir faim.")
        )
    )

private fun en3() =
    Chapter(
        "🔢", "Les nombres et l'âge", "Jateminɛ ani san",
        "Tu apprends à compter de 1 à 100, dire ton âge et l'heure. Les nombres anglais sont plus simples qu'en français !",
        "I bɛna jateminɛ kalan ka se kɛmɛ ma, ka i ka san fɔ ani lɛrɛ.",
        listOf(
            t("13 à 19 : on ajoute -teen (thirteen, fourteen… nineteen).", "13 ka se 19 ma : -teen (thirteen, fourteen… nineteen)."),
            t("20, 30, 40… : on ajoute -ty (twenty, thirty, forty, fifty). 21 = twenty-one.", "20, 30, 40… : -ty (twenty, thirty, forty, fifty). 21 = twenty-one.")
        ),
        listOf(
            t("70 = seventy, 80 = eighty, 90 = ninety. Pas de « soixante-dix » ni de « quatre-vingts » : c'est plus facile !",
                "Faransikan na 70 = soixante-dix, 80 = quatre-vingts. Angilɛkan na : seventy, eighty, ninety — a nɔgɔ ka tɛmɛ !"),
            t("Attention : forty (40) s'écrit SANS « u » (≠ four). Heure : « It is ten o'clock » = Il est dix heures.",
                "Ɲɛmɔgɔ : forty (40) tɛ « u » da (≠ four). Lɛrɛ : « It is ten o'clock ».")
        ),
        listOf(
            w("one", "un", "kelen"), w("two", "deux", "fila"), w("three", "trois", "saba"), w("four", "quatre", "naani"),
            w("five", "cinq", "duuru"), w("six", "six", "wɔɔrɔ"), w("seven", "sept", "wolonwula"), w("eight", "huit", "segin"),
            w("nine", "neuf", "kɔnɔntɔn"), w("ten", "dix", "tan"), w("twenty", "vingt", "mugan"), w("hundred", "cent", "kɛmɛ")
        ),
        listOf(
            w("How old are you?", "Quel âge as-tu ?", "I ka san joli?"),
            w("I am twenty-five.", "J'ai vingt-cinq ans.", "N ka san ye mugan ni duuru ye."),
            w("What time is it?", "Quelle heure est-il ?", "Lɛrɛ joli la?"),
            w("It is ten o'clock.", "Il est dix heures.", "Lɛrɛ tan la."),
            w("I have three brothers.", "J'ai trois frères.", "N ka balimakɛw ye saba ye."),
            w("One hundred people.", "Cent personnes.", "Mɔgɔ kɛmɛ.")
        ),
        listOf(
            l(0, "How old are you?", "Quel âge as-tu ?"),
            l(1, "I am twenty-five. And you?", "J'ai vingt-cinq ans. Et toi ?"),
            l(0, "I am thirty.", "J'ai trente ans."),
            l(1, "What time is it?", "Quelle heure est-il ?"),
            l(0, "It is ten o'clock.", "Il est dix heures."),
            l(1, "Thank you!", "Merci !")
        ),
        listOf(
            q("How do you say 40?", listOf("fourty", "forty", "fourteen"), 1, "40 = forty (sans u)."),
            q("Which number is 70?", listOf("seventeen", "seventy", "sixty"), 1, "70 = seventy."),
            q("« Twelve » = ", listOf("2", "12", "20"), 1, "Twelve = 12."),
            q("How old are you? (20)", listOf("I am twenty years old.", "I have twenty years.", "I twenty."), 0, "On utilise « to be » pour l'âge.")
        )
    )

private fun en4() =
    Chapter(
        "🛒", "Au marché et à la boutique", "Sugu la ani dukɛnɛ la",
        "Tu apprends à demander un prix, acheter, discuter et dire merci au marché ou à la boutique.",
        "I bɛna kalan ka sɔngɔ ɲininka, ka fɛn san, ka sɔngɔ dɔgɔya ani ka barika da sugu la.",
        listOf(
            t("« How much is it? » = C'est combien ? Pour plusieurs choses : « How much are they? »", "« How much is it? » ye sɔngɔ ɲininkali ye."),
            t("« I would like… » = Je voudrais… (poli). « Can I have…? » = Je peux avoir… ?", "« I would like… » ye ka fɛn ɲini ni politesse ye."),
            t("« some » devant ce qu'on ne compte pas : some rice, some water.", "« some » = dɔ : some rice, some water.")
        ),
        listOf(
            t("Français : « combien » seulement. Anglais : « how much » pour ce qu'on ne compte pas (eau, riz, argent), « how many » pour ce qu'on compte (tomatoes).",
                "Faransikan na « combien » kelen dɔrɔn. Angilɛkan na : how much (a tɛ jate : water, rice) / how many (a bɛ jate : tomatoes)."),
            t("Pluriel : tomato → tomatoes (+es après o).", "Pluriel : tomato → tomatoes (+es).")
        ),
        listOf(
            w("market", "marché", "sugu"), w("shop", "boutique", "dukɛnɛ"), w("price", "prix", "sɔngɔ"),
            w("money", "argent", "wari"), w("cheap", "pas cher"), w("expensive", "cher"),
            w("buy", "acheter", "san"), w("sell", "vendre", "feere"), w("rice", "riz", "malo"),
            w("fish", "poisson", "jɛgɛ"), w("meat", "viande", "sogo"), w("bread", "pain", "buru"),
            w("water", "eau", "ji"), w("tomato", "tomate", "tomati")
        ),
        listOf(
            w("How much is this?", "C'est combien ?", "Nin sɔngɔ ye joli ye?"),
            w("I would like some rice, please.", "Je voudrais du riz, s'il vous plaît.", "N b'a fɛ ka malo san."),
            w("It is too expensive.", "C'est trop cher.", "A ka cher kojugu."),
            w("Can you lower the price?", "Tu peux baisser le prix ?", "I bɛ se ka sɔngɔ dɔgɔya wa?"),
            w("Here is your money.", "Voici ton argent.", "I ka wari in lo."),
            w("Thank you, goodbye!", "Merci, au revoir !", "I ni ce, k'an bɛn!")
        ),
        listOf(
            l(0, "Good morning! Can I help you?", "Bonjour ! Je peux vous aider ?"),
            l(1, "Good morning. I would like some rice, please.", "Bonjour. Je voudrais du riz, s'il vous plaît."),
            l(0, "Of course. Here you are.", "Bien sûr. Voilà."),
            l(1, "How much is it?", "C'est combien ?"),
            l(0, "It is two thousand francs.", "C'est deux mille francs."),
            l(1, "That is too expensive. Can you lower the price?", "C'est trop cher. Vous pouvez baisser le prix ?"),
            l(0, "OK, one thousand five hundred.", "D'accord, mille cinq cents."),
            l(1, "Deal! Thank you.", "Marché conclu ! Merci."),
            l(0, "You are welcome!", "Je vous en prie !")
        ),
        listOf(
            q("How ___ is the rice?", listOf("many", "much", "old"), 1, "Le riz ne se compte pas → how much."),
            q("« Expensive » means:", listOf("cher", "pas cher", "gratuit"), 0, "Expensive = cher. Cheap = pas cher."),
            q("I ___ like some water, please.", listOf("would", "am", "does"), 0, "« I would like » = je voudrais."),
            q("Plural of tomato:", listOf("tomatos", "tomatoes", "tomatoies"), 1, "Tomato → tomatoes.")
        )
    )

private fun en5() =
    Chapter(
        "👨‍👩‍👧", "La famille et le verbe to have", "Denbaya ani « to have »",
        "Tu apprends à parler de ta famille et à dire ce que tu as, avec le verbe « to have » (avoir).",
        "I bɛna denbaya mɔgɔw tɔgɔw kalan ani « to have » (ka sɔrɔ / avoir).",
        listOf(
            t("I have · you have · he/she/it HAS · we have · they have.", "I have · you have · he/she/it HAS · we have · they have."),
            t("Négation : don't have / doesn't have. Question : Do you have…? Does she have…?", "Banni : don't have / doesn't have. Ɲininkali : Do you have…? Does she have…?")
        ),
        listOf(
            t("« Il a » = « he has » (jamais « he have »). Et l'âge, la faim, le froid : « to be », pas « to have » !",
                "« Il a » = « he has » (a tɛ « he have »). San ni kɔngɔ : « to be », a tɛ « to have »."),
            t("Pas de genre : « my brother » et « my sister » gardent « my ».", "my = n ka, your = i ka, his/her = a ka.")
        ),
        listOf(
            w("family", "famille", "denbaya"), w("mother", "mère", "ba"), w("father", "père", "fa"),
            w("brother", "frère", "balimakɛ"), w("sister", "sœur", "balimamuso"), w("son", "fils", "denkɛ"),
            w("daughter", "fille", "denmuso"), w("husband", "mari", "cɛ"), w("wife", "femme (épouse)", "muso"),
            w("child", "enfant", "den"), w("baby", "bébé"), w("grandmother", "grand-mère")
        ),
        listOf(
            w("I have two brothers.", "J'ai deux frères.", "N ka balimakɛw ye fila ye."),
            w("She has a sister.", "Elle a une sœur.", "A ka balimamuso kelen bɛ yen."),
            w("Do you have children?", "Tu as des enfants ?", "Denw bɛ i fɛ wa?"),
            w("I don't have a car.", "Je n'ai pas de voiture.", "Mobili tɛ n fɛ."),
            w("My father is old.", "Mon père est âgé.", "N fa kɔrɔla."),
            w("We have a big family.", "Nous avons une grande famille.", "An ka denbaya ka bon.")
        ),
        listOf(
            l(0, "Do you have a big family?", "Tu as une grande famille ?"),
            l(1, "Yes, I have three brothers and two sisters.", "Oui, j'ai trois frères et deux sœurs."),
            l(0, "Wow! Do you have children?", "Wow ! Tu as des enfants ?"),
            l(1, "No, I don't. But my sister has a baby.", "Non. Mais ma sœur a un bébé."),
            l(0, "That is nice! Does she live here?", "C'est bien ! Elle habite ici ?"),
            l(1, "Yes, she does.", "Oui.")
        ),
        listOf(
            q("He ___ two brothers.", listOf("have", "has", "haves"), 1, "He/she/it → has."),
            q("I ___ have a car. (non)", listOf("don't", "doesn't", "isn't"), 0, "I → don't have."),
            q("___ she have a sister?", listOf("Do", "Does", "Is"), 1, "She → Does."),
            q("« Sister » =", listOf("frère", "sœur", "mère"), 1, "Sister = sœur.")
        )
    )

private fun en6() =
    Chapter(
        "🔁", "Le présent simple (verbes réguliers)", "Présent simple (verbe régulier)",
        "Le présent simple sert pour les habitudes, la routine et les vérités : « I work every day. » C'est le temps le plus utilisé.",
        "Présent simple ye fɛn bɛ kɛ tuma bɛɛ : baara, dumuni, kalan…",
        listOf(
            t("I / you / we / they + verbe : I work. — He / she / it + verbe + S : he works.", "I/you/we/they + verbe : I work. He/she/it + verbe + s : he works."),
            t("Orthographe : +es après s, sh, ch, x, o (watches, goes) ; consonne + y → ies (study → studies).", "+es : watches, goes ; y → ies : studies."),
            t("Négation : don't / doesn't + verbe de base (SANS s). Question : Do / Does + sujet + verbe.", "Banni : don't / doesn't + verbe (s tɛ). Ɲininkali : Do / Does + sujet + verbe.")
        ),
        listOf(
            t("Français : le verbe change à toutes les personnes (je travaille, nous travaillons). Anglais : un seul changement, le « s » à he / she / it.",
                "Faransikan na verbe bɛɛ bɛ yɛlɛma. Angilɛkan na « s » dɔrɔn bɛ he/she/it kan."),
            t("Après does / doesn't le verbe reste simple : « Does he work? » (pas « Does he works? »).", "« Does he works? » ye fili ye. A ka kan ka kɛ « Does he work? ».")
        ),
        listOf(
            w("work", "travailler", "baara kɛ"), w("eat", "manger", "dumu"), w("drink", "boire", "min"),
            w("sleep", "dormir", "sunɔgɔ"), w("play", "jouer", "tulon"), w("walk", "marcher", "taama"),
            w("study", "étudier", "kalan"), w("cook", "cuisiner"), w("live", "habiter", "sigi"),
            w("like", "aimer"), w("every day", "tous les jours", "don o don"), w("always", "toujours")
        ),
        listOf(
            w("I work in a shop.", "Je travaille dans une boutique.", "N bɛ baara kɛ dukɛnɛ kɔnɔ."),
            w("He plays football every day.", "Il joue au foot tous les jours.", "A bɛ futiballu tulon don o don."),
            w("She doesn't eat meat.", "Elle ne mange pas de viande.", "A t'a sogo dun."),
            w("Do you drink tea?", "Tu bois du thé ?", "I bɛ ti min wa?"),
            w("We study English every night.", "Nous étudions l'anglais chaque soir.", "An bɛ angilɛkan kalan su o su."),
            w("My mother cooks rice.", "Ma mère cuisine du riz.", "N ba bɛ malo dilan.")
        ),
        listOf(
            l(0, "What do you do every day?", "Que fais-tu tous les jours ?"),
            l(1, "I work in a shop. I start at eight.", "Je travaille dans une boutique. Je commence à huit heures."),
            l(0, "Does your brother work too?", "Ton frère travaille aussi ?"),
            l(1, "No, he doesn't work. He studies at school.", "Non, il ne travaille pas. Il étudie à l'école."),
            l(0, "Do you cook at home?", "Tu cuisines à la maison ?"),
            l(1, "Yes, I cook every evening.", "Oui, je cuisine chaque soir.")
        ),
        listOf(
            q("He ___ in a shop.", listOf("work", "works", "working"), 1, "He → verbe + s."),
            q("She ___ like fish.", listOf("don't", "doesn't", "isn't"), 1, "She → doesn't + verbe de base."),
            q("___ you play football?", listOf("Do", "Does", "Are"), 0, "You → Do."),
            q("Which is correct?", listOf("Does he works?", "Does he work?", "Do he work?"), 1, "Après Does : verbe sans s."),
            q("study → he ___", listOf("studys", "studies", "studyes"), 1, "Consonne + y → ies.")
        )
    )

private fun en7() =
    Chapter(
        "📦", "Les articles et le pluriel", "A / an / the ani pluriel",
        "Tu apprends « a », « an », « the », et comment faire le pluriel des noms (un livre → des livres).",
        "A / an / the ani pluriel (fɛn caman).",
        listOf(
            t("a devant une consonne (a book), an devant une voyelle (an apple). the = le / la / les.", "a (consonne) : a book. an (voyelle) : an apple. the = le/la/les."),
            t("Pluriel : +s (books), +es (boxes, buses), consonne + y → ies (baby → babies).", "Pluriel : +s, +es, y → ies."),
            t("Pluriels irréguliers : man → men, woman → women, child → children, person → people.", "man → men, woman → women, child → children, person → people.")
        ),
        listOf(
            t("L'anglais n'a pas de masculin / féminin pour les choses : « the » pour tout (le, la, les).", "Angilɛkan na fɛnw tɛ masculin walima féminin ye : « the » dɔrɔn bɛ kɛ."),
            t("L'adjectif va AVANT le nom et ne change jamais : a red car, two red cars (≠ une voiture rouge).", "Adjectif bɛ sigi fɛn ɲɛ, ani a tɛ yɛlɛma : a red car, two red cars.")
        ),
        listOf(
            w("book", "livre"), w("pen", "stylo"), w("table", "table"), w("chair", "chaise"),
            w("man", "homme", "cɛ"), w("woman", "femme", "muso"), w("child", "enfant", "den"),
            w("apple", "pomme"), w("egg", "œuf"), w("car", "voiture", "mobili"), w("house", "maison", "so"),
            w("people", "les gens", "mɔgɔw")
        ),
        listOf(
            w("This is a book.", "C'est un livre.", "Nin ye gafe ye."),
            w("I have an apple.", "J'ai une pomme.", "Pomu kelen bɛ n fɛ."),
            w("These are my pens.", "Ce sont mes stylos.", "Nin ye n ka stilow ye."),
            w("The car is red.", "La voiture est rouge.", "Mobili ye bilen ye."),
            w("Two men and three women.", "Deux hommes et trois femmes.", "Cɛw fila ani musow saba."),
            w("The children are happy.", "Les enfants sont contents.", "Denw nisɔndiyara.")
        ),
        listOf(
            l(0, "What is this?", "C'est quoi ça ?"),
            l(1, "It is a book.", "C'est un livre."),
            l(0, "And these?", "Et ça (plusieurs) ?"),
            l(1, "These are pens. I have two pens and an apple.", "Ce sont des stylos. J'ai deux stylos et une pomme."),
            l(0, "Do you have a red car?", "Tu as une voiture rouge ?"),
            l(1, "No, I have a blue house.", "Non, j'ai une maison bleue.")
        ),
        listOf(
            q("___ apple", listOf("a", "an", "the a"), 1, "Apple commence par une voyelle → an."),
            q("Plural of child:", listOf("childs", "children", "childen"), 1, "Child → children."),
            q("Plural of baby:", listOf("babys", "babies", "babyes"), 1, "Consonne + y → ies."),
            q("Which is correct?", listOf("a cars red", "a red car", "a car red"), 1, "L'adjectif avant le nom.")
        )
    )

private fun en8() =
    Chapter(
        "👤", "Pronoms et adjectifs possessifs", "Pronom ani possessif",
        "Tu apprends je / tu / il… et mon / ton / son… pour parler de toi, de ta famille et de tes affaires.",
        "Pronom (n, i, a, an, aw, u) ani possessif (n ka, i ka, a ka…).",
        listOf(
            t("I → my · you → your · he → his · she → her · it → its · we → our · they → their.", "I → my · you → your · he → his · she → her · it → its · we → our · they → their."),
            t("Pronoms compléments : me, you, him, her, it, us, them (give it to me).", "me, you, him, her, it, us, them.")
        ),
        listOf(
            t("En français le possessif s'accorde avec la chose (son père / sa mère). En anglais il dépend de QUI possède : « his father » (le père de lui), « her father » (le père d'elle).",
                "Faransikan na « son père » ye « his father » walima « her father » : i bɛ a lɔn ni cɛ walima muso ka fa ye."),
            t("« my » ne change jamais : my brother, my sister, my friends.", "« my » tɛ yɛlɛma : my brother, my sister, my friends.")
        ),
        listOf(
            w("my", "mon / ma / mes", "n ka"), w("your", "ton / ta / tes / votre", "i ka"), w("his", "son / sa (à lui)", "a ka"),
            w("her", "son / sa (à elle)", "a ka"), w("our", "notre / nos", "an ka"), w("their", "leur / leurs", "u ka"),
            w("me", "moi / me"), w("him", "lui"), w("us", "nous"), w("them", "eux / elles")
        ),
        listOf(
            w("This is my father. His name is Ali.", "C'est mon père. Il s'appelle Ali.", "Nin ye n fa ye. A tɔgɔ ye Ali ye."),
            w("She is my sister. Her name is Fanta.", "C'est ma sœur. Elle s'appelle Fanta.", "Nin ye n balimamuso ye. A tɔgɔ ye Fanta ye."),
            w("Our house is big.", "Notre maison est grande.", "An ka so ka bon."),
            w("Their shop is near.", "Leur boutique est proche.", "U ka dukɛnɛ bɛ gɛrɛ."),
            w("Give it to me.", "Donne-le-moi.", "A di n ma."),
            w("I like them.", "Je les aime bien.", "N b'u fɛ.")
        ),
        listOf(
            l(0, "Who is this?", "C'est qui ?"),
            l(1, "This is my father. His name is Ali.", "C'est mon père. Il s'appelle Ali."),
            l(0, "And this woman?", "Et cette femme ?"),
            l(1, "This is my mother. Her name is Fanta.", "C'est ma mère. Elle s'appelle Fanta."),
            l(0, "Where do they live?", "Ils habitent où ?"),
            l(1, "They live in Segou. Our house is big.", "Ils habitent à Ségou. Notre maison est grande.")
        ),
        listOf(
            q("Awa is a girl. ___ name is Awa.", listOf("His", "Her", "Their"), 1, "Une fille → her."),
            q("Moussa has a car. ___ car is red.", listOf("His", "Her", "Our"), 0, "Un garçon → his."),
            q("We have a house. ___ house is big.", listOf("Their", "Your", "Our"), 2, "We → our."),
            q("« Give it to ___ » (à moi)", listOf("I", "me", "my"), 1, "Après « to » : me.")
        )
    )

private fun en9() =
    Chapter(
        "⏪", "Le passé simple", "Passé simple (fɛn tɛmɛnen)",
        "Le passé simple sert à parler de ce qui est fini : hier, la semaine dernière, il y a deux jours.",
        "Passé simple ye fɛn tɛmɛnen ye : yesterday, last week.",
        listOf(
            t("Verbes réguliers : + ed (work → worked). Finit par e : + d (like → liked). Consonne + y → ied (study → studied).", "Régulier : + ed : work → worked, like → liked, study → studied."),
            t("Verbes irréguliers à apprendre : go → went, eat → ate, buy → bought, see → saw, have → had, make → made.", "Irrégulier : go → went, eat → ate, buy → bought, see → saw."),
            t("Négation : didn't + verbe de base. Question : Did + sujet + verbe de base. (I didn't go. Did you go?)", "Banni : didn't + verbe. Ɲininkali : Did + sujet + verbe.")
        ),
        listOf(
            t("Anglais : « I worked » = j'ai travaillé ET je travaillais (souvent). Pas d'auxiliaire avoir / être comme en français.", "« I worked » = j'ai travaillé. Auxiliaire tɛ."),
            t("La forme est la même pour tous : I worked, you worked, he worked, we worked, they worked.", "Passé bɛ kelen bɛɛ ye : I worked, you worked, he worked."),
            t("Après did : verbe SANS ed : « Did you work? » (≠ Did you worked?).", "« Did you worked? » ye fili ye.")
        ),
        listOf(
            w("yesterday", "hier", "kunu"), w("last week", "la semaine dernière"), w("ago", "il y a"),
            w("worked", "travaillé"), w("played", "joué"), w("visited", "visité"),
            w("went", "allé (go)", "taara"), w("ate", "mangé (eat)", "dun"), w("bought", "acheté (buy)", "san"),
            w("saw", "vu (see)"), w("had", "eu (have)"), w("made", "fait (make)")
        ),
        listOf(
            w("Yesterday I worked at the market.", "Hier j'ai travaillé au marché.", "Kunu n ye baara kɛ sugu la."),
            w("She went to Bamako last week.", "Elle est allée à Bamako la semaine dernière.", "A taara Bamako dɔgɔkun tɛmɛnen na."),
            w("We ate rice and fish.", "Nous avons mangé du riz et du poisson.", "An ye malo ni jɛgɛ dun."),
            w("I didn't see him.", "Je ne l'ai pas vu.", "N ma a ye."),
            w("Did you buy bread?", "Tu as acheté du pain ?", "I ye buru san wa?"),
            w("They played football two days ago.", "Ils ont joué au foot il y a deux jours.", "U ye futiballu tulon don fila tɛmɛnen.")
        ),
        listOf(
            l(0, "What did you do yesterday?", "Qu'as-tu fait hier ?"),
            l(1, "I worked at the market. I sold rice.", "J'ai travaillé au marché. J'ai vendu du riz."),
            l(0, "Did you eat at home?", "Tu as mangé à la maison ?"),
            l(1, "Yes, I ate rice and fish. And you?", "Oui, j'ai mangé du riz et du poisson. Et toi ?"),
            l(0, "I went to Bamako. I didn't work.", "Je suis allé à Bamako. Je n'ai pas travaillé."),
            l(1, "Nice! Did you see your brother?", "Super ! Tu as vu ton frère ?")
        ),
        listOf(
            q("Yesterday I ___ football.", listOf("play", "played", "plays"), 1, "Hier = passé → played."),
            q("Past of go:", listOf("goed", "went", "gone"), 1, "go → went (irrégulier)."),
            q("Did you ___ bread?", listOf("bought", "buy", "buys"), 1, "Après Did : verbe de base."),
            q("Past of study:", listOf("studyed", "studied", "studed"), 1, "Consonne + y → ied.")
        )
    )

private fun en10() =
    Chapter(
        "❓", "Poser des questions", "Ɲininkali kɛli",
        "Tu apprends les mots pour poser des questions : what, where, when, who, why, how. C'est la clé pour parler avec les gens.",
        "Ɲininkali ta : what, where, when, who, why, how.",
        listOf(
            t("Mot interrogatif + do / does / did + sujet + verbe : Where do you live? What did she buy?", "Wh + do/does/did + sujet + verbe : Where do you live?"),
            t("Avec « to be » : mot interrogatif + am / is / are + sujet : Where is the market? Why are you late?", "« To be » la : Where is the market?"),
            t("Oui / non : Do you…? Are you…? Can you…? Is he…?", "Do you…? Are you…? Can you…?")
        ),
        listOf(
            t("En français on peut poser une question avec la voix (« Tu viens ? »). En anglais il faut presque toujours Do / Does / Did / Are / Is : « Do you come? ».",
                "Faransikan na i bɛ se ka ɲininka ni kan ye. Angilɛkan na a ka kan ka « Do » : « Do you come? »."),
            t("« Est-ce que » n'existe pas en anglais : « Est-ce que tu manges ? » = « Do you eat? ».", "« Est-ce que » tɛ angilɛkan na.")
        ),
        listOf(
            w("what", "que / quoi", "mun"), w("where", "où", "min"), w("when", "quand", "tuma jumɛn"),
            w("who", "qui", "jɔn"), w("why", "pourquoi", "mun na"), w("how", "comment", "cogo di"),
            w("how much", "combien (non comptable)"), w("how many", "combien (comptable)", "joli"),
            w("which", "quel / lequel"), w("because", "parce que", "katuguni")
        ),
        listOf(
            w("What is your name?", "Comment tu t'appelles ?", "I tɔgɔ ye di?"),
            w("Where do you live?", "Tu habites où ?", "I sigilen bɛ min?"),
            w("When does the market open?", "Quand ouvre le marché ?", "Sugu bɛ da wagati jumɛn?"),
            w("Who is that man?", "C'est qui cet homme ?", "Nin cɛ in ye jɔn ye?"),
            w("Why are you late?", "Pourquoi tu es en retard ?", "I segera mun na?"),
            w("How do you say this in English?", "Comment dit-on ça en anglais ?", "I bɛ nin fɔ cogo di angilɛkan na?")
        ),
        listOf(
            l(0, "Excuse me! Where is the market?", "Excusez-moi ! Où est le marché ?"),
            l(1, "It is near the school.", "Il est près de l'école."),
            l(0, "What time does it open?", "À quelle heure ouvre-t-il ?"),
            l(1, "It opens at seven.", "Il ouvre à sept heures."),
            l(0, "How much is the bus ticket?", "Combien coûte le ticket de bus ?"),
            l(1, "It is two hundred francs.", "C'est deux cents francs."),
            l(0, "Thank you very much!", "Merci beaucoup !"),
            l(1, "You are welcome.", "Je vous en prie.")
        ),
        listOf(
            q("___ do you live?", listOf("Where", "Who", "Why"), 0, "Where = où."),
            q("___ is that man? (qui)", listOf("What", "Who", "When"), 1, "Who = qui."),
            q("Correct question:", listOf("You like rice?", "Do you like rice?", "Like you rice?"), 1, "Il faut Do en anglais."),
            q("« Why » means:", listOf("quand", "pourquoi", "comment"), 1, "Why = pourquoi.")
        )
    )

private fun en11() =
    Chapter(
        "💪", "Can, must, want to (pouvoir, devoir, vouloir)", "Can, must (ka se, ka kan)",
        "Ces petits verbes servent à dire ce que tu peux, dois ou veux faire. Ils sont très utiles pour demander de l'aide.",
        "Nin kumaw bɛ fɔ i bɛ se ka min kɛ, i ka kan ka min kɛ, i b'a fɛ ka min kɛ.",
        listOf(
            t("can + verbe de base pour toutes les personnes : I can swim, he can swim (jamais de s).", "can + verbe : I can swim, he can swim (s tɛ)."),
            t("Négation : can't (cannot). Question : Can you help me? Obligation : must / have to. Conseil : should.", "Banni : can't. Ɲininkali : Can you…? Must = ka kan. Should = a ka ɲi."),
            t("want to / need to + verbe : I want to learn. I need to work.", "want to / need to + verbe.")
        ),
        listOf(
            t("« Je sais nager » = « I can swim » (savoir faire = can). Après can : pas de « to » (✗ can to swim).", "« Je sais nager » = « I can swim ». Can kɔ « to » tɛ."),
            t("« He cans » ✗ → « He can » ✓. Can ne change jamais.", "« He cans » ✗ → « He can » ✓.")
        ),
        listOf(
            w("can", "pouvoir / savoir faire", "ka se"), w("can't", "ne pas pouvoir"), w("must", "devoir (obligation)", "ka kan"),
            w("should", "il vaut mieux / devrait"), w("want to", "vouloir", "ka fɛ"), w("need to", "avoir besoin de"),
            w("swim", "nager"), w("drive", "conduire"), w("help", "aider", "dɛmɛ"), w("learn", "apprendre", "kalan")
        ),
        listOf(
            w("I can speak English a little.", "Je parle un peu anglais.", "N bɛ se ka angilɛkan fɔ dɔɔnin."),
            w("Can you help me, please?", "Tu peux m'aider, s'il te plaît ?", "I bɛ se ka n dɛmɛ wa?"),
            w("She can't swim.", "Elle ne sait pas nager.", "A t'a se ka ji la tulon."),
            w("You must come early.", "Tu dois venir tôt.", "I ka kan ka na sɔgɔma."),
            w("I want to learn English.", "Je veux apprendre l'anglais.", "N b'a fɛ ka angilɛkan kalan.")
        ),
        listOf(
            l(0, "Can you help me, please?", "Tu peux m'aider, s'il te plaît ?"),
            l(1, "Of course. What do you need?", "Bien sûr. De quoi as-tu besoin ?"),
            l(0, "I need to find the bus station.", "Je dois trouver la gare routière."),
            l(1, "You can take bus number five.", "Tu peux prendre le bus numéro cinq."),
            l(0, "Can I pay in francs?", "Je peux payer en francs ?"),
            l(1, "Yes, you can.", "Oui, tu peux.")
        ),
        listOf(
            q("She ___ swim.", listOf("can", "cans", "can to"), 0, "Can ne prend ni s ni to."),
            q("« Je sais parler français » :", listOf("I can speak French.", "I know speak French.", "I can to speak French."), 0, "Savoir faire = can."),
            q("___ you help me?", listOf("Can", "Do can", "Are"), 0, "Question : Can + sujet + verbe."),
            q("You ___ come early. (obligation)", listOf("must", "can", "want"), 0, "Must = obligation.")
        )
    )

private fun en12() =
    Chapter(
        "📅", "Les jours, les mois, l'heure et le temps", "Don, kalo, lɛrɛ ani tilema",
        "Tu apprends à dire le jour, la date, l'heure et le temps qu'il fait. Utile pour fixer un rendez-vous.",
        "I bɛna don, kalo, lɛrɛ ani sanji/funteni fɔ. A nafa ka bon ka ɲɔgɔn ɲɛ sigi.",
        listOf(
            t("Jours : Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday. Avec « on » : on Monday.", "Don : Monday… Sunday. « on Monday »."),
            t("Mois : in January, in March. Heure : at 8 o'clock. « What day is it? » « What time is it? »", "Kalo : in January. Lɛrɛ : at 8 o'clock."),
            t("Temps : It is sunny / rainy / hot / cold. « What's the weather like? »", "It is sunny / rainy / hot / cold.")
        ),
        listOf(
            t("En anglais les jours et les mois prennent une MAJUSCULE (Monday, January). En français : lundi, janvier (minuscule).", "Angilɛkan na don ni kalo ye majuscule ye (Monday). Faransikan na minuscule."),
            t("« Lundi » = « on Monday » (pas de « le »). « It is hot » (il fait chaud) : le sujet « it » est obligatoire.", "« on Monday ». « It is hot » : « it » ka kan ka fɔ.")
        ),
        listOf(
            w("Monday", "lundi"), w("Tuesday", "mardi"), w("Wednesday", "mercredi"), w("Thursday", "jeudi"),
            w("Friday", "vendredi"), w("Saturday", "samedi"), w("Sunday", "dimanche"),
            w("today", "aujourd'hui", "bi"), w("tomorrow", "demain", "sini"), w("sunny", "ensoleillé"), w("rainy", "pluvieux", "sanji"), w("month", "mois", "kalo")
        ),
        listOf(
            w("What day is it today?", "On est quel jour aujourd'hui ?", "Bi ye don jumɛn ye?"),
            w("It is Monday.", "C'est lundi.", "Bi ye lundi ye."),
            w("The market is on Saturday.", "Le marché est le samedi.", "Sugu bɛ samedi."),
            w("I work from Monday to Friday.", "Je travaille du lundi au vendredi.", "N bɛ baara kɛ lundi ka se vendredi ma."),
            w("It is rainy today.", "Il pleut aujourd'hui.", "Bi sanji bɛ na.")
        ),
        listOf(
            l(0, "What day is it today?", "On est quel jour ?"),
            l(1, "It is Friday.", "C'est vendredi."),
            l(0, "Let's meet tomorrow at eight o'clock.", "Voyons-nous demain à huit heures."),
            l(1, "Tomorrow is Saturday. OK, see you at the market.", "Demain c'est samedi. D'accord, à demain au marché."),
            l(0, "What is the weather like?", "Quel temps fait-il ?"),
            l(1, "It is sunny and hot.", "Il fait soleil et chaud.")
        ),
        listOf(
            q("« Lundi » en anglais :", listOf("monday", "Monday", "the Monday"), 1, "Majuscule, sans article."),
            q("The market is ___ Saturday.", listOf("in", "on", "at"), 1, "Jours : on."),
            q("It is ___ today. (il pleut)", listOf("rainy", "sunny", "cold"), 0, "Rainy = pluvieux."),
            q("What time is it? (8h)", listOf("It is eight o'clock.", "It has eight.", "Eight hour."), 0, "It is … o'clock.")
        )
    )

private fun en13() =
    Chapter(
        "🏃", "Le présent continu (en ce moment)", "Présent continu (sisan)",
        "Le présent continu dit ce qui se passe MAINTENANT : « I am eating » = je suis en train de manger.",
        "Présent continu bɛ fɔ fɛn bɛ kɛ sisan : « I am eating » = n bɛ dumuni kɛ sisan.",
        listOf(
            t("am / is / are + verbe en -ing : I am working, she is cooking, they are playing.", "am / is / are + verbe-ing : I am working."),
            t("Orthographe : write → writing (on enlève le e) ; run → running (on double la consonne) ; lie → lying.", "write → writing ; run → running."),
            t("Négation : I am not working. Question : Are you working?", "Banni : am not / isn't / aren't. Ɲininkali : Are you…?")
        ),
        listOf(
            t("En français « je mange » peut vouloir dire « I eat » (habitude) ou « I am eating » (maintenant). Si c'est maintenant : -ing !", "« je mange » = I eat (tuma bɛɛ) walima I am eating (sisan)."),
            t("Certains verbes ne se mettent pas en -ing : know, like, love, want, need. On dit « I know » (✗ I am knowing).", "know, like, love, want, need : -ing tɛ.")
        ),
        listOf(
            w("now", "maintenant", "sisan"), w("at the moment", "en ce moment"), w("eating", "en train de manger"),
            w("drinking", "en train de boire"), w("working", "en train de travailler"), w("reading", "en train de lire"),
            w("writing", "en train d'écrire"), w("running", "en train de courir"), w("sleeping", "en train de dormir"), w("cooking", "en train de cuisiner")
        ),
        listOf(
            w("I am cooking rice now.", "Je cuisine du riz en ce moment.", "N bɛ malo dilan sisan."),
            w("She is reading a book.", "Elle lit un livre.", "A bɛ gafe kalan."),
            w("They are not working today.", "Ils ne travaillent pas aujourd'hui.", "U tɛ baara kɛ bi."),
            w("Are you sleeping?", "Tu dors ?", "I bɛ sunɔgɔ wa?"),
            w("What are you doing?", "Qu'est-ce que tu fais ?", "I bɛ mun kɛ?")
        ),
        listOf(
            l(0, "Hello Moussa! What are you doing?", "Bonjour Moussa ! Qu'est-ce que tu fais ?"),
            l(1, "I am working at the shop. And you?", "Je travaille à la boutique. Et toi ?"),
            l(0, "I am cooking rice with my mother.", "Je cuisine du riz avec ma mère."),
            l(1, "Is your brother helping you?", "Ton frère t'aide ?"),
            l(0, "No, he is sleeping!", "Non, il dort !"),
            l(1, "Haha! Call me later.", "Haha ! Appelle-moi plus tard.")
        ),
        listOf(
            q("She ___ rice now.", listOf("is cooking", "cooks", "cook"), 0, "Maintenant → is + -ing."),
            q("They ___ working today. (non)", listOf("isn't", "aren't", "don't"), 1, "They → aren't + -ing."),
            q("run + ing =", listOf("runing", "running", "runeing"), 1, "On double le n."),
            q("Quel verbe ne prend pas -ing ?", listOf("know", "work", "play"), 0, "Know est un verbe d'état.")
        )
    )

private fun en14() =
    Chapter(
        "🔮", "Le futur (will / going to)", "Futur (will / going to)",
        "Pour parler de demain, on utilise « will » (décision, promesse) et « going to » (plan déjà prévu).",
        "Ka kuma sini ko la : « will » (kuntilenna, i ye layidu) ani « going to » (plan).",
        listOf(
            t("will + verbe de base : I will help you. Forme courte : I'll. Négation : won't.", "will + verbe : I will help. Négation : won't."),
            t("am / is / are going to + verbe : I am going to visit my mother (c'est prévu).", "am / is / are going to + verbe."),
            t("Question : Will you come? Are you going to work?", "Will you come? Are you going to work?")
        ),
        listOf(
            t("Pas de terminaison de futur : « she will go » (jamais de s après will). Un seul mot « will » pour toutes les personnes.", "will kɔ : s tɛ. will bɛ kelen bɛɛ ye."),
            t("Après if / when on met le PRÉSENT : « If it rains, I will stay home » (✗ if it will rain).", "if / when kɔ : présent. « If it rains, I will stay home. »")
        ),
        listOf(
            w("tomorrow", "demain", "sini"), w("next week", "la semaine prochaine", "dɔgɔkun nata"), w("tonight", "ce soir", "bi su"),
            w("soon", "bientôt", "sɔɔni"), w("will", "marque du futur"), w("won't", "ne … pas (futur)"),
            w("going to", "prévoir de"), w("maybe", "peut-être", "a bɛ se ka kɛ"), w("plan", "projet"), w("promise", "promettre", "layidu")
        ),
        listOf(
            w("I will call you tomorrow.", "Je t'appellerai demain.", "N bɛna i wele sini."),
            w("She is going to visit her mother.", "Elle va rendre visite à sa mère.", "A bɛna taa a ba lajɛ."),
            w("It won't rain today.", "Il ne pleuvra pas aujourd'hui.", "Sanji tɛna na bi."),
            w("Will you come to the market?", "Tu viendras au marché ?", "I bɛna na sugu la wa?"),
            w("If it rains, I will stay home.", "S'il pleut, je resterai à la maison.", "Ni sanji na, n bɛna to so.")
        ),
        listOf(
            l(0, "What are you going to do tomorrow?", "Qu'est-ce que tu vas faire demain ?"),
            l(1, "I am going to work in the morning.", "Je vais travailler le matin."),
            l(0, "Will you come to the party tonight?", "Tu viendras à la fête ce soir ?"),
            l(1, "Maybe. I will call you later.", "Peut-être. Je t'appellerai plus tard."),
            l(0, "OK. If you come, I will cook rice.", "D'accord. Si tu viens, je cuisinerai du riz.")
        ),
        listOf(
            q("I ___ help you. (promesse)", listOf("will", "am", "does"), 0, "Promesse → will."),
            q("I ___ visit my mother next week. (plan)", listOf("am going to", "will to", "going"), 0, "Plan → am going to."),
            q("She ___ come. (non)", listOf("willn't", "won't", "don't"), 1, "will not = won't."),
            q("If it rains, I ___ stay home.", listOf("will", "would", "am"), 0, "If + présent, will + verbe.")
        )
    )

private fun en15() =
    Chapter(
        "🍽️", "Au restaurant et la nourriture", "Dumuni so (restaurant)",
        "Tu apprends à lire un menu, commander, demander l'addition et parler de ce que tu aimes manger.",
        "I bɛna kalan ka dumuni ɲini, ka sɔngɔ ɲininka ani ka fɔ i b'a fɛ min dun.",
        listOf(
            t("Commander poliment : « I'd like… » / « Can I have…? ». Proposer : « Would you like…? »", "I'd like… / Can I have…? / Would you like…?"),
            t("some (phrases positives) / any (négation, question) : « I have some rice. I don't have any water. Do you have any bread? »", "some / any : I have some rice. I don't have any water."),
            t("Compter : a bottle of water, a plate of rice, a cup of tea.", "a bottle of water, a plate of rice, a cup of tea.")
        ),
        listOf(
            t("« Je voudrais » = « I'd like » (poli). « I want » est trop direct, comme « Je veux » en français.", "« Je voudrais » = I'd like. « I want » ka teli kojugu."),
            t("« L'addition » = « the bill » (UK) ou « the check » (US). On demande : « Can I have the bill, please? »", "the bill = addition.")
        ),
        listOf(
            w("menu", "la carte"), w("order", "commander", "ka ɲini"), w("waiter", "serveur"), w("bill", "l'addition"),
            w("soup", "soupe"), w("chicken", "poulet", "kɔnɔ"), w("vegetables", "légumes"), w("fruit", "fruit", "yiri den"),
            w("tea", "thé", "ti"), w("delicious", "délicieux", "a dun ka di")
        ),
        listOf(
            w("Can I see the menu, please?", "Je peux voir la carte, s'il vous plaît ?", "N bɛ se ka menu filɛ wa?"),
            w("I'd like chicken and rice.", "Je voudrais du poulet et du riz.", "N b'a fɛ kɔnɔ ni malo."),
            w("Would you like some tea?", "Vous voulez du thé ?", "I b'a fɛ ti dɔ wa?"),
            w("The food is delicious.", "La nourriture est délicieuse.", "Dumuni ka di."),
            w("Can I have the bill, please?", "L'addition, s'il vous plaît ?", "N bɛ se ka sɔngɔ ɲini wa?")
        ),
        listOf(
            l(0, "Good evening! Here is the menu.", "Bonsoir ! Voici la carte."),
            l(1, "Thank you. I'd like chicken and rice, please.", "Merci. Je voudrais du poulet et du riz."),
            l(0, "Would you like something to drink?", "Vous voulez quelque chose à boire ?"),
            l(1, "Yes, a bottle of water, please.", "Oui, une bouteille d'eau."),
            l(0, "Here you are. Enjoy your meal!", "Voilà. Bon appétit !"),
            l(1, "Thank you. Can I have the bill, please?", "Merci. L'addition, s'il vous plaît ?")
        ),
        listOf(
            q("Poli pour commander :", listOf("I want rice.", "I'd like rice, please.", "Give me rice."), 1, "I'd like + please."),
            q("I don't have ___ money.", listOf("some", "any", "a"), 1, "Négation → any."),
            q("« L'addition » =", listOf("the menu", "the bill", "the waiter"), 1, "The bill."),
            q("Would you like ___ tea?", listOf("some", "an", "many"), 0, "Proposition → some.")
        )
    )

private fun en16() =
    Chapter(
        "🚌", "Directions et transport", "Sira ɲininka ani taama",
        "Tu apprends à demander ton chemin, comprendre les directions et acheter un billet.",
        "I bɛna kalan ka sira ɲininka, ka sira jira faamu ani ka biyɛ san.",
        listOf(
            t("L'impératif = le verbe de base, sans sujet : Turn left. Go straight. Stop here.", "Impératif = verbe de base : Turn left. Go straight."),
            t("Demander : Where is…? How do I get to…? How far is it?", "Where is…? How do I get to…? How far is it?"),
            t("Place : next to (à côté de), opposite (en face de), behind (derrière), in front of (devant), near (près de).", "next to, opposite, behind, in front of, near.")
        ),
        listOf(
            t("Pas de sujet à l'impératif : « Turn left » (✗ You turn left). « Please » rend la phrase plus polie.", "« Turn left » : sujet tɛ."),
            t("« C'est loin ? » = « Is it far? ». « C'est à 5 minutes à pied » = « It is five minutes on foot / walking ».", "Is it far? Five minutes walking.")
        ),
        listOf(
            w("left", "gauche", "numan"), w("right", "droite", "kinin"), w("straight", "tout droit"), w("near", "près"), w("far", "loin", "jan"),
            w("corner", "coin"), w("street", "rue"), w("bus station", "gare routière"), w("ticket", "billet"), w("turn", "tourner")
        ),
        listOf(
            w("Where is the bus station?", "Où est la gare routière ?", "Gare routière bɛ min?"),
            w("Turn left at the corner.", "Tourne à gauche au coin.", "I ka bɔ numan fɛ."),
            w("Go straight, then turn right.", "Va tout droit, puis tourne à droite.", "Taa ka kɔrɔ, o kɔ i ka bɔ kinin fɛ."),
            w("It is next to the market.", "C'est à côté du marché.", "A bɛ sugu kɛrɛfɛ."),
            w("How far is it?", "C'est loin ?", "A jan wa?")
        ),
        listOf(
            l(0, "Excuse me, where is the bus station?", "Excusez-moi, où est la gare routière ?"),
            l(1, "Go straight, then turn left at the corner.", "Allez tout droit, puis tournez à gauche au coin."),
            l(0, "Is it far?", "C'est loin ?"),
            l(1, "No, it is five minutes walking. It is next to the market.", "Non, c'est à cinq minutes à pied. C'est à côté du marché."),
            l(0, "Thank you very much!", "Merci beaucoup !"),
            l(1, "You are welcome.", "Je vous en prie.")
        ),
        listOf(
            q("« Tourne à droite » :", listOf("Turn right.", "You turn right.", "Turning right."), 0, "Impératif sans sujet."),
            q("« À côté de » :", listOf("opposite", "next to", "behind"), 1, "Next to."),
            q("How ___ is it?", listOf("far", "much", "many"), 0, "How far = quelle distance."),
            q("« Tout droit » :", listOf("straight", "left", "corner"), 0, "Straight.")
        )
    )

private fun en17() =
    Chapter(
        "🏥", "La santé et le corps", "Fari ani kɛnɛya",
        "Tu apprends les parties du corps et à dire où tu as mal, pour parler à un médecin ou à une pharmacie.",
        "I bɛna farikolo yɔrɔw tɔgɔ kalan ani ka fɔ i bɔrɔ bɛ i dimi min.",
        listOf(
            t("« I have a headache / stomachache / toothache » ou « My head hurts ».", "I have a headache. My head hurts."),
            t("Dire comment on se sent : I feel sick / tired / better. Conseil : You should rest and drink water.", "I feel sick / tired. You should rest."),
            t("Demander : What's the matter? Where does it hurt? How long?", "What's the matter? Where does it hurt?")
        ),
        listOf(
            t("« J'ai mal à la tête » = « I have a headache » ou « My head hurts » (✗ I have pain at the head).", "« J'ai mal à la tête » = I have a headache."),
            t("Les parties du corps prennent « my / your » : « My hand hurts » (pas « the hand »).", "my / your + partie du corps : My hand hurts.")
        ),
        listOf(
            w("head", "tête", "kun"), w("stomach", "ventre", "kɔnɔ"), w("arm", "bras", "bolo"), w("leg", "jambe", "sen"),
            w("eye", "œil", "ɲɛ"), w("tooth", "dent", "ɲin"), w("doctor", "médecin", "dɔgɔtɔrɔ"), w("medicine", "médicament", "furakɛ"),
            w("fever", "fièvre", "funteni"), w("sick", "malade", "banabagatɔ")
        ),
        listOf(
            w("I have a headache.", "J'ai mal à la tête.", "N kun bɛ n dimi."),
            w("My stomach hurts.", "J'ai mal au ventre.", "N kɔnɔ bɛ n dimi."),
            w("I feel sick and tired.", "Je me sens malade et fatigué.", "N bɛ n ma ka ɲi."),
            w("You should rest and drink water.", "Tu devrais te reposer et boire de l'eau.", "I ka kan ka lafiya ani ka ji min."),
            w("I need to see a doctor.", "J'ai besoin de voir un médecin.", "N ka kan ka dɔgɔtɔrɔ lajɛ.")
        ),
        listOf(
            l(0, "Good morning. What is the matter?", "Bonjour. Qu'est-ce qui ne va pas ?"),
            l(1, "I have a headache and a fever.", "J'ai mal à la tête et de la fièvre."),
            l(0, "How long do you feel sick?", "Depuis combien de temps vous sentez-vous malade ?"),
            l(1, "Since yesterday.", "Depuis hier."),
            l(0, "You should rest and drink a lot of water.", "Vous devriez vous reposer et boire beaucoup d'eau."),
            l(1, "Thank you, doctor.", "Merci, docteur.")
        ),
        listOf(
            q("« J'ai mal à la tête » :", listOf("I have a headache.", "I have pain head.", "I am headache."), 0, "I have a headache."),
            q("My stomach ___ .", listOf("hurt", "hurts", "hurting"), 1, "Stomach = 3e personne → hurts."),
            q("« Médicament » :", listOf("doctor", "medicine", "fever"), 1, "Medicine."),
            q("You ___ rest. (conseil)", listOf("should", "can't", "are"), 0, "Conseil → should.")
        )
    )

private fun en18() =
    Chapter(
        "💼", "Le travail et les métiers", "Baara ani baarakɛlaw",
        "Tu apprends à dire ton métier, parler de ton travail et répondre à un entretien simple.",
        "I bɛna kalan ka i ka baara fɔ ani ka jaabi ɲininkaliw ma baara ɲini la.",
        listOf(
            t("« I am a + métier » : l'article a / an est obligatoire. I am a teacher. She is an engineer.", "I am a + métier (a / an ka kan)."),
            t("« I work in / at… » : I work in a shop. I work at the market.", "I work in a shop. I work at the market."),
            t("Demander : What do you do? Where do you work? How long have you worked here?", "What do you do? Where do you work?")
        ),
        listOf(
            t("En français : « Je suis vendeur » (sans article). En anglais : « I am a seller » (avec a). Très courant comme faute !", "Faransikan na article tɛ. Angilɛkan na a / an ka kan."),
            t("« Je travaille dans un magasin » = « I work in a shop » (in) ; « au marché » = « at the market » (at).", "in a shop ; at the market.")
        ),
        listOf(
            w("job", "métier / emploi"), w("boss", "patron", "kuntigi"), w("salary", "salaire", "sara"), w("customer", "client", "sugulɛ"),
            w("shop", "boutique", "dukɛnɛ"), w("office", "bureau"), w("farmer", "cultivateur", "sɛnɛkɛla"), w("driver", "chauffeur", "mobili ɲɛmɔgɔ"),
            w("teacher", "enseignant", "karamɔgɔ"), w("meeting", "réunion")
        ),
        listOf(
            w("I am a teacher.", "Je suis enseignant.", "N ye karamɔgɔ ye."),
            w("What do you do?", "Quel est ton métier ?", "I ka baara ye mun ye?"),
            w("I work at the market.", "Je travaille au marché.", "N bɛ baara kɛ sugu la."),
            w("My boss is very kind.", "Mon patron est très gentil.", "N ka kuntigi ka ɲi kosɛbɛ."),
            w("I start at eight and finish at five.", "Je commence à huit heures et je finis à cinq heures.", "N bɛ daminɛ lɛrɛ segin ka ban lɛrɛ duuru.")
        ),
        listOf(
            l(0, "Good morning. What do you do?", "Bonjour. Quel est ton métier ?"),
            l(1, "I am a seller. I work at the market.", "Je suis vendeur. Je travaille au marché."),
            l(0, "How long have you worked there?", "Depuis combien de temps travailles-tu là ?"),
            l(1, "For three years. I like my job.", "Depuis trois ans. J'aime mon travail."),
            l(0, "What time do you start?", "À quelle heure commences-tu ?"),
            l(1, "I start at eight and finish at five.", "Je commence à huit heures et je finis à cinq heures.")
        ),
        listOf(
            q("« Je suis enseignant » :", listOf("I am teacher.", "I am a teacher.", "I a teacher."), 1, "L'article a est obligatoire."),
            q("I work ___ the market.", listOf("at", "to", "of"), 0, "At the market."),
            q("She is ___ engineer.", listOf("a", "an", "the"), 1, "Engineer commence par une voyelle → an."),
            q("« Patron » :", listOf("boss", "office", "salary"), 0, "Boss.")
        )
    )

private fun en19() =
    Chapter(
        "⚖️", "Comparer (bigger, more expensive, the best)", "Ka ɲɔgɔn suma",
        "Tu apprends à comparer deux choses (plus grand que…) et à dire « le plus… ».",
        "I bɛna kalan ka fɛn fila suma (plus grand que…) ani ka fɔ « le plus… ».",
        listOf(
            t("Adjectif court + -er than : big → bigger than, cheap → cheaper than. Superlatif : the biggest, the cheapest.", "adjectif court + -er than ; the + -est."),
            t("Adjectif long : more … than / the most … : more expensive than, the most beautiful.", "adjectif long : more … than ; the most …"),
            t("Irréguliers : good → better → the best ; bad → worse → the worst.", "good → better → best ; bad → worse → worst.")
        ),
        listOf(
            t("« plus grand que » = « bigger THAN » (pas « that » ni « as »). « aussi grand que » = « as big as ».", "plus … que = -er THAN. aussi … que = as … as."),
            t("« more better » ✗ → « better » ✓. On ne met jamais more + -er.", "« more better » ✗ → « better ».")
        ),
        listOf(
            w("big / bigger / biggest", "grand / plus grand / le plus grand"), w("small / smaller", "petit / plus petit"),
            w("cheap / cheaper", "pas cher / moins cher"), w("expensive / more expensive", "cher / plus cher"),
            w("fast / faster", "rapide / plus rapide"), w("good / better / best", "bon / meilleur / le meilleur"),
            w("bad / worse / worst", "mauvais / pire / le pire"), w("than", "que (comparaison)"), w("as … as", "aussi … que")
        ),
        listOf(
            w("This rice is cheaper than that rice.", "Ce riz est moins cher que ce riz-là.", "Nin malo sɔngɔ ka dɔgɔ ka tɛmɛ o kan."),
            w("My house is bigger than yours.", "Ma maison est plus grande que la tienne.", "N ka so ka bon ka tɛmɛ i ta kan."),
            w("This is the best fish in the market.", "C'est le meilleur poisson du marché.", "Nin ye jɛgɛ ɲuman bɛɛ ye sugu kɔnɔ."),
            w("Bamako is more expensive than Segou.", "Bamako est plus cher que Ségou.", "Bamako ka gɛlɛn ka tɛmɛ Segou kan."),
            w("He runs as fast as me.", "Il court aussi vite que moi.", "A bɛ boli i n'a ka teli n ta ye.")
        ),
        listOf(
            l(0, "This fish is bigger than that one.", "Ce poisson est plus grand que celui-là."),
            l(1, "Yes, but it is more expensive.", "Oui, mais il est plus cher."),
            l(0, "Is it better too?", "Est-il meilleur aussi ?"),
            l(1, "Yes, it is the best fish in the market!", "Oui, c'est le meilleur poisson du marché !"),
            l(0, "OK, I will take it.", "D'accord, je le prends.")
        ),
        listOf(
            q("This house is ___ than that one. (big)", listOf("more big", "bigger", "biggest"), 1, "Adjectif court : -er."),
            q("This car is ___ than mine. (expensive)", listOf("expensiver", "more expensive", "most expensive"), 1, "Adjectif long : more."),
            q("good → better → ___", listOf("goodest", "the best", "the most good"), 1, "The best."),
            q("Correct :", listOf("more better", "better", "gooder"), 1, "Better suffit.")
        )
    )

private fun en20() =
    Chapter(
        "📍", "Prépositions : in, on, at", "In, on, at",
        "« À », « dans », « sur », « en » : en anglais ce sont des petits mots différents selon le lieu et le temps.",
        "« À », « dans », « sur » : angilɛkan na u ye kuma fitinin caman ye.",
        listOf(
            t("IN : dans un espace, un pays, un mois, une année (in Mali, in January, in 2026, in the morning).", "IN : espace, pays, kalo, san."),
            t("ON : sur une surface, un jour, une date (on the table, on Monday, on 5th May).", "ON : surface, don, date."),
            t("AT : un point précis, une heure, un endroit (at home, at 8 o'clock, at the market, at school).", "AT : point précis, lɛrɛ.")
        ),
        listOf(
            t("« À » en français peut être at, to ou in : « Je suis à la maison » = at home ; « Je vais à Bamako » = to Bamako ; « J'habite à Bamako » = in Bamako.", "« à » = at / to / in."),
            t("« At night » mais « in the morning / in the afternoon / in the evening ». « On Monday morning ».", "at night ; in the morning.")
        ),
        listOf(
            w("in", "dans / en"), w("on", "sur / le (jour)"), w("at", "à (point précis)"), w("to", "vers / à (direction)"),
            w("from", "de (origine)"), w("with", "avec", "ni"), w("without", "sans"), w("between", "entre"), w("under", "sous"), w("above", "au-dessus")
        ),
        listOf(
            w("I live in Bamako.", "J'habite à Bamako.", "N sigilen bɛ Bamako."),
            w("The book is on the table.", "Le livre est sur la table.", "Gafe bɛ tabali kan."),
            w("I am at home.", "Je suis à la maison.", "N bɛ so."),
            w("We meet at eight o'clock on Monday.", "On se retrouve lundi à huit heures.", "An bɛna ɲɔgɔn ye lundi lɛrɛ segin."),
            w("I go to school in the morning.", "Je vais à l'école le matin.", "N bɛ taa kalanso la sɔgɔma.")
        ),
        listOf(
            l(0, "Where do you live?", "Tu habites où ?"),
            l(1, "I live in Bamako, in a small house.", "J'habite à Bamako, dans une petite maison."),
            l(0, "Where are you now?", "Tu es où maintenant ?"),
            l(1, "I am at the market. Let's meet at five o'clock.", "Je suis au marché. Retrouvons-nous à cinq heures."),
            l(0, "OK. See you on Friday!", "D'accord. À vendredi !")
        ),
        listOf(
            q("I live ___ Mali.", listOf("in", "on", "at"), 0, "Pays → in."),
            q("See you ___ Monday.", listOf("in", "on", "at"), 1, "Jour → on."),
            q("The meeting is ___ 8 o'clock.", listOf("on", "in", "at"), 2, "Heure → at."),
            q("I am ___ home.", listOf("at", "in", "to"), 0, "At home.")
        )
    )

private fun en21() =
    Chapter(
        "🕰️", "Le present perfect (have / has + participe)", "Present perfect",
        "Le present perfect relie le passé au présent. On l'utilise pour parler d'une expérience (I have visited Mali), d'un résultat visible maintenant (I have lost my phone) et d'une durée qui continue jusqu'à aujourd'hui (I have lived here for five years). C'est un des temps les plus importants pour parler comme un anglophone.",
        "Present perfect bɛ fɛn tɛmɛnen ni sisan fara ɲɔgɔn kan : « I have lived here for five years » (n sigilen bɛ yan hali bi).",
        listOf(
            t("Formation : have / has + participe passé. I have eaten, she has gone, they have finished. Participe régulier : -ed (worked, visited). Irrégulier : done, seen, been, gone, eaten, written, taken…", "have / has + participe passé : I have eaten, she has gone."),
            t("Négation : haven't / hasn't + participe (I haven't finished). Question : Have you …? Has she …? Réponse courte : Yes, I have. / No, she hasn't.", "Banni : haven't / hasn't. Ɲininkali : Have you…? Has she…?"),
            t("Mots du present perfect : ever (déjà, en question), never (jamais), already (déjà), yet (pas encore / déjà en question), just (venir de), recently (récemment). Ex. : Have you ever eaten mango? I have never seen snow.", "ever, never, already, yet, just, recently."),
            t("for + durée (for five years), since + point de départ (since 2020, since Monday). I have worked here for three years = I have worked here since 2023.", "for = durée ; since = point de départ."),
            t("gone ≠ been : « She has gone to Bamako » (elle y est encore) ; « She has been to Bamako » (elle y est allée et elle est revenue).", "has gone = a taara ka to yen ; has been = a taara ka segin.")
        ),
        listOf(
            t("Le français dit « j'ai mangé » pour tout. L'anglais choisit : si on donne le MOMENT (yesterday, in 2020, last week) → passé simple (I ate yesterday). Sans moment précis → present perfect (I have eaten).", "Moment fɔra : passé simple. Moment ma fɔ : present perfect."),
            t("« J'habite ici depuis cinq ans » (présent en français) = « I have lived here for five years » (present perfect en anglais). ✗ « I live here since five years ».", "« depuis » : present perfect + for / since."),
            t("✗ « I have seen him yesterday » → ✓ « I saw him yesterday ». Avec yesterday, last week, ago, in 2020 : jamais de present perfect.", "yesterday / ago : passé simple dɔrɔn.")
        ),
        listOf(
            w("ever", "déjà (dans une question)"), w("never", "jamais", "abada"), w("already", "déjà"), w("yet", "encore / pas encore"),
            w("just", "venir de"), w("recently", "récemment"), w("for", "pendant / depuis (durée)"), w("since", "depuis (date de début)"),
            w("been", "été (participe de be)"), w("gone", "parti (participe de go)", "taara"), w("done", "fait (participe de do)"), w("seen", "vu (participe de see)"),
            w("eaten", "mangé (participe de eat)"), w("written", "écrit (participe de write)"), w("lived", "habité"), w("visited", "visité")
        ),
        listOf(
            w("I have lived in Bamako for five years.", "J'habite à Bamako depuis cinq ans.", "N sigilen bɛ Bamako san duuru ye."),
            w("She has just arrived.", "Elle vient d'arriver.", "A kɛlɛ ka se."),
            w("Have you ever eaten mango?", "As-tu déjà mangé de la mangue ?", "I ye mangoro dun fɔlɔ wa?"),
            w("I have never seen snow.", "Je n'ai jamais vu de neige.", "N ma nɛgɛ ye abada."),
            w("We haven't finished yet.", "Nous n'avons pas encore fini.", "An ma ban folo."),
            w("He has worked here since 2020.", "Il travaille ici depuis 2020.", "A bɛ baara kɛ yan kabi 2020."),
            w("They have already left.", "Ils sont déjà partis.", "U taara kaban."),
            w("I have lost my phone.", "J'ai perdu mon téléphone.", "N ye n ka telefɔni dɔgɔ."),
            w("Has she been to Mali?", "Est-elle déjà allée au Mali ?", "A taara Mali wa?"),
            w("I have known him for ten years.", "Je le connais depuis dix ans.", "N b'a lɔn san tan ye.")
        ),
        listOf(
            l(0, "Have you ever worked in a shop?", "As-tu déjà travaillé dans une boutique ?"),
            l(1, "Yes, I have. I have worked at the market for three years.", "Oui. Je travaille au marché depuis trois ans."),
            l(0, "Have you ever sold phones?", "As-tu déjà vendu des téléphones ?"),
            l(1, "No, I have never sold phones, but I have learned a lot.", "Non, jamais, mais j'ai beaucoup appris."),
            l(0, "Have you finished your work today?", "As-tu fini ton travail aujourd'hui ?"),
            l(1, "Not yet. I haven't counted the money.", "Pas encore. Je n'ai pas compté l'argent."),
            l(0, "Have you eaten?", "Tu as mangé ?"),
            l(1, "Yes, I have just eaten.", "Oui, je viens de manger."),
            l(0, "How long have you lived in Bamako?", "Depuis combien de temps habites-tu à Bamako ?"),
            l(1, "I have lived here since 2020.", "J'habite ici depuis 2020."),
            l(0, "Great! You have a lot of experience.", "Super ! Tu as beaucoup d'expérience."),
            l(1, "Thank you! I have always loved my job.", "Merci ! J'ai toujours aimé mon travail.")
        ),
        listOf(
            q("I ___ in Bamako for five years.", listOf("live", "have lived", "lived"), 1, "Durée jusqu'à maintenant → present perfect."),
            q("She ___ just arrived.", listOf("have", "has", "is"), 1, "She → has."),
            q("Have you ___ eaten mango?", listOf("ever", "since", "ago"), 0, "Ever = déjà (question)."),
            q("I have worked here ___ 2020.", listOf("for", "since", "from"), 1, "Since + date."),
            q("I have worked here ___ three years.", listOf("for", "since", "ago"), 0, "For + durée."),
            q("Yesterday I ___ him.", listOf("have seen", "saw", "see"), 1, "Avec yesterday : passé simple."),
            q("We haven't finished ___ .", listOf("yet", "already", "ever"), 0, "Négation : yet."),
            q("He has ___ to Mali. (il y est allé et il est revenu)", listOf("gone", "been", "went"), 1, "Been = aller-retour.")
        )
    )

private fun en22() =
    Chapter(
        "🔀", "Les phrases avec « if » (conditionnel)", "If (ni) : sariya fɔlɔ, filanan",
        "Les phrases avec « if » servent à parler de ce qui est possible, probable ou imaginaire. Il y a trois types principaux : le zéro (vérité générale), le premier (possible dans le futur) et le deuxième (imaginaire). Avec ces trois structures tu peux faire des promesses, donner des conseils et rêver.",
        "If (ni) bɛ kuma fɛn bɛ se ka kɛ ko la : tiɲɛ, sini, ani fɛn min tɛ kɛ.",
        listOf(
            t("Zéro : if + présent, présent (vérité). If you heat water, it boils. If I am tired, I sleep.", "Zéro : if + présent, présent."),
            t("Premier : if + présent, will + verbe (possible demain). If it rains, I will stay home. If I have time, I will call you.", "Premier : if + présent, will + verbe."),
            t("Deuxième : if + passé, would + verbe (imaginaire). If I had money, I would buy a car. If I were you, I would study every day.", "Deuxième : if + passé, would + verbe."),
            t("unless = if … not : Unless you hurry, you will be late (= If you don't hurry…). when = quand (c'est certain) ≠ if = si (c'est possible).", "unless = if not. when = quand."),
            t("could = pourrait / pouvait ; might = pourrait peut-être. I might go to the market if it doesn't rain.", "could, might = a bɛ se ka kɛ.")
        ),
        listOf(
            t("Après « if » on ne met JAMAIS will ni would : ✗ « If I will go » → ✓ « If I go ». Will / would sont dans l'autre partie de la phrase.", "if kɔ will / would tɛ."),
            t("« Si j'étais toi » = « If I were you » (on utilise were pour toutes les personnes dans ce cas). ✗ « If I would be you ».", "If I were you."),
            t("En français : si + imparfait → conditionnel (si j'avais, j'achèterais). En anglais : if + passé simple → would + verbe (if I had, I would buy).", "Faransikan ni angilɛkan bɛ ɲɔgɔn ɲɔ.")
        ),
        listOf(
            w("if", "si", "ni"), w("unless", "à moins que / si … ne … pas"), w("when", "quand (certain)", "tuma min"), w("would", "conditionnel (ferait, achèterait)"),
            w("could", "pourrait / pouvait"), w("might", "pourrait peut-être"), w("wish", "souhaiter / regretter"), w("probably", "probablement"),
            w("perhaps", "peut-être"), w("depends", "ça dépend"), w("chance", "chance / occasion"), w("free time", "temps libre"),
            w("rich", "riche", "nafolo"), w("win", "gagner"), w("travel", "voyager", "taama"), w("million", "million")
        ),
        listOf(
            w("If you heat water, it boils.", "Si on chauffe l'eau, elle bout.", "Ni i ye ji funteni, a bɛ fa."),
            w("If it rains, I will stay home.", "S'il pleut, je resterai à la maison.", "Ni sanji na, n bɛna to so."),
            w("If I have time, I will call you.", "Si j'ai le temps, je t'appellerai.", "Ni waati bɛ n fɛ, n bɛna i wele."),
            w("If I had money, I would buy a car.", "Si j'avais de l'argent, j'achèterais une voiture.", "Ni wari tun bɛ n fɛ, n tun bɛna mobili san."),
            w("If I were you, I would study every day.", "Si j'étais toi, j'étudierais tous les jours.", "Ni n tun ye i ye, n tun bɛna kalan don o don."),
            w("I would help you if I could.", "Je t'aiderais si je pouvais.", "N tun bɛna i dɛmɛ ni n tun bɛ se."),
            w("Unless you hurry, you will be late.", "Si tu ne te dépêches pas, tu seras en retard.", "Ni i ma teliya, i bɛna se kɔ."),
            w("What would you do if you won a million?", "Que ferais-tu si tu gagnais un million ?", "I tun bɛna mun kɛ ni i ye miliyɔn sɔrɔ?"),
            w("If she comes, tell her to call me.", "Si elle vient, dis-lui de m'appeler.", "Ni a nana, a fɔ a ye a ka n wele."),
            w("I might go to the market if it doesn't rain.", "J'irai peut-être au marché s'il ne pleut pas.", "A bɛ se ka kɛ n bɛ taa sugu la ni sanji ma na.")
        ),
        listOf(
            l(0, "What would you do if you won a million?", "Que ferais-tu si tu gagnais un million ?"),
            l(1, "If I won a million, I would build a house.", "Si je gagnais un million, je construirais une maison."),
            l(0, "And then?", "Et ensuite ?"),
            l(1, "I would travel and visit my family.", "Je voyagerais et je rendrais visite à ma famille."),
            l(0, "If I had a million, I would buy a big shop.", "Si j'avais un million, j'achèterais une grande boutique."),
            l(1, "That is a good idea. What will you do tomorrow?", "C'est une bonne idée. Que feras-tu demain ?"),
            l(0, "If it doesn't rain, I will go to the market.", "S'il ne pleut pas, j'irai au marché."),
            l(1, "And if it rains?", "Et s'il pleut ?"),
            l(0, "If it rains, I will stay home and study English.", "S'il pleut, je resterai à la maison pour étudier l'anglais."),
            l(1, "If I were you, I would study every day.", "Si j'étais toi, j'étudierais tous les jours."),
            l(0, "You are right. Unless I practice, I will forget.", "Tu as raison. Si je ne pratique pas, j'oublierai."),
            l(1, "Exactly! Practice makes perfect.", "Exactement ! C'est en pratiquant qu'on progresse.")
        ),
        listOf(
            q("If it rains, I ___ stay home.", listOf("will", "would", "am"), 0, "Premier type : will."),
            q("If I ___ money, I would buy a car.", listOf("have", "had", "will have"), 1, "Deuxième type : passé après if."),
            q("If I ___ you, I would study.", listOf("am", "was", "were"), 2, "If I were you."),
            q("✗ ou ✓ ? « If I will go, I will call you. »", listOf("✓ correct", "✗ If I go", "✗ If I would go"), 1, "Après if : présent (if I go)."),
            q("Unless you hurry = ", listOf("If you hurry", "If you don't hurry", "When you hurry"), 1, "Unless = if not."),
            q("If you heat water, it ___.", listOf("boils", "will boiled", "boiling"), 0, "Zéro : présent."),
            q("I ___ help you if I could.", listOf("will", "would", "am"), 1, "Imaginaire : would."),
            q("« Peut-être » (possible) :", listOf("might", "must", "should"), 0, "Might = peut-être.")
        )
    )

private fun en23() =
    Chapter(
        "🏠", "La maison, les vêtements et les couleurs", "So, finiw ani ɲɛw",
        "Un grand chapitre de vocabulaire pour parler de la maison, des vêtements, des couleurs et des objets de tous les jours. Tu apprends aussi « there is / there are », « this / that / these / those » et à acheter des vêtements.",
        "Kuma caman so, fini, ɲɛ ani fɛnw kan. I bɛna « there is / there are » ani « this / that » fana kalan.",
        listOf(
            t("Couleur avant le nom, jamais accordée : a red shirt, two red shirts (✗ reds). Pour dire « il y a » : there is + singulier (There is a table), there are + pluriel (There are two chairs).", "Couleur sigi nɔ ɲɛ : a red shirt. There is / there are."),
            t("this / that / these / those : this (ici, singulier), that (là-bas, singulier), these (ici, pluriel), those (là-bas, pluriel). This shirt is cheap. Those shoes are expensive.", "this, that, these, those."),
            t("Vêtements : wear = porter (I am wearing a blue shirt), put on = mettre, try on = essayer. Taille : size. What size are you? It is too big / too small.", "wear, put on, try on, size."),
            t("Acheter : Can I try this on? Do you have a bigger size? How much is it? It fits me. (= Ça me va.)", "Can I try this on? Do you have a bigger size?")
        ),
        listOf(
            t("« Il y a » = there is / there are (✗ « it has » ou « he has »). « Il y a un livre sur la table » = There is a book on the table.", "« il y a » = there is / there are."),
            t("En français l'adjectif de couleur s'accorde parfois (des robes rouges). En anglais il ne change JAMAIS et il va avant le nom : a red dress, two red dresses.", "Couleur tɛ yɛlɛma : two red dresses."),
            t("« Porter » peut être I wear (habitude : I wear a hat every day) ou I am wearing (maintenant : I am wearing a hat today).", "I wear = tuma bɛɛ ; I am wearing = sisan.")
        ),
        listOf(
            w("house", "maison", "so"), w("room", "pièce", "bon"), w("kitchen", "cuisine", "dumunikɛ so"), w("bedroom", "chambre", "sunɔgɔ so"),
            w("door", "porte", "da"), w("window", "fenêtre"), w("bed", "lit", "dilan"), w("shirt", "chemise", "fini"),
            w("trousers", "pantalon"), w("dress", "robe"), w("shoes", "chaussures", "sɛnɛ fini"), w("hat", "chapeau"),
            w("red", "rouge", "bilen"), w("blue", "bleu"), w("green", "vert"), w("yellow", "jaune"),
            w("black", "noir", "fin"), w("white", "blanc", "jɛ"), w("brown", "marron"), w("orange", "orange"),
            w("size", "taille"), w("wear", "porter"), w("try on", "essayer (un vêtement)"), w("bag", "sac"),
            w("key", "clé"), w("light", "lumière / lampe"), w("clean", "propre"), w("dirty", "sale"),
            w("new", "neuf / nouveau", "kura"), w("old", "vieux", "kɔrɔ")
        ),
        listOf(
            w("There is a table in the room.", "Il y a une table dans la pièce.", "Tabali bɛ bon kɔnɔ."),
            w("There are two chairs near the door.", "Il y a deux chaises près de la porte.", "Chaisiw fila bɛ da kɛrɛfɛ."),
            w("I am wearing a blue shirt today.", "Je porte une chemise bleue aujourd'hui.", "N ye fini bilen don bi."),
            w("This dress is red and that dress is green.", "Cette robe est rouge et celle-là est verte.", "Nin robe ye bilen ye, o ye jɛ ye."),
            w("Can I try these shoes on?", "Je peux essayer ces chaussures ?", "N bɛ se ka sɛnɛ fini nin lajɛ wa?"),
            w("Do you have a bigger size?", "Vous avez une taille plus grande ?", "Bonya tɔ bɛ aw fɛ wa?"),
            w("It is too small for me.", "C'est trop petit pour moi.", "A ka dɔgɔ n ye."),
            w("The kitchen is clean but the bedroom is dirty.", "La cuisine est propre mais la chambre est sale.", "Dumunikɛ so ka ɲɛ nka sunɔgɔ so ka nɔgɔ."),
            w("My new bag is black and white.", "Mon nouveau sac est noir et blanc.", "N ka sac kura ye fin ni jɛ ye."),
            w("I lost my key. Where is the light?", "J'ai perdu ma clé. Où est la lumière ?", "N ye n ka kilisi dɔgɔ. Yeelen bɛ min?")
        ),
        listOf(
            l(0, "Good morning! Can I help you?", "Bonjour ! Je peux vous aider ?"),
            l(1, "Yes, I am looking for a shirt.", "Oui, je cherche une chemise."),
            l(0, "What colour would you like?", "Quelle couleur voulez-vous ?"),
            l(1, "Blue, please. What size do you have?", "Bleue, s'il vous plaît. Quelles tailles avez-vous ?"),
            l(0, "We have small, medium and large. This one is medium.", "Nous avons petit, moyen et grand. Celle-ci est moyenne."),
            l(1, "Can I try it on?", "Je peux l'essayer ?"),
            l(0, "Of course. The changing room is next to the door.", "Bien sûr. La cabine est à côté de la porte."),
            l(1, "It is too small. Do you have a bigger size?", "C'est trop petit. Vous avez une taille plus grande ?"),
            l(0, "Yes, here is a large one.", "Oui, voici une grande taille."),
            l(1, "Perfect, it fits me. How much is it?", "Parfait, elle me va. C'est combien ?"),
            l(0, "It is five thousand francs.", "C'est cinq mille francs."),
            l(1, "OK, I will take it. Thank you!", "D'accord, je la prends. Merci !")
        ),
        listOf(
            q("There ___ two chairs.", listOf("is", "are", "has"), 1, "Pluriel → there are."),
            q("A ___ shirt (rouge)", listOf("red", "reds", "redd"), 0, "La couleur ne change pas."),
            q("« Essayer un vêtement » :", listOf("wear", "try on", "put off"), 1, "Try on."),
            q("___ shoes are expensive. (là-bas, pluriel)", listOf("This", "That", "Those"), 2, "Those = là-bas, pluriel."),
            q("« Il y a un livre sur la table » :", listOf("It has a book on the table.", "There is a book on the table.", "He is a book on the table."), 1, "There is."),
            q("I am ___ a hat today. (je porte maintenant)", listOf("wear", "wearing", "wears"), 1, "Maintenant → -ing."),
            q("« Propre » :", listOf("clean", "dirty", "new"), 0, "Clean = propre."),
            q("Two ___ dresses.", listOf("greens", "green", "greenes"), 1, "Pas de s sur la couleur.")
        )
    )

private fun en24() =
    Chapter(
        "🎤", "Parler en public en anglais", "Kuma jama ɲɛ angilɛkan na",
        "Un chapitre pour l'objectif « me présenter devant un public et parler anglais ». Tu apprends la structure d'un petit discours, les phrases clés, les mots de liaison et comment répondre aux questions. Avec ce chapitre, tu peux préparer un discours de 2 minutes.",
        "Nin chapitre bɛ i dɛmɛ ka kuma jama ɲɛ angilɛkan na : discours kuncɛ, kuma fɔlɔw, ani ka jaabi ɲininkaliw ma.",
        listOf(
            t("Structure d'un discours : 1) saluer (Good morning, everyone), 2) se présenter (My name is…), 3) annoncer le sujet (Today I am going to talk about…), 4) 2 ou 3 idées (Firstly, secondly, finally), 5) conclure (In conclusion…), 6) remercier (Thank you for listening).", "6 pas : fo, i yɛrɛ jira, ko fɔ, ideew, kuncɛ, barika."),
            t("Mots de liaison : firstly / secondly / finally (d'abord, ensuite, enfin) ; for example (par exemple) ; because (parce que) ; however (cependant) ; so (donc) ; in conclusion (pour conclure).", "firstly, secondly, finally, for example, because, however, so."),
            t("Pour gagner du temps ou vérifier : Let me explain. As you know… Can you hear me at the back? Could you repeat the question, please? That is a good question.", "Let me explain. Could you repeat the question?"),
            t("Conseils : parle lentement, fais des pauses, regarde le public, utilise des phrases courtes, répète deux fois les mots difficiles, entraîne-toi à voix haute devant un miroir.", "Kuma ka ɲɛ, i lafiya, jama filɛ, ni kuma surun.")
        ),
        listOf(
            t("« Mesdames et messieurs » = « Ladies and gentlemen ». « Bonjour à tous » = « Good morning, everyone ». « Je vais vous parler de… » = « I am going to talk about… » (✗ « I will talk about of »).", "Ladies and gentlemen = Mesdames et messieurs."),
            t("« Merci de votre attention » = « Thank you for listening » ou « Thank you for your attention ». « Avez-vous des questions ? » = « Do you have any questions? »", "Thank you for listening."),
            t("Une présentation courte et claire vaut mieux qu'un long discours rempli de fautes. Utilise des phrases que tu maîtrises à 100 %.", "Kuma surun ka fisa ka tɛmɛ kuma jan fili caman na.")
        ),
        listOf(
            w("audience", "le public"), w("speech", "discours"), w("topic", "sujet"), w("welcome", "bienvenue / accueillir", "ni ce"),
            w("introduce", "présenter"), w("firstly", "d'abord"), w("secondly", "ensuite / deuxièmement"), w("finally", "enfin"),
            w("in conclusion", "pour conclure"), w("for example", "par exemple"), w("important", "important"), w("because", "parce que"),
            w("however", "cependant"), w("question", "question", "ɲininkali"), w("opinion", "opinion / avis"), w("ladies and gentlemen", "mesdames et messieurs")
        ),
        listOf(
            w("Good morning, ladies and gentlemen.", "Bonjour, mesdames et messieurs.", "I ni sɔgɔma, aw bɛɛ."),
            w("My name is Moussa and I am from Mali.", "Je m'appelle Moussa et je viens du Mali.", "N tɔgɔ ye Moussa ye, n bɔra Mali la."),
            w("Today I am going to talk about education.", "Aujourd'hui, je vais vous parler de l'éducation.", "Bi n bɛna kuma kalan kan."),
            w("Firstly, education is important because it opens doors.", "D'abord, l'éducation est importante car elle ouvre des portes.", "Folo kalan nafa ka bon."),
            w("Secondly, we need more books and more teachers.", "Ensuite, nous avons besoin de plus de livres et de professeurs.", "Filanan an ka kan ka gafew ni karamɔgɔw caya."),
            w("For example, in my village there is only one school.", "Par exemple, dans mon village il n'y a qu'une seule école.", "Misali la, n ka dugu la kalanso kelen dɔrɔn bɛ yen."),
            w("However, we can change this together.", "Cependant, nous pouvons changer cela ensemble.", "Nka an bɛ se ka o yɛlɛma ɲɔgɔn fɛ."),
            w("Finally, I would like to say thank you.", "Enfin, je voudrais dire merci.", "A laban na, n b'a fɛ ka barika da."),
            w("In conclusion, learning English helps us all.", "Pour conclure, apprendre l'anglais nous aide tous.", "A kuncɛ la, angilɛkan kalan bɛ an bɛɛ dɛmɛ."),
            w("Thank you for listening. Do you have any questions?", "Merci de m'avoir écouté. Avez-vous des questions ?", "I ni ce lamɛnni na. Ɲininkali bɛ aw fɛ wa?")
        ),
        listOf(
            l(0, "Ladies and gentlemen, please welcome Moussa.", "Mesdames et messieurs, accueillez Moussa."),
            l(1, "Good morning, everyone. My name is Moussa and I am from Mali.", "Bonjour à tous. Je m'appelle Moussa et je viens du Mali."),
            l(1, "Today I am going to talk about learning English.", "Aujourd'hui je vais parler de l'apprentissage de l'anglais."),
            l(1, "Firstly, English is important for work and travel.", "D'abord, l'anglais est important pour le travail et les voyages."),
            l(1, "Secondly, you can learn it with a phone and a little practice every day.", "Ensuite, on peut l'apprendre avec un téléphone et un peu de pratique chaque jour."),
            l(1, "For example, I study for twenty minutes every evening.", "Par exemple, j'étudie vingt minutes chaque soir."),
            l(1, "In conclusion, start today and never stop. Thank you for listening.", "Pour conclure, commencez aujourd'hui et ne vous arrêtez jamais. Merci de m'avoir écouté."),
            l(0, "Thank you, Moussa. Are there any questions?", "Merci, Moussa. Y a-t-il des questions ?"),
            l(1, "Could you repeat the question, please?", "Pouvez-vous répéter la question, s'il vous plaît ?"),
            l(0, "How long did it take you to learn?", "Combien de temps as-tu mis pour apprendre ?"),
            l(1, "That is a good question. I have studied for six months.", "C'est une bonne question. J'étudie depuis six mois."),
            l(0, "Thank you very much!", "Merci beaucoup !")
        ),
        listOf(
            q("Début d'un discours :", listOf("Good morning, everyone.", "Hey you!", "Bye!"), 0, "On commence par saluer."),
            q("« Ensuite » :", listOf("Secondly", "In conclusion", "However"), 0, "Firstly, secondly, finally."),
            q("« Pour conclure » :", listOf("For example", "In conclusion", "Because"), 1, "In conclusion."),
            q("« Mesdames et messieurs » :", listOf("Ladies and gentlemen", "Dear friends only", "Boys and girls"), 0, "Ladies and gentlemen."),
            q("« Je vais vous parler de… » :", listOf("I will talk about of", "I am going to talk about", "I talk about of"), 1, "I am going to talk about…"),
            q("Pour faire répéter une question :", listOf("Repeat!", "Could you repeat the question, please?", "What?"), 1, "Could you … please?"),
            q("« Par exemple » :", listOf("for example", "however", "finally"), 0, "For example."),
            q("Fin d'un discours :", listOf("Thank you for listening.", "That's all, bye.", "I'm tired."), 0, "On remercie le public.")
        )
    )

private fun en25() =
    Chapter(
        "📚", "Les 33 verbes irréguliers essentiels", "Verbe irrégulier 33",
        "Les verbes irréguliers sont les plus utilisés en anglais. Dans ce grand chapitre tu apprends 33 verbes avec leurs trois formes : base, passé simple, participe passé. Touche chaque mot pour écouter. Fais les cartes de mots pour les mémoriser.",
        "Verbe irrégulier bɛ kuma caman na. Nin chapitre kɔnɔ i bɛna 33 kalan ni u forme saba ye.",
        listOf(
            t("Forme 1 = base (go), forme 2 = passé simple (went), forme 3 = participe passé (gone). Le passé simple sert avec yesterday, last week. Le participe sert avec have / has (present perfect) et à la voix passive.", "forme 1 base, forme 2 passé simple, forme 3 participe."),
            t("Groupe A, trois formes identiques : cut – cut – cut, put – put – put, read – read – read (prononcé [red] au passé).", "cut – cut – cut, put – put – put, read – read – read."),
            t("Groupe B, passé = participe : buy – bought – bought, bring – brought – brought, think – thought – thought, find – found – found, sell – sold – sold, tell – told – told, send – sent – sent, leave – left – left.", "buy – bought – bought, bring – brought – brought."),
            t("Groupe C, trois formes différentes : go – went – gone, see – saw – seen, eat – ate – eaten, write – wrote – written, speak – spoke – spoken, begin – began – begun, drink – drank – drunk, give – gave – given, take – took – taken.", "go – went – gone, see – saw – seen, eat – ate – eaten.")
        ),
        listOf(
            t("Fautes classiques : ✗ goed → went ; ✗ eated → ate ; ✗ buyed → bought ; ✗ I have went → I have gone ; ✗ I have saw → I have seen.", "✗ goed → went ; ✗ I have went → I have gone."),
            t("Après did / didn't et après will / can / must : toujours la forme 1 (base) : Did you go? ✓ (✗ Did you went?).", "did kɔ : forme 1 dɔrɔn."),
            t("Une astuce : apprends 5 verbes par jour avec les cartes de mots, puis écris une phrase avec chacun.", "Ɲɛnamaya la : verbe 5 kalan don o don.")
        ),
        listOf(
            w("be – was/were – been", "être"), w("have – had – had", "avoir", "sɔrɔ"), w("do – did – done", "faire", "kɛ"), w("go – went – gone", "aller", "taa"),
            w("come – came – come", "venir", "na"), w("see – saw – seen", "voir", "ye"), w("eat – ate – eaten", "manger", "dun"), w("drink – drank – drunk", "boire", "min"),
            w("give – gave – given", "donner", "di"), w("take – took – taken", "prendre", "ta"), w("make – made – made", "fabriquer / faire"), w("get – got – got", "obtenir / recevoir"),
            w("know – knew – known", "savoir / connaître", "lɔn"), w("think – thought – thought", "penser", "miiri"), w("buy – bought – bought", "acheter", "san"), w("bring – brought – brought", "apporter"),
            w("say – said – said", "dire", "fɔ"), w("tell – told – told", "dire à / raconter"), w("find – found – found", "trouver", "sɔrɔ"), w("leave – left – left", "partir / laisser"),
            w("meet – met – met", "rencontrer"), w("pay – paid – paid", "payer", "sara"), w("read – read – read", "lire", "kalan"), w("run – ran – run", "courir", "boli"),
            w("sell – sold – sold", "vendre", "feere"), w("send – sent – sent", "envoyer"), w("sit – sat – sat", "s'asseoir", "sigi"), w("sleep – slept – slept", "dormir", "sunɔgɔ"),
            w("speak – spoke – spoken", "parler", "kuma"), w("stand – stood – stood", "se tenir debout", "jɔ"), w("write – wrote – written", "écrire", "sɛbɛn"), w("begin – began – begun", "commencer", "daminɛ"),
            w("lose – lost – lost", "perdre", "dɔgɔ")
        ),
        listOf(
            w("Yesterday I went to the market and bought rice.", "Hier je suis allé au marché et j'ai acheté du riz.", "Kunu n taara sugu la ka malo san."),
            w("She has written a letter to her mother.", "Elle a écrit une lettre à sa mère.", "A ye bataki sɛbɛn a ba ye."),
            w("We saw a big fish and ate it for dinner.", "Nous avons vu un gros poisson et nous l'avons mangé au dîner.", "An ye jɛgɛ bon ye ka a dun su fɛ."),
            w("He has never spoken English in public.", "Il n'a jamais parlé anglais en public.", "A ma angilɛkan fɔ jama ɲɛ fɔlɔ."),
            w("I lost my keys and found them under the bed.", "J'ai perdu mes clés et je les ai retrouvées sous le lit.", "N ye n ka kiliw dɔgɔ ka u sɔrɔ dilan jukɔrɔ."),
            w("They sold all the bread and went home.", "Ils ont vendu tout le pain et sont rentrés.", "U ye buru bɛɛ feere ka taa so."),
            w("Did you sleep well? I slept very well.", "Tu as bien dormi ? J'ai très bien dormi.", "I ye sunɔgɔ ɲuman kɛ wa? N ye a kɛ ka ɲɛ."),
            w("I have begun to learn irregular verbs.", "J'ai commencé à apprendre les verbes irréguliers.", "N ye verbe irrégulier kalan daminɛ."),
            w("She told me the truth and I paid the money.", "Elle m'a dit la vérité et j'ai payé l'argent.", "A ye tiɲɛ fɔ n ye ka wari sara."),
            w("Have you read this book? Yes, I read it last year.", "As-tu lu ce livre ? Oui, je l'ai lu l'an dernier.", "I ye nin gafe kalan wa? Awɔ, n ye a kalan san tɛmɛnen.")
        ),
        listOf(
            l(0, "What did you do yesterday?", "Qu'as-tu fait hier ?"),
            l(1, "I went to the market and bought some fish.", "Je suis allé au marché et j'ai acheté du poisson."),
            l(0, "Did you see Awa there?", "As-tu vu Awa là-bas ?"),
            l(1, "Yes, I saw her. She sold me rice.", "Oui, je l'ai vue. Elle m'a vendu du riz."),
            l(0, "Did you eat at the market?", "As-tu mangé au marché ?"),
            l(1, "No, I took the food home and ate with my family.", "Non, j'ai pris la nourriture à la maison et j'ai mangé avec ma famille."),
            l(0, "Have you written your English homework?", "As-tu écrit tes devoirs d'anglais ?"),
            l(1, "Yes, I wrote ten sentences. I have done all my homework.", "Oui, j'ai écrit dix phrases. J'ai fait tous mes devoirs."),
            l(0, "Did you sleep late?", "Tu t'es couché tard ?"),
            l(1, "No, I slept early. I have always slept well.", "Non, je me suis couché tôt. J'ai toujours bien dormi."),
            l(0, "Great! You know a lot of verbs now.", "Super ! Tu connais beaucoup de verbes maintenant."),
            l(1, "Thank you. I have learned thirty-three!", "Merci. J'en ai appris trente-trois !")
        ),
        listOf(
            q("Past of « go » :", listOf("goed", "went", "gone"), 1, "go – went – gone."),
            q("Participle of « see » :", listOf("saw", "seen", "seed"), 1, "see – saw – seen."),
            q("I have ___ my homework.", listOf("did", "done", "do"), 1, "Have + participe : done."),
            q("Did you ___ to the market?", listOf("went", "go", "gone"), 1, "Après did : forme 1."),
            q("Past of « buy » :", listOf("buyed", "bought", "boughten"), 1, "buy – bought – bought."),
            q("Which verb has 3 identical forms?", listOf("cut", "go", "eat"), 0, "cut – cut – cut."),
            q("She has ___ a letter. (write)", listOf("wrote", "written", "writed"), 1, "Participe : written."),
            q("Past of « eat » :", listOf("eated", "ate", "eaten"), 1, "eat – ate – eaten.")
        )
    )

private fun en26() =
    Chapter(
        "📞", "Au téléphone, à l'hôtel et en voyage", "Telefɔni, otɛli ani taama",
        "Un grand chapitre pour téléphoner, réserver une chambre, s'enregistrer à l'hôtel, parler au taxi et à l'aéroport. Tu apprends les phrases polies avec « could » et « would », les formules du téléphone et les mots du voyage.",
        "Nin chapitre bɛ i dɛmɛ ka telefɔni kɛ, ka so ɲini otɛli la, ka taxi ni avion kuma.",
        listOf(
            t("Au téléphone : Hello, this is Moussa. / Can I speak to Mr Traoré, please? / Speaking. (C'est moi.) / Hold on, please. (Ne quittez pas.) / I'll call you back. / Could you repeat that, please?", "Can I speak to…? Speaking. Hold on, please."),
            t("Épeler un nom : Could you spell your name, please? M-O-U-S-S-A. Les lettres : A [ei], E [i], I [aï], U [you], G [dji], J [djei].", "Could you spell your name?"),
            t("Réserver / s'enregistrer : I'd like to book a room for two nights. Do you have any rooms available? I have a reservation under the name of… What time is check-out?", "I'd like to book a room."),
            t("Politesse : could / would sont plus polis que can / will. Could you help me? Would you like some water? Would you mind opening the window?", "Could you…? Would you…? ka tɛmɛ can / will kan.")
        ),
        listOf(
            t("« Allô ? » = « Hello? ». « Qui est à l'appareil ? » = « Who is calling, please? ». « Ne quittez pas » = « Hold on, please ». « Je vous passe Monsieur Diallo » = « I'll put you through to Mr Diallo ».", "Hold on, please = ɲɛ i ka to."),
            t("« Je voudrais une chambre » = « I'd like a room » (✗ « I want a room », trop direct). « Une chambre pour deux personnes » = « a double room » ; « pour une personne » = « a single room ».", "I'd like a room (✗ I want)."),
            t("« Je suis en retard » = « I am late ». « Mon vol » = « my flight ». « Mes bagages » = « my luggage » (jamais de s : ✗ luggages).", "luggage : s tɛ.")
        ),
        listOf(
            w("call", "appeler / appel", "wele"), w("hang up", "raccrocher"), w("message", "message", "cakɛda"), w("number", "numéro"),
            w("book", "réserver"), w("reservation", "réservation"), w("room", "chambre"), w("key", "clé"),
            w("passport", "passeport"), w("taxi", "taxi"), w("airport", "aéroport"), w("luggage", "bagages"),
            w("check in", "s'enregistrer"), w("check out", "libérer la chambre / partir"), w("available", "disponible"), w("wait", "attendre", "kɔrɔ")
        ),
        listOf(
            w("Hello, this is Moussa. Can I speak to Mr Traoré?", "Allô, c'est Moussa. Puis-je parler à M. Traoré ?", "Allô, ne ye Moussa ye. N bɛ se ka kuma ni Traoré ye wa?"),
            w("Hold on, please. I'll put you through.", "Ne quittez pas. Je vous le passe.", "I ka to dɔɔnin. N bɛ i ɲɛfɔ a ye."),
            w("Could you repeat that, please?", "Pouvez-vous répéter, s'il vous plaît ?", "I bɛ se ka segin ka a fɔ wa?"),
            w("Could you spell your name, please?", "Pouvez-vous épeler votre nom, s'il vous plaît ?", "I bɛ se ka i tɔgɔ sɛbɛn lɛtɛrɛ la wa?"),
            w("I'd like to book a room for two nights.", "Je voudrais réserver une chambre pour deux nuits.", "N b'a fɛ ka so ɲini su fila kama."),
            w("Do you have any rooms available?", "Avez-vous des chambres disponibles ?", "So bɛ aw fɛ wa?"),
            w("I have a reservation under the name of Moussa.", "J'ai une réservation au nom de Moussa.", "N ye so ɲini ka Moussa tɔgɔ da a la."),
            w("What time is check-out?", "À quelle heure faut-il libérer la chambre ?", "N ka kan ka bɔ so la lɛrɛ jumɛn?"),
            w("To the airport, please. I have two bags.", "À l'aéroport, s'il vous plaît. J'ai deux sacs.", "Avion yɔrɔ la, s'il vous plaît."),
            w("My flight leaves at ten o'clock.", "Mon vol part à dix heures.", "N ka avion bɛ bɔ lɛrɛ tan na.")
        ),
        listOf(
            l(0, "Good evening, Grand Hotel. How can I help you?", "Bonsoir, Grand Hôtel. Comment puis-je vous aider ?"),
            l(1, "Good evening. I'd like to book a room, please.", "Bonsoir. Je voudrais réserver une chambre, s'il vous plaît."),
            l(0, "Certainly. For how many nights?", "Bien sûr. Pour combien de nuits ?"),
            l(1, "Two nights, from Friday. Do you have any rooms available?", "Deux nuits, à partir de vendredi. Avez-vous des chambres disponibles ?"),
            l(0, "Yes, we have a single room and a double room.", "Oui, nous avons une chambre simple et une double."),
            l(1, "A single room, please. How much is it?", "Une chambre simple, s'il vous plaît. C'est combien ?"),
            l(0, "It is twenty thousand francs per night.", "C'est vingt mille francs la nuit."),
            l(1, "That is fine. Could you spell the name of the hotel?", "C'est bien. Pouvez-vous épeler le nom de l'hôtel ?"),
            l(0, "Of course. G-R-A-N-D. Can I have your name, please?", "Bien sûr. G-R-A-N-D. Puis-je avoir votre nom, s'il vous plaît ?"),
            l(1, "Moussa Traoré. M-O-U-S-S-A.", "Moussa Traoré. M-O-U-S-S-A."),
            l(0, "Thank you, Mr Traoré. Check-in is from two o'clock.", "Merci, M. Traoré. L'enregistrement est à partir de quatorze heures."),
            l(1, "Thank you very much. See you on Friday!", "Merci beaucoup. À vendredi !")
        ),
        listOf(
            q("« Ne quittez pas » :", listOf("Hold on, please.", "Go away.", "Hang up."), 0, "Hold on, please."),
            q("Poli pour réserver :", listOf("I want a room.", "I'd like to book a room.", "Give me a room."), 1, "I'd like to…"),
            q("« Bagages » :", listOf("luggages", "luggage", "a luggage"), 1, "Luggage ne prend pas de s."),
            q("Pour faire épeler :", listOf("Could you spell your name, please?", "Name!", "Say again name."), 0, "Could you spell…?"),
            q("« C'est moi » (au téléphone) :", listOf("Speaking.", "I am phone.", "Here me."), 0, "Speaking."),
            q("Single room =", listOf("chambre pour une personne", "chambre pour deux", "petite chambre sale"), 0, "Single = une personne."),
            q("« Je rappellerai » :", listOf("I'll call you back.", "I call back you.", "I back call."), 0, "I'll call you back."),
            q("« Libérer la chambre » :", listOf("check in", "check out", "book"), 1, "Check out.")
        )
    )

private fun en27() =
    Chapter(
        "⏮️", "Le passé continu et « used to »", "Passé continu ani « used to »",
        "Le passé continu dit ce qui était EN COURS à un moment du passé : « I was cooking at six o'clock ». Il sert aussi à décrire l'arrière-plan d'une histoire. Tu apprends aussi « used to » pour parler des habitudes du passé (j'avais l'habitude de…).",
        "Passé continu bɛ fɔ fɛn tun bɛ kɛ waati dɔ la : « I was cooking at six ». « Used to » bɛ fɔ fɛn tun bɛ kɛ tuma caman.",
        listOf(
            t("was / were + verbe en -ing : I was working, she was cooking, they were playing. Négation : wasn't / weren't. Question : Were you sleeping?", "was / were + -ing : I was working, they were playing."),
            t("Action en cours + action courte : When the phone rang, I was sleeping. I was walking home when I saw a snake. (when + passé simple, passé continu pour l'arrière-plan)", "When + passé simple ; passé continu = fɛn tun bɛ kɛ."),
            t("Deux actions en même temps : While I was working, she was cooking. (while = pendant que)", "While = pendant que."),
            t("used to + verbe = habitude ou état dans le passé qui n'existe plus : I used to live in Segou (j'habitais à Ségou avant). Négation : I didn't use to… Question : Did you use to…?", "used to + verbe : I used to live in Segou.")
        ),
        listOf(
            t("L'imparfait français (je cuisinais) se traduit par « I was cooking » (action en cours) OU « I used to cook » (habitude). Choisis selon le sens.", "Imparfait = was cooking walima used to cook."),
            t("✗ « I was go » → ✓ « I was going ». Le -ing est obligatoire après was / were.", "was / were kɔ -ing ka kan."),
            t("« Quand j'étais petit, je jouais au foot » = « When I was young, I used to play football ». Avec « used to », on ne met jamais -ed deux fois : ✗ « I used to played ».", "✗ I used to played → ✓ I used to play.")
        ),
        listOf(
            w("was", "étais / était"), w("were", "étions / étiez / étaient"), w("while", "pendant que"), w("when", "quand", "tuma min"),
            w("as", "alors que / comme"), w("suddenly", "soudain"), w("at that moment", "à ce moment-là"), w("all day", "toute la journée"),
            w("used to", "avoir l'habitude de (avant)"), w("last night", "hier soir"), w("then", "puis / alors"), w("during", "pendant"),
            w("after", "après", "kɔfɛ"), w("before", "avant", "folo"), w("cooking", "en train de cuisiner"), w("raining", "en train de pleuvoir")
        ),
        listOf(
            w("I was cooking rice at six o'clock.", "Je cuisinais du riz à dix-huit heures.", "N tun bɛ malo dilan lɛrɛ wɔɔrɔ."),
            w("When the phone rang, I was sleeping.", "Quand le téléphone a sonné, je dormais.", "Telefɔni kɔrɔra tuma min, n tun bɛ sunɔgɔ."),
            w("While I was working, she was studying.", "Pendant que je travaillais, elle étudiait.", "N tun bɛ baara kɛ tuma min, a tun bɛ kalan."),
            w("It was raining and we were waiting for the bus.", "Il pleuvait et nous attendions le bus.", "Sanji tun bɛ na, an tun bɛ bus kɔrɔ."),
            w("I wasn't listening. What were you saying?", "Je n'écoutais pas. Que disais-tu ?", "N tun tɛ lamɛn. I tun bɛ mun fɔ?"),
            w("I was walking home when I saw a snake.", "Je rentrais à pied quand j'ai vu un serpent.", "N tun bɛ taa so tuma min n ye sa ye."),
            w("I used to live in Segou.", "J'habitais à Ségou avant.", "N tun sigilen bɛ Segou."),
            w("We used to play football every evening.", "Nous jouions au foot chaque soir.", "An tun bɛ futiballu tulon su o su."),
            w("She didn't use to eat fish.", "Elle ne mangeait pas de poisson avant.", "A tun t'a jɛgɛ dun."),
            w("Did you use to walk to school?", "Tu allais à l'école à pied avant ?", "I tun bɛ taama ka taa kalanso la wa?")
        ),
        listOf(
            l(0, "What were you doing yesterday at six o'clock?", "Que faisais-tu hier à dix-huit heures ?"),
            l(1, "I was cooking rice. What about you?", "Je cuisinais du riz. Et toi ?"),
            l(0, "I was walking home when it started to rain.", "Je rentrais à pied quand il s'est mis à pleuvoir."),
            l(1, "Were you carrying an umbrella?", "Avais-tu un parapluie ?"),
            l(0, "No, I wasn't. I was wearing only a shirt!", "Non. Je ne portais qu'une chemise !"),
            l(1, "Poor you! Where did you use to live before?", "Le pauvre ! Où habitais-tu avant ?"),
            l(0, "I used to live in a small village near Segou.", "J'habitais dans un petit village près de Ségou."),
            l(1, "Did you use to go to school there?", "Tu allais à l'école là-bas ?"),
            l(0, "Yes, I used to walk five kilometres every day.", "Oui, je marchais cinq kilomètres chaque jour."),
            l(1, "That is far! I used to walk only one kilometre.", "C'est loin ! Moi je marchais seulement un kilomètre."),
            l(0, "Now we both take the bus.", "Maintenant nous prenons tous les deux le bus."),
            l(1, "Yes, life is easier now.", "Oui, la vie est plus facile maintenant.")
        ),
        listOf(
            q("I ___ sleeping when you called.", listOf("was", "were", "am"), 0, "I → was."),
            q("They ___ playing football.", listOf("was", "were", "is"), 1, "They → were."),
            q("___ I was cooking, she was studying.", listOf("While", "Because", "So"), 0, "While = pendant que."),
            q("I ___ to live in Segou. (avant)", listOf("use", "used", "using"), 1, "Used to + verbe."),
            q("✗ ou ✓ ? « I was go to school. »", listOf("✓ correct", "✗ I was going", "✗ I was went"), 1, "Was + -ing."),
            q("When the phone rang, I ___ .", listOf("was sleeping", "sleep", "sleeps"), 0, "Action en cours : passé continu."),
            q("Question : ___ you using the phone?", listOf("Was", "Were", "Did"), 1, "You → were."),
            q("Did you use to ___ ?", listOf("walked", "walk", "walking"), 1, "Did use to + base.")
        )
    )

private fun en28() =
    Chapter(
        "🧮", "Les quantités : much, many, a lot of, few, little", "Hakɛ : much, many, a lot of",
        "Pour dire « beaucoup », « un peu », « assez » ou « trop », l'anglais distingue ce qu'on peut compter (people, books) de ce qu'on ne peut pas compter (water, money, rice). Ce grand chapitre t'apprend à ne plus te tromper.",
        "Ka fɔ « caman », « dɔɔnin », « bɛ se » walima « ka kɛ caman », angilɛkan bɛ fɛn jatebaliw ni fɛn jatebaliw faranfasi.",
        listOf(
            t("Dénombrable (on compte, pluriel possible) : book / books, person / people, tomato / tomatoes. Indénombrable (pas de pluriel, pas de chiffre) : water, rice, money, time, information, advice, bread, luggage, news, furniture.", "Jatebaliw : water, rice, money, information, advice, bread, luggage."),
            t("many + dénombrable (many people), much + indénombrable (much water). Surtout en question et négation : How many books? How much money? I don't have much time. Dans une phrase affirmative on dit plutôt « a lot of ».", "many + countable ; much + uncountable ; a lot of = les deux."),
            t("a lot of / lots of marche pour les deux : a lot of people, a lot of water.", "a lot of = bɛɛ."),
            t("few / a few + dénombrable : few friends (presque pas), a few friends (quelques). little / a little + indénombrable : little money (presque pas), a little money (un peu).", "few / a few ; little / a little."),
            t("enough (assez), too much (trop, indénombrable), too many (trop, dénombrable) : There isn't enough rice. There are too many people. I have too much work.", "enough, too much, too many.")
        ),
        listOf(
            t("« Beaucoup de gens » = « many people » / « a lot of people » (✗ much people). « Beaucoup d'argent » = « a lot of money » (✗ many money).", "✗ much people ; ✗ many money."),
            t("« Un conseil » = « a piece of advice » ou « some advice » (✗ an advice, ✗ advices). « Des informations » = « some information » (✗ informations). « Des bagages » = « luggage » (✗ luggages).", "✗ advices, ✗ informations, ✗ luggages."),
            t("« Un peu de » = a little (indénombrable) / a few (dénombrable) : positif. « Peu de » = little / few : négatif (presque rien). Compare : I have a little money (j'en ai un peu) ≠ I have little money (j'en ai très peu).", "a little = positif ; little = négatif.")
        ),
        listOf(
            w("much", "beaucoup (indénombrable)"), w("many", "beaucoup (dénombrable)"), w("a lot of", "beaucoup de"), w("few", "peu (dénombrable)"),
            w("a few", "quelques"), w("little", "peu (indénombrable)"), w("a little", "un peu"), w("enough", "assez"),
            w("too much", "trop (indénombrable)"), w("too many", "trop (dénombrable)"), w("some", "du / des / quelques"), w("any", "aucun / du (négation, question)"),
            w("none", "aucun"), w("all", "tout / tous"), w("most", "la plupart"), w("several", "plusieurs")
        ),
        listOf(
            w("How much money do you have?", "Combien d'argent as-tu ?", "Wari joli bɛ i fɛ?"),
            w("How many brothers do you have?", "Combien de frères as-tu ?", "Balimakɛ joli bɛ i fɛ?"),
            w("I don't have much time.", "Je n'ai pas beaucoup de temps.", "Waati caman tɛ n fɛ."),
            w("There are a lot of people at the market.", "Il y a beaucoup de monde au marché.", "Mɔgɔ caman bɛ sugu la."),
            w("I have a few friends in Bamako.", "J'ai quelques amis à Bamako.", "Teri dɔw bɛ n fɛ Bamako."),
            w("We have little water in the village.", "Nous avons peu d'eau dans le village.", "Ji dɔɔnin bɛ an fɛ dugu kɔnɔ."),
            w("There isn't enough rice for everyone.", "Il n'y a pas assez de riz pour tout le monde.", "Malo ma bɛ se bɛɛ ma."),
            w("There are too many cars in the city.", "Il y a trop de voitures en ville.", "Mobili caman bɛ dugu kɔnɔ."),
            w("I have too much work today.", "J'ai trop de travail aujourd'hui.", "Baara ka ca n fɛ bi."),
            w("Can you give me some advice?", "Peux-tu me donner un conseil ?", "I bɛ se ka lafili di n ma wa?")
        ),
        listOf(
            l(0, "How much rice do we have?", "Combien de riz avons-nous ?"),
            l(1, "We have a little rice, but not enough for everyone.", "Nous avons un peu de riz, mais pas assez pour tout le monde."),
            l(0, "How many people are coming tonight?", "Combien de personnes viennent ce soir ?"),
            l(1, "A lot of people. At least twenty.", "Beaucoup de monde. Au moins vingt."),
            l(0, "That is too many! We have only a few plates.", "C'est trop ! Nous n'avons que quelques assiettes."),
            l(1, "Don't worry. We have a lot of time to prepare.", "Ne t'inquiète pas. Nous avons beaucoup de temps pour préparer."),
            l(0, "Do we have any water?", "Avons-nous de l'eau ?"),
            l(1, "Yes, we have some water, but very little juice.", "Oui, nous avons de l'eau, mais très peu de jus."),
            l(0, "I need some advice. How much money should I take?", "J'ai besoin d'un conseil. Combien d'argent dois-je prendre ?"),
            l(1, "Take a lot of money. Prices are high.", "Prends beaucoup d'argent. Les prix sont élevés."),
            l(0, "OK. Thanks for your information.", "D'accord. Merci pour ces informations."),
            l(1, "You are welcome!", "Je vous en prie !")
        ),
        listOf(
            q("How ___ money do you have?", listOf("much", "many", "few"), 0, "Money est indénombrable → much."),
            q("How ___ brothers do you have?", listOf("much", "many", "little"), 1, "Brothers est dénombrable → many."),
            q("I have ___ friends. (quelques)", listOf("a few", "a little", "much"), 0, "A few + dénombrable."),
            q("We have ___ water. (peu, presque pas)", listOf("few", "little", "many"), 1, "Little + indénombrable."),
            q("✗ ou ✓ ? « I need an advice. »", listOf("✓ correct", "✗ some advice / a piece of advice", "✗ advices"), 1, "Advice est indénombrable."),
            q("There are ___ people here. (trop)", listOf("too much", "too many", "too few"), 1, "People est dénombrable → too many."),
            q("There isn't ___ rice. (assez)", listOf("enough", "many", "few"), 0, "Enough."),
            q("Affirmative, le plus simple :", listOf("a lot of", "much", "many"), 0, "A lot of marche partout.")
        )
    )

private fun en29() =
    Chapter(
        "🧷", "Les 30 phrasal verbs essentiels", "Phrasal verb 30",
        "Les phrasal verbs sont des verbes + un petit mot (up, off, on, out, back…). Ils changent le sens du verbe et on les entend partout dans la vie de tous les jours. Ce grand chapitre t'apprend 30 phrasal verbs avec des exemples.",
        "Phrasal verb ye verbe + kuma fitinin ye (up, off, on, out). U bɛ kuma yɛlɛma, ani u bɛ mɛn tuma bɛɛ.",
        listOf(
            t("Verbe + particule = nouveau sens : look = regarder, look for = chercher, look after = s'occuper de, look up = chercher dans un livre. Il faut les apprendre comme des mots entiers.", "verbe + particule = sens kura."),
            t("Séparables : l'objet peut être au milieu. Turn the light on = Turn on the light. Avec un pronom, il va OBLIGATOIREMENT au milieu : Turn it on (✗ Turn on it).", "turn it on (✗ turn on it)."),
            t("Inséparables : l'objet vient après : I look after my mother → I look after her. They get on the bus. She runs out of rice.", "look after her ; get on the bus."),
            t("Sans objet : get up, wake up, sit down, come back, hurry up, go out, come in.", "get up, wake up, sit down, come back.")
        ),
        listOf(
            t("En français on a souvent un seul verbe (se lever, éteindre, chercher) ; en anglais il y a verbe + particule (get up, turn off, look for).", "Faransikan na verbe kelen ; angilɛkan na verbe + particule."),
            t("✗ « I look the dictionary » → ✓ « I look it up » / « I look up the word ». ✗ « Wake up him » → ✓ « Wake him up ».", "✗ wake up him → ✓ wake him up."),
            t("Beaucoup de phrasal verbs ont plusieurs sens : take off = enlever (un vêtement) ou décoller (un avion). Le contexte aide.", "take off = enlever walima décoller.")
        ),
        listOf(
            w("get up", "se lever"), w("wake up", "se réveiller"), w("sit down", "s'asseoir"), w("stand up", "se lever (debout)"),
            w("turn on", "allumer"), w("turn off", "éteindre"), w("put on", "mettre (un vêtement)"), w("take off", "enlever / décoller"),
            w("look for", "chercher"), w("look at", "regarder"), w("look after", "s'occuper de"), w("look up", "chercher (dans un dictionnaire)"),
            w("pick up", "ramasser / aller chercher"), w("come back", "revenir"), w("go out", "sortir"), w("come in", "entrer"),
            w("give up", "abandonner"), w("find out", "découvrir / se renseigner"), w("hurry up", "se dépêcher"), w("run out of", "ne plus avoir de"),
            w("fill in", "remplir (un formulaire)"), w("give back", "rendre"), w("throw away", "jeter"), w("try on", "essayer"),
            w("switch off", "éteindre"), w("call back", "rappeler"), w("set up", "installer / créer"), w("work out", "faire du sport / se résoudre"),
            w("carry on", "continuer"), w("get on", "monter (dans un bus)")
        ),
        listOf(
            w("I get up at six o'clock every day.", "Je me lève à six heures tous les jours.", "N bɛ lɔ lɛrɛ wɔɔrɔ don o don."),
            w("Please turn off the light.", "Éteins la lumière, s'il te plaît.", "Ni yeelen faga."),
            w("Turn it on, it is dark.", "Allume-la, il fait noir.", "A da, a bin."),
            w("I am looking for my keys.", "Je cherche mes clés.", "N bɛ n ka kiliw ɲini."),
            w("She looks after her little brother.", "Elle s'occupe de son petit frère.", "A bɛ a balimakɛ fitinin lakana."),
            w("Don't give up. Carry on!", "N'abandonne pas. Continue !", "I kana i bolo bɔ. A kɔ taa!"),
            w("We ran out of rice yesterday.", "Nous n'avions plus de riz hier.", "Malo ban an fɛ kunu."),
            w("Fill in this form, please.", "Remplissez ce formulaire, s'il vous plaît.", "Nin formulɛri fa."),
            w("Can you call me back tomorrow?", "Peux-tu me rappeler demain ?", "I bɛ se ka n wele sini wa?"),
            w("Hurry up! The bus is coming.", "Dépêche-toi ! Le bus arrive.", "Teliya! Bus bɛ na.")
        ),
        listOf(
            l(0, "Wake up! It is seven o'clock.", "Réveille-toi ! Il est sept heures."),
            l(1, "I am getting up. Where are my shoes?", "Je me lève. Où sont mes chaussures ?"),
            l(0, "I don't know. Look for them under the bed.", "Je ne sais pas. Cherche-les sous le lit."),
            l(1, "Found them! Now I put them on.", "Je les ai trouvées ! Je les mets."),
            l(0, "Hurry up, we will miss the bus.", "Dépêche-toi, nous allons rater le bus."),
            l(1, "Wait, I must turn off the light.", "Attends, je dois éteindre la lumière."),
            l(0, "OK. Let's get on the bus.", "D'accord. Montons dans le bus."),
            l(1, "Can you pick me up after work?", "Peux-tu venir me chercher après le travail ?"),
            l(0, "Yes, I will pick you up at five.", "Oui, je viendrai te chercher à cinq heures."),
            l(1, "Great. Call me back if you are late.", "Super. Rappelle-moi si tu es en retard."),
            l(0, "I will. Don't give up your English lessons!", "Oui. N'abandonne pas tes cours d'anglais !"),
            l(1, "I won't. I will carry on every day.", "Jamais. Je continuerai chaque jour.")
        ),
        listOf(
            q("« Se lever » (du lit) :", listOf("get up", "give up", "pick up"), 0, "Get up."),
            q("« Éteindre » :", listOf("turn on", "turn off", "put on"), 1, "Turn off."),
            q("« Chercher » :", listOf("look at", "look for", "look after"), 1, "Look for."),
            q("Correct :", listOf("Wake up him.", "Wake him up.", "Wake up he."), 1, "Pronom au milieu."),
            q("« Abandonner » :", listOf("give up", "give back", "come back"), 0, "Give up."),
            q("« S'occuper de » :", listOf("look after", "look up", "look at"), 0, "Look after."),
            q("We ___ of rice. (plus de riz)", listOf("ran out", "ran off", "ran up"), 0, "Run out of."),
            q("« Rappeler (au téléphone) » :", listOf("call back", "call off", "call up"), 0, "Call back.")
        )
    )

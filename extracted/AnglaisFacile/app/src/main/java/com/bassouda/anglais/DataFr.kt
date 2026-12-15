package com.bassouda.anglais

// Cours de FRANÇAIS. On réutilise la même structure :
// Word.en = mot / phrase en français, Word.fr = explication simple, Word.bm = bambara.
// Line.en = réplique en français, Line.fr = petite explication (peut être vide).
// "diff" = erreurs fréquentes à éviter.

private fun t(fr: String, bm: String) = Tip(fr, bm)
private fun w(fr: String, expl: String, bm: String = expl) = Word(fr, expl, bm)
private fun l(who: Int, text: String, note: String = "") = Line(who, text, note)
private fun q(q: String, o: List<String>, a: Int, why: String) = Quiz(q, o, a, why)

val CHAPTERS_FR: List<Chapter> by lazy {
    FR_INTRO + listOf(fr1(), fr2(), fr3(), fr4(), fr5(), fr6(), fr7(), fr8(), fr9(), fr10(), fr11(), fr12(), fr13(), fr14(), fr15(), fr16(), fr17(), fr18(), fr19(), fr20(), fr21()).mapIndexed { i, c -> enrich(c, FR_EXTRA.getOrNull(i)) } + FR_MORE
}

private fun fr1() =
    Chapter(
        "✏️", "Les accents et la ponctuation", "Accent ni ponctuation",
        "Pour bien écrire en français, il faut mettre les accents et la ponctuation. Un accent change le mot : « a » (avoir) et « à » (lieu) ne sont pas pareils.",
        "Ka faransikan sɛbɛn ɲuman, accent ni ponctuation ka kan ka da a la. Accent bɛ kuma yɛlɛma : « a » ni « à » tɛ kelen ye.",
        listOf(
            t("é (accent aigu) : été, café. è / ê (grave, circonflexe) : mère, fête. à, ù : où, là. ç devant a, o, u : français, garçon.", "é : été, café. è / ê : mère, fête. ç : français, garçon."),
            t("Majuscule au début de la phrase et pour les noms propres (Awa, Bamako, Mali). Pas de majuscule aux jours et aux mois : lundi, janvier.", "Majuscule : phrase daminɛ la ani tɔgɔw la (Awa, Bamako, Mali). Lundi, janvier : minuscule."),
            t("Ponctuation : le point (.), la virgule (,), le point d'interrogation (?), le point d'exclamation (!). On met un espace avant ? et !", "Point (.), virgule (,), ? ani !.")
        ),
        listOf(
            t("école (✗ ecole) · très (✗ tres) · déjà (✗ deja) · après (✗ apres) · français (✗ francais) · garçon (✗ garcon).", "école (✗ ecole), très (✗ tres), français (✗ francais)."),
            t("« il a » (avoir) ≠ « il va à Bamako » (lieu). Astuce : si on peut dire « il avait », c'est « a » sans accent.", "« il a » ≠ « à Bamako ». Ni « il avait » bɛ se ka fɔ, a ye « a » ye.")
        ),
        listOf(
            w("école", "lieu où on apprend", "kalanso"), w("français", "la langue de France et du Mali", "faransikan"),
            w("garçon", "enfant de sexe masculin", "denkɛ"), w("très", "beaucoup, extrêmement", "kosɛbɛ"),
            w("déjà", "avant maintenant", "kabi"), w("après", "plus tard", "kɔfɛ"),
            w("mère", "maman", "ba"), w("fête", "jour de joie", "seli"), w("où", "à quel endroit ?", "min")
        ),
        listOf(
            w("Il a un livre.", "avoir : il possède un livre", "Gafe bɛ a fɛ."),
            w("Il va à l'école.", "aller + lieu", "A bɛ taa kalanso la."),
            w("Où est le marché ?", "on cherche un endroit", "Sugu bɛ min?"),
            w("C'est très bien !", "félicitation", "A ɲi kosɛbɛ!"),
            w("Je parle français.", "je dis des mots en français", "N bɛ faransikan fɔ.")
        ),
        listOf(
            l(0, "Bonjour, comment vas-tu ?"), l(1, "Je vais très bien, merci."), l(0, "Où vas-tu ?"),
            l(1, "Je vais à l'école. Et toi ?"), l(0, "Moi, je vais au marché."), l(1, "À bientôt !")
        ),
        listOf(
            q("Il ___ un livre.", listOf("a", "à"), 0, "« Il avait un livre » : donc « a » sans accent."),
            q("Quel mot est bien écrit ?", listOf("ecole", "école", "écol"), 1, "école, avec un accent sur le premier é."),
            q("Quel mot est bien écrit ?", listOf("francais", "français", "françaic"), 1, "ç + ais : français."),
            q("___ est le marché ?", listOf("Ou", "Où"), 1, "Où avec accent = un lieu.")
        )
    )

private fun fr2() =
    Chapter(
        "🧍", "Les verbes être et avoir", "« Être » ni « avoir »",
        "Être et avoir sont les deux verbes les plus importants. On s'en sert pour dire qui on est, son âge, ce qu'on a et aussi pour le passé composé.",
        "« Être » ni « avoir » ye kuma fɛn fɔlɔw ye : i ye jɔn ye, i ka san, i ka fɛn.",
        listOf(
            t("ÊTRE : je suis · tu es · il/elle est · nous sommes · vous êtes · ils/elles sont.", "ÊTRE : je suis · tu es · il est · nous sommes · vous êtes · ils sont."),
            t("AVOIR : j'ai · tu as · il/elle a · nous avons · vous avez · ils/elles ont.", "AVOIR : j'ai · tu as · il a · nous avons · vous avez · ils ont."),
            t("Avec « avoir » : l'âge, la faim, la soif, le froid, le chaud, la peur, mal.", "« Avoir » : san, kɔngɔ, soif, froid, chaud, siran.")
        ),
        listOf(
            t("« Je suis 20 ans » ✗ → « J'ai 20 ans » ✓. « Je suis faim » ✗ → « J'ai faim » ✓.", "« Je suis 20 ans » ✗ → « J'ai 20 ans » ✓."),
            t("« Ils est » ✗ → « Ils sont » ✓. « Ils a » ✗ → « Ils ont » ✓. « Vous est » ✗ → « Vous êtes » ✓.", "« Ils est » ✗ → « Ils sont ». « Vous est » ✗ → « Vous êtes ».")
        ),
        listOf(
            w("âge", "nombre d'années de vie", "san"), w("faim", "envie de manger", "kɔngɔ"), w("soif", "envie de boire"),
            w("froid", "température basse"), w("chaud", "température haute", "funteni"), w("peur", "quand on a peur", "siran"),
            w("content", "joyeux", "nisɔndiya"), w("fatigué", "qui a besoin de repos", "sɛgɛnnen"), w("malade", "qui n'est pas en bonne santé", "banabagatɔ")
        ),
        listOf(
            w("J'ai vingt ans.", "avoir pour l'âge", "N ka san ye mugan ye."),
            w("Il a faim.", "avoir pour la faim", "Kɔngɔ bɛ a la."),
            w("Nous sommes amis.", "être pour dire qui on est", "An ye teriw ye."),
            w("Elles ont peur.", "avoir peur", "Siran bɛ u la."),
            w("Tu es content ?", "question avec être", "I nisɔndiyara wa?")
        ),
        listOf(
            l(0, "Tu as quel âge ?"), l(1, "J'ai vingt ans. Et toi ?"), l(0, "J'ai vingt-cinq ans. Tu as faim ?"),
            l(1, "Oui, j'ai très faim ! Nous sommes en retard ?"), l(0, "Non, nous sommes à l'heure.")
        ),
        listOf(
            q("___ vingt ans.", listOf("Je suis", "J'ai"), 1, "L'âge : avoir."),
            q("Ils ___ contents.", listOf("est", "sont", "ont"), 1, "Ils/elles → sont (être)."),
            q("Vous ___ en retard.", listOf("êtes", "est", "avez"), 0, "Vous → êtes."),
            q("Elles ___ faim.", listOf("sont", "ont", "a"), 1, "Avoir faim → elles ont.")
        )
    )

private fun fr3() =
    Chapter(
        "🔁", "Le présent des verbes en -er", "Présent (verbe -er)",
        "Les verbes en -er (parler, manger, travailler…) sont les plus nombreux. Ils se conjuguent tous de la même façon.",
        "Verbe -er ( parler, manger, travailler…) bɛɛ bɛ yɛlɛma ni ɲɔgɔn ye.",
        listOf(
            t("On enlève -er et on ajoute : e · es · e · ons · ez · ent. Je parle, tu parles, il parle, nous parlons, vous parlez, ils parlent.", "-er bɔ, ka -e, -es, -e, -ons, -ez, -ent don a la."),
            t("Avec -ger : nous mangeons (on garde le e). Avec -cer : nous commençons (ç).", "-ger : nous mangeons. -cer : nous commençons."),
            t("Devant une voyelle : j'aime, j'habite, j'écoute (je → j').", "Voyelle ɲɛ : j'aime, j'habite.")
        ),
        listOf(
            t("« Je parles » ✗ → « Je parle » ✓. « Tu parle » ✗ → « Tu parles » ✓.", "« Je parles » ✗ → « Je parle ». « Tu parle » ✗ → « Tu parles »."),
            t("« Ils parle » ✗ → « Ils parlent » ✓ (le -ent ne se prononce pas, mais on l'écrit !). « Nous mangons » ✗ → « mangeons » ✓.", "« Ils parle » ✗ → « Ils parlent ». -ent tɛ fɔ, nka a ka kan ka sɛbɛn.")
        ),
        listOf(
            w("parler", "dire des mots", "kuma"), w("manger", "prendre de la nourriture", "dumu"), w("travailler", "faire son travail", "baara kɛ"),
            w("habiter", "vivre dans un lieu", "sigi"), w("regarder", "voir avec attention", "filɛ"), w("écouter", "entendre avec attention", "lamɛn"),
            w("marcher", "aller à pied", "taama"), w("aimer", "avoir de l'amour", "kanu"), w("chercher", "essayer de trouver", "ɲini"), w("acheter", "payer pour avoir", "san")
        ),
        listOf(
            w("Je parle français.", "je = verbe sans s", "N bɛ faransikan fɔ."),
            w("Tu travailles au marché.", "tu = verbe + s", "I bɛ baara kɛ sugu la."),
            w("Elle habite à Bamako.", "elle = verbe + e", "A sigilen bɛ Bamako."),
            w("Nous mangeons du riz.", "nous = -ons (mangeons)", "An bɛ malo dun."),
            w("Ils écoutent la radio.", "ils = -ent", "U bɛ radio lamɛn.")
        ),
        listOf(
            l(0, "Qu'est-ce que tu fais ?"), l(1, "Je travaille au marché. J'achète du riz."), l(0, "Où habitent tes parents ?"),
            l(1, "Ils habitent à Ségou."), l(0, "Nous mangeons ensemble ce soir ?"), l(1, "Oui, avec plaisir !")
        ),
        listOf(
            q("Je ___ français.", listOf("parle", "parles", "parlent"), 0, "Je → -e."),
            q("Tu ___ du riz.", listOf("mange", "manges", "mangent"), 1, "Tu → -es."),
            q("Ils ___ au marché.", listOf("travaille", "travailles", "travaillent"), 2, "Ils → -ent."),
            q("Nous ___ du pain.", listOf("mangons", "mangeons", "mangez"), 1, "Nous mangeons (avec e).")
        )
    )

private fun fr4() =
    Chapter(
        "📦", "Le genre et le nombre", "Cɛ walima muso (genre) ani pluriel",
        "En français, chaque nom est masculin ou féminin, singulier ou pluriel. Les petits mots (un, une, le, la, les) et les adjectifs doivent s'accorder.",
        "Faransikan na tɔgɔ bɛɛ ye masculin walima féminin ye. Un / une, le / la / les ka kan ka sɔn ni tɔgɔ ye.",
        listOf(
            t("Masculin : un / le (un garçon, le livre). Féminin : une / la (une fille, la maison). Pluriel : des / les.", "Masculin : un / le. Féminin : une / la. Pluriel : des / les."),
            t("Pluriel : on ajoute -s (des livres). Mots en -eau, -eu : -x (des bureaux). Mots en -al : -aux (un cheval → des chevaux).", "Pluriel : +s. -eau → -x. -al → -aux."),
            t("L'adjectif s'accorde : grand / grande, petit / petite, content / contente, contents.", "Adjectif bɛ sɔn : grand / grande, petit / petite.")
        ),
        listOf(
            t("« Une garçon » ✗ → « Un garçon » ✓. « Le maison » ✗ → « La maison » ✓. « Un école » ✗ → « Une école » ✓.", "« Une garçon » ✗ → « Un garçon ». « Le maison » ✗ → « La maison »."),
            t("« Les enfant » ✗ → « Les enfants » ✓. « Mes ami est là » ✗ → « Mes amis sont là » ✓. Devant une voyelle : l'homme, l'école, l'ami.", "« Les enfant » ✗ → « Les enfants ». l'homme, l'école.")
        ),
        listOf(
            w("un garçon", "enfant masculin", "denkɛ"), w("une fille", "enfant féminin", "denmuso"), w("une maison", "lieu où on habite", "so"),
            w("un livre", "objet pour lire", "gafe"), w("une table", "meuble", "tabali"), w("une école", "lieu pour apprendre", "kalanso"),
            w("un village", "petite ville", "dugu"), w("un marché", "lieu pour acheter", "sugu"), w("un ami / une amie", "personne qu'on aime bien", "teri")
        ),
        listOf(
            w("Un grand garçon.", "masculin singulier", "Denkɛ bon."),
            w("Une petite fille.", "féminin singulier", "Denmuso fitinin."),
            w("Les enfants sont contents.", "pluriel : -s et sont", "Denw nisɔndiyara."),
            w("Mon amie est gentille.", "féminin : -e", "N teri muso ka ɲi."),
            w("Les marchés sont grands.", "pluriel avec -s", "Suguw ka bon.")
        ),
        listOf(
            l(0, "C'est un garçon ou une fille ?"), l(1, "C'est une petite fille."), l(0, "Elle habite dans une grande maison ?"),
            l(1, "Non, dans une petite maison. Les enfants sont heureux."), l(0, "Et l'école est loin ?"), l(1, "Non, l'école est près.")
        ),
        listOf(
            q("___ maison", listOf("Le", "La", "Un"), 1, "Maison est féminin → la / une."),
            q("___ garçon", listOf("Une", "Un", "La"), 1, "Garçon est masculin → un."),
            q("Pluriel de « enfant » :", listOf("enfant", "enfants", "enfantes"), 1, "On ajoute -s."),
            q("Une fille ___ .", listOf("content", "contente", "contents"), 1, "Féminin singulier → contente.")
        )
    )

private fun fr5() =
    Chapter(
        "⏪", "Le passé composé", "Passé composé",
        "Le passé composé sert à parler de ce qui est fini : hier, la semaine dernière. On utilise avoir ou être, et le participe passé.",
        "Passé composé ye fɛn tɛmɛnen ye : kunu, dɔgɔkun tɛmɛnen. Avoir walima être + participe.",
        listOf(
            t("Avec avoir : j'ai mangé, tu as parlé, il a fini, nous avons acheté. Participes : -er → é, -ir → i, -re → u.", "Avoir : j'ai mangé, tu as parlé. -er → é, -ir → i, -re → u."),
            t("Avec être (aller, venir, arriver, partir, sortir, rester, tomber…) : je suis allé(e), elle est venue, nous sommes partis.", "Être : je suis allé, elle est venue, nous sommes partis."),
            t("Participes irréguliers à retenir : fait, pris, vu, dit, eu, été, pu, voulu.", "fait, pris, vu, dit, eu, été.")
        ),
        listOf(
            t("« J'ai allé » ✗ → « Je suis allé » ✓. « J'ai venu » ✗ → « Je suis venu » ✓.", "« J'ai allé » ✗ → « Je suis allé »."),
            t("Après « avoir » le participe est en -é pour les verbes en -er : « J'ai mangé » (✗ j'ai manger). Il ne faut pas mettre l'infinitif !", "« J'ai manger » ✗ → « J'ai mangé » ✓.")
        ),
        listOf(
            w("hier", "le jour d'avant aujourd'hui", "kunu"), w("avant-hier", "deux jours avant", "kunun"), w("la semaine dernière", "il y a une semaine", "dɔgɔkun tɛmɛnen"),
            w("déjà", "avant maintenant"), w("fait", "participe de faire", "kɛra"), w("pris", "participe de prendre"),
            w("vu", "participe de voir", "ye"), w("dit", "participe de dire", "fɔra"), w("allé", "participe de aller", "taara")
        ),
        listOf(
            w("Hier, j'ai travaillé au marché.", "avoir + travaillé", "Kunu n ye baara kɛ sugu la."),
            w("Elle est allée à Bamako.", "être + allée (accord)", "A taara Bamako."),
            w("Nous avons mangé du riz.", "avoir + mangé", "An ye malo dun."),
            w("Ils sont partis tôt.", "être + partis (pluriel)", "U bɔra sɔgɔma fɔlɔ."),
            w("Tu as fait tes devoirs ?", "avoir + fait", "I ye i ka baara kɛ wa?")
        ),
        listOf(
            l(0, "Qu'est-ce que tu as fait hier ?"), l(1, "Hier, j'ai travaillé, puis je suis allé au marché."), l(0, "Tu as acheté du poisson ?"),
            l(1, "Oui, j'ai acheté du poisson et du riz."), l(0, "Et ta sœur, elle est venue ?"), l(1, "Oui, elle est venue avec moi.")
        ),
        listOf(
            q("Hier, je ___ au marché.", listOf("suis allé", "ai allé", "vais allé"), 0, "Aller → être."),
            q("J'ai ___ du riz.", listOf("manger", "mangé", "mangeais"), 1, "Avoir + participe en -é."),
            q("Elle est ___ à l'école.", listOf("venu", "venue", "venues"), 1, "Féminin → venue."),
            q("Participe de « faire » :", listOf("faisé", "fait", "fé"), 1, "faire → fait.")
        )
    )

private fun fr6() =
    Chapter(
        "❓", "Poser des questions et la négation", "Ɲininkali ni banni",
        "Pour bien parler, il faut savoir poser des questions et dire non correctement. À l'écrit, on garde toujours « ne… pas ».",
        "Ka kuma ɲuman, a ka kan ka ɲininkali ni banni lɔn. Sɛbɛnni na « ne… pas » ka kan ka kɛ.",
        listOf(
            t("Trois façons : l'intonation (Tu viens ?), est-ce que (Est-ce que tu viens ?), l'inversion (Viens-tu ?).", "Fɛn saba : kan (Tu viens ?), est-ce que, inversion."),
            t("Négation : ne … pas (je ne mange pas), ne … jamais, ne … rien, ne … plus. Devant une voyelle : n' (je n'aime pas).", "Banni : ne … pas, ne … jamais, ne … rien, ne … plus."),
            t("Mots pour demander : qui, que, où, quand, pourquoi, comment, combien.", "qui, que, où, quand, pourquoi, comment, combien.")
        ),
        listOf(
            t("À l'oral on dit souvent « je mange pas » ; à l'écrit et en situation formelle il faut « je ne mange pas ».", "A fɔli la : « je mange pas » ; sɛbɛnni la : « je ne mange pas »."),
            t("« Où tu vas ? » (familier) → « Où vas-tu ? » ou « Où est-ce que tu vas ? » (plus correct).", "« Où tu vas ? » → « Où vas-tu ? ».")
        ),
        listOf(
            w("qui", "quelle personne ?", "jɔn"), w("que / quoi", "quelle chose ?", "mun"), w("où", "quel endroit ?", "min"),
            w("quand", "quel moment ?", "tuma jumɛn"), w("pourquoi", "pour quelle raison ?", "mun na"), w("comment", "de quelle façon ?", "cogo di"),
            w("combien", "quelle quantité ?", "joli"), w("jamais", "à aucun moment", "abada"), w("rien", "aucune chose", "foyi")
        ),
        listOf(
            w("Est-ce que tu viens ?", "question avec est-ce que", "I bɛna na wa?"),
            w("Où habites-tu ?", "inversion", "I sigilen bɛ min?"),
            w("Je ne mange pas de viande.", "ne … pas", "N t'a sogo dun."),
            w("Il n'aime pas le poisson.", "n' devant voyelle", "A t'a jɛgɛ fɛ."),
            w("Nous ne travaillons jamais le dimanche.", "ne … jamais", "An t'a baara kɛ dimanche abada.")
        ),
        listOf(
            l(0, "Comment vous appelez-vous ?"), l(1, "Je m'appelle Moussa. Et vous ?"), l(0, "Je m'appelle Awa. Où habitez-vous ?"),
            l(1, "J'habite à Bamako. Est-ce que vous travaillez ?"), l(0, "Non, je ne travaille pas. Je suis étudiante.")
        ),
        listOf(
            q("Phrase correcte à l'écrit :", listOf("Je mange pas.", "Je ne mange pas.", "Je ne mange."), 1, "Il faut ne … pas."),
            q("___ habites-tu ? (lieu)", listOf("Où", "Qui", "Quand"), 0, "Où = lieu."),
            q("Il ___ aime pas le riz.", listOf("ne", "n'", "na"), 1, "Devant « aime » : n'."),
            q("Quelle phrase est une question ?", listOf("Tu viens demain.", "Est-ce que tu viens demain ?", "Tu viens demain !"), 1, "Est-ce que + phrase.")
        )
    )

private fun fr7() =
    Chapter(
        "🔮", "Le futur", "Fɛn bɛna na (futur)",
        "Pour parler de demain ou de plus tard, on utilise le futur proche (je vais manger) et le futur simple (je mangerai).",
        "Ka kuma sini ko la : futur proche (je vais manger) ani futur simple (je mangerai).",
        listOf(
            t("Futur proche : aller (présent) + infinitif : je vais manger, tu vas partir, nous allons travailler.", "Futur proche : aller + infinitif : je vais manger."),
            t("Futur simple : infinitif + ai · as · a · ons · ez · ont : je parlerai, tu parleras, il parlera, nous parlerons.", "Futur simple : infinitif + ai, as, a, ons, ez, ont."),
            t("Irréguliers : être → je serai, avoir → j'aurai, aller → j'irai, faire → je ferai, venir → je viendrai.", "être → serai, avoir → aurai, aller → irai, faire → ferai.")
        ),
        listOf(
            t("« Je vais mangé » ✗ → « Je vais manger » ✓ (après aller, on met l'infinitif).", "« Je vais mangé » ✗ → « Je vais manger »."),
            t("« Je serais là demain » ✗ → « Je serai là demain » ✓ (serais = conditionnel, serai = futur).", "« serais » ✗ → « serai » futur.")
        ),
        listOf(
            w("demain", "le jour après aujourd'hui", "sini"), w("après-demain", "deux jours plus tard"), w("la semaine prochaine", "dans sept jours", "dɔgɔkun nata"),
            w("bientôt", "dans peu de temps", "sɔɔni"), w("plus tard", "après", "kɔfɛ"), w("ce soir", "aujourd'hui le soir", "bi su"),
            w("ensuite", "après cela"), w("un jour", "dans l'avenir", "don dɔ")
        ),
        listOf(
            w("Demain, je vais travailler.", "futur proche", "Sini n bɛna baara kɛ."),
            w("Nous allons manger ensemble.", "aller + infinitif", "An bɛna dumuni kɛ ɲɔgɔn fɛ."),
            w("Je parlerai avec le directeur.", "futur simple", "N bɛna kuma ni dirɛkitɛri ye."),
            w("Elle sera à Bamako lundi.", "être au futur", "A bɛna kɛ Bamako lundi."),
            w("Un jour, j'irai en France.", "aller au futur", "Don dɔ n bɛna taa Faransi.")
        ),
        listOf(
            l(0, "Qu'est-ce que tu vas faire demain ?"), l(1, "Demain, je vais travailler le matin."), l(0, "Et après ?"),
            l(1, "Après, j'irai voir ma mère."), l(0, "Moi, je serai à la maison. Tu viendras ?"), l(1, "Oui, je viendrai ce soir.")
        ),
        listOf(
            q("Demain, je vais ___.", listOf("mangé", "manger", "mange"), 1, "Aller + infinitif."),
            q("Futur de « parler » (je) :", listOf("je parlerai", "je parlerais", "je parlé"), 0, "Futur : -ai."),
            q("Futur de « aller » (j') :", listOf("j'allerai", "j'irai", "j'alle"), 1, "aller → ir-."),
            q("Je ___ là demain. (être)", listOf("serais", "serai", "suis été"), 1, "Futur : serai.")
        )
    )

private fun fr8() =
    Chapter(
        "⚠️", "Les fautes courantes (a/à, et/est, on/ont…)", "Fili caman (a/à, et/est…)",
        "Beaucoup de mots sonnent pareil mais s'écrivent différemment. Voici des astuces simples pour ne plus se tromper.",
        "Kumaw caman bɛ kelen ye ka kɛ fɔli la, nka sɛbɛnni tɛ kelen ye. Nin ye cogo nɔgɔmanw ye.",
        listOf(
            t("a / à : « a » = avoir (on peut dire « avait »). « à » = lieu ou direction (à Bamako, à l'école).", "a = avoir (avait). à = yɔrɔ (à Bamako)."),
            t("et / est : « est » = être (on peut dire « était »). « et » = liaison (riz et poisson).", "est = être (était). et = ani."),
            t("on / ont : « ont » = avoir (« avaient »). son / sont : « sont » = être (« étaient »). ou / où : « où » = lieu, « ou » = « ou bien ».", "ont = avoir. sont = être. où = lieu. ou = walima."),
            t("ce / se : « se » devant un verbe (il se lave). ces / ses / c'est / s'est : c'est = cela est ; s'est = se + est.", "se + verbe. c'est / s'est.")
        ),
        listOf(
            t("« Il à un livre » ✗ → « Il a un livre » ✓. « Il va a Bamako » ✗ → « Il va à Bamako » ✓.", "« Il à un livre » ✗ → « Il a un livre »."),
            t("« Elle et grande » ✗ → « Elle est grande » ✓. « Ils on faim » ✗ → « Ils ont faim » ✓. « Ils son contents » ✗ → « Ils sont contents » ✓.", "« Elle et grande » ✗ → « Elle est grande »."),
            t("« Sa va » ✗ → « Ça va » ✓.", "« Sa va » ✗ → « Ça va ».")
        ),
        listOf(
            w("a", "il possède (avoir)"), w("à", "lieu ou direction"), w("est", "verbe être"), w("et", "mot pour lier", "ani"),
            w("ont", "verbe avoir au pluriel"), w("on", "pronom : nous, les gens", "an"), w("sont", "verbe être au pluriel"),
            w("son", "possessif : son livre", "a ka"), w("où", "lieu"), w("ou", "choix : thé ou café", "walima")
        ),
        listOf(
            w("Il a faim et il va à l'école.", "a (avoir), et, à (lieu)", "Kɔngɔ bɛ a la, a bɛ taa kalanso la."),
            w("Elle est à Bamako.", "est (être) + à (lieu)", "A bɛ Bamako."),
            w("Ils ont leurs livres.", "ont (avoir)", "Gafew bɛ u fɛ."),
            w("Ils sont à la maison.", "sont (être)", "U bɛ so la."),
            w("Ça va ? Oui, ça va bien.", "ça = cela", "I ka kɛnɛ wa? Awɔ.")
        ),
        listOf(
            l(0, "Où est ton frère ?"), l(1, "Il est à l'école. Il a un examen."), l(0, "Et tes amis, où sont-ils ?"),
            l(1, "Ils sont au marché et ils ont des fruits."), l(0, "Ça va ?"), l(1, "Oui, ça va bien, merci.")
        ),
        listOf(
            q("Il ___ faim.", listOf("a", "à"), 0, "« Il avait faim » → a."),
            q("Elle ___ grande.", listOf("et", "est"), 1, "« Elle était grande » → est."),
            q("Ils ___ des livres.", listOf("on", "ont", "sont"), 1, "« Ils avaient » → ont."),
            q("___ va ?", listOf("Sa", "Ça", "Ca"), 1, "Ça va ? avec ç."),
            q("Il va ___ Bamako.", listOf("a", "à"), 1, "Direction → à.")
        )
    )

private fun fr9() =
    Chapter(
        "🎤", "Politesse et parler en public", "Politesse ni kuma jama ɲɛ",
        "Pour parler à un client, un chef ou un public, il faut les bons mots et une bonne structure. Tu apprends à te présenter et à parler poliment.",
        "Ka kuma ni sugandi, ni cɛ kɔrɔba ye walima jama ye, kuma ɲumanw ka kan. I bɛna kalan ka i yɛrɛ jira ni politesse ye.",
        listOf(
            t("« tu » avec un ami ou un enfant. « vous » avec une personne qu'on respecte, un client, un chef, ou plusieurs personnes.", "« tu » : teri. « vous » : mɔgɔ kɔrɔba, client."),
            t("Politesse : s'il vous plaît, merci beaucoup, excusez-moi, je voudrais (plutôt que je veux), pourriez-vous… ?", "s'il vous plaît, merci beaucoup, excusez-moi, je voudrais."),
            t("Parler en public : 1) saluer, 2) se présenter, 3) annoncer le sujet, 4) développer (2 ou 3 idées), 5) conclure et remercier.", "Jama ɲɛ : fo, i yɛrɛ jira, ko fɔ, ɲɛfɔ, kuncɛ ni barika.")
        ),
        listOf(
            t("« Je veux du riz » (trop direct) → « Je voudrais du riz, s'il vous plaît » (poli).", "« Je veux du riz » ✗ → « Je voudrais du riz, s'il vous plaît »."),
            t("« Ça va ? » (familier) → « Comment allez-vous ? » (poli). Parle lentement, regarde le public, fais de courtes phrases.", "« Ça va ? » → « Comment allez-vous ? ».")
        ),
        listOf(
            w("bonjour à tous", "salutation à un groupe", "i ni ce bɛɛ"), w("s'il vous plaît", "formule polie pour demander", "s'il vous plaît"),
            w("excusez-moi", "pour demander pardon ou attirer l'attention", "yafa"), w("je voudrais", "façon polie de demander", "n b'a fɛ"),
            w("pourriez-vous", "demande très polie", "i bɛ se ka"), w("merci beaucoup", "grand merci", "i ni ce kosɛbɛ"),
            w("avec plaisir", "avec joie", "nisɔndiya la"), w("enchanté", "content de te rencontrer", "n nisɔndiyara"), w("bienvenue", "bon accueil", "ni ce")
        ),
        listOf(
            w("Bonjour à tous, je m'appelle Moussa.", "début d'une présentation", "I ni ce bɛɛ, n tɔgɔ ye Moussa ye."),
            w("Aujourd'hui, je vais vous parler de l'école.", "annoncer le sujet", "Bi n bɛna kuma kalanso kan."),
            w("Je voudrais une bouteille d'eau, s'il vous plaît.", "demande polie", "N b'a fɛ ji ɲɔgɔn kelen."),
            w("Pourriez-vous répéter, s'il vous plaît ?", "demander de répéter", "I bɛ se ka segin ka a fɔ wa?"),
            w("Merci de votre attention.", "fin d'un discours", "I ni ce i ka lamɛnni na.")
        ),
        listOf(
            l(0, "Bonjour monsieur, je peux vous aider ?"), l(1, "Bonjour, je voudrais du riz, s'il vous plaît."), l(0, "Bien sûr. Vous en voulez combien ?"),
            l(1, "Deux kilos, s'il vous plaît. C'est combien ?"), l(0, "C'est mille cinq cents francs."), l(1, "Voilà. Merci beaucoup, bonne journée !")
        ),
        listOf(
            q("Poli pour demander :", listOf("Je veux du riz.", "Je voudrais du riz, s'il vous plaît.", "Donne le riz."), 1, "« Je voudrais » + s'il vous plaît."),
            q("On dit « vous » à :", listOf("un ami proche", "un client", "un petit frère"), 1, "Vous : respect ou personne qu'on ne connaît pas."),
            q("Fin d'un discours :", listOf("Merci de votre attention.", "Salut les gars.", "C'est tout."), 0, "On remercie le public."),
            q("Premier pas d'un discours :", listOf("Remercier", "Saluer", "Conclure"), 1, "On commence par saluer.")
        )
    )

private fun fr10() =
    Chapter(
        "⚖️", "Comparer et décrire", "Ka ɲɔgɔn suma ani ka ɲɛfɔ",
        "Pour parler comme un vrai francophone, il faut savoir comparer (plus grand que…) et décrire les choses et les personnes.",
        "Ka faransikan fɔ ɲuman, i ka kan ka ɲɔgɔn suma (plus grand que…) ani ka fɛnw ni mɔgɔw ɲɛfɔ.",
        listOf(
            t("plus … que (supériorité), moins … que (infériorité), aussi … que (égalité) : Awa est plus grande que Moussa.", "plus … que, moins … que, aussi … que."),
            t("Le superlatif : le plus / la plus / les plus : C'est le plus grand marché.", "le plus / la plus / les plus."),
            t("Irréguliers : bon → meilleur (le meilleur) ; bien → mieux. Ce riz est meilleur. Il chante mieux que moi.", "bon → meilleur ; bien → mieux.")
        ),
        listOf(
            t("« plus mieux » ✗ → « mieux » ✓. « plus meilleur » ✗ → « meilleur » ✓.", "« plus mieux » ✗ → « mieux ». « plus meilleur » ✗ → « meilleur »."),
            t("« aussi grand comme » ✗ → « aussi grand que » ✓. On utilise toujours « que » pour comparer.", "« aussi grand comme » ✗ → « aussi grand que ».")
        ),
        listOf(
            w("plus", "en quantité supérieure", "ka tɛmɛ"), w("moins", "en quantité inférieure", "dɔgɔya"), w("aussi", "de la même façon", "i n'a ka kan"),
            w("meilleur", "plus bon", "ka ɲi ka tɛmɛ"), w("mieux", "de façon meilleure"), w("grand", "pas petit", "bon"),
            w("petit", "pas grand", "fitinin"), w("beau / belle", "agréable à voir", "ɲi"), w("cher", "qui coûte beaucoup d'argent"), w("rapide", "qui va vite", "teliman")
        ),
        listOf(
            w("Awa est plus grande que Moussa.", "supériorité", "Awa ka bon ka tɛmɛ Moussa kan."),
            w("Ce riz est meilleur que l'autre.", "meilleur (bon)", "Nin malo ka ɲi ka tɛmɛ tɔ kan."),
            w("Il parle mieux que moi.", "mieux (bien)", "A bɛ kuma ka ɲi ka tɛmɛ n kan."),
            w("Cette maison est aussi chère que la mienne.", "égalité", "Nin so sɔngɔ bɛ i n'a ka kan."),
            w("C'est le plus grand marché de la ville.", "superlatif", "Nin ye dugu sugu ba ye.")
        ),
        listOf(
            l(0, "Ce poisson est plus cher que l'autre."), l(1, "Oui, mais il est meilleur."), l(0, "Tu as raison. Il est aussi plus gros."),
            l(1, "C'est le plus beau poisson du marché !"), l(0, "Alors je prends celui-là.")
        ),
        listOf(
            q("Ce riz est ___ que l'autre. (bon)", listOf("plus bon", "meilleur", "plus meilleur"), 1, "bon → meilleur."),
            q("Il chante ___ que moi. (bien)", listOf("plus bien", "plus mieux", "mieux"), 2, "bien → mieux."),
            q("Elle est aussi grande ___ lui.", listOf("comme", "que", "de"), 1, "aussi … que."),
            q("Le plus grand : c'est le…", listOf("comparatif", "superlatif", "futur"), 1, "Le plus + adjectif = superlatif.")
        )
    )

private fun fr11() =
    Chapter(
        "⏳", "L'imparfait", "Imparfait (fɛn tɛmɛnen tuma caman)",
        "L'imparfait sert à décrire le passé : les habitudes (quand j'étais petit, je jouais) et les descriptions (il faisait chaud).",
        "Imparfait bɛ fɔ fɛn tun bɛ kɛ tuma caman : « quand j'étais petit, je jouais ».",
        listOf(
            t("On prend « nous » au présent, on enlève -ons et on ajoute : -ais, -ais, -ait, -ions, -iez, -aient. Nous parlons → je parlais, tu parlais, il parlait, nous parlions, vous parliez, ils parlaient.", "nous + présent − ons + ais, ais, ait, ions, iez, aient."),
            t("Seule exception : être → j'étais, tu étais, il était, nous étions, vous étiez, ils étaient.", "être → étais, était, étions."),
            t("On l'utilise pour : une habitude passée (tous les jours, souvent), une description (il faisait beau), un état (j'étais fatigué).", "habitude, description, état.")
        ),
        listOf(
            t("Imparfait = « ça durait, c'était habituel » ; passé composé = « c'est arrivé une fois ». Hier, j'ai mangé (une fois). Avant, je mangeais toujours du riz (habitude).", "Imparfait = habitude ; passé composé = une fois."),
            t("« Ils parlaient » : le -aient ne se prononce pas comme il s'écrit ! « Il était » (✗ il étais).", "« Il était » (✗ il étais).")
        ),
        listOf(
            w("autrefois", "dans le passé", "tuma kɔrɔ"), w("avant", "à un moment passé", "folo"), w("souvent", "beaucoup de fois", "tuma caman"),
            w("toujours", "tout le temps", "tuma bɛɛ"), w("d'habitude", "comme on fait tous les jours"), w("parfois", "quelquefois"),
            w("chaque jour", "tous les jours", "don o don"), w("quand j'étais petit", "dans mon enfance", "n tun bɛ denmisɛn")
        ),
        listOf(
            w("Quand j'étais petit, je jouais au foot.", "habitude dans le passé", "N tun bɛ denmisɛn, n tun bɛ futiballu tulon."),
            w("Il faisait très chaud.", "description", "Funteni tun ka bon."),
            w("Nous mangions du riz tous les jours.", "habitude (nous -ions)", "An tun bɛ malo dun don o don."),
            w("Ma mère travaillait au marché.", "habitude (il/elle -ait)", "N ba tun bɛ baara kɛ sugu la."),
            w("Vous étiez à l'école ?", "être à l'imparfait", "Aw tun bɛ kalanso la wa?")
        ),
        listOf(
            l(0, "Quand tu étais petit, tu habitais où ?"), l(1, "J'habitais au village avec mes grands-parents."),
            l(0, "Qu'est-ce que tu faisais chaque jour ?"), l(1, "Je jouais avec mes amis et j'aidais ma mère."),
            l(0, "C'était une belle vie !"), l(1, "Oui, il faisait toujours chaud et nous étions heureux.")
        ),
        listOf(
            q("Quand j'___ petit… (être)", listOf("étais", "était", "été"), 0, "Je → étais."),
            q("Nous ___ du riz chaque jour. (manger)", listOf("mangions", "mangeons", "mangaient"), 0, "Nous → -ions."),
            q("Il ___ chaud. (faire, description)", listOf("a fait", "faisait", "fera"), 1, "Description → imparfait."),
            q("Hier, j'___ du riz. (une fois)", listOf("ai mangé", "mangeais", "mangerai"), 0, "Une fois → passé composé.")
        )
    )

private fun fr12() =
    Chapter(
        "🔊", "Prononciation et liaisons", "Kumani (prononciation)",
        "Pour bien parler français, il faut savoir quelles lettres se prononcent et quand on fait la liaison entre deux mots.",
        "Ka faransikan fɔ ɲuman, i ka kan ka a lɔn sɛbɛnni dɔ tɛ fɔ ani liaison bɛ kɛ cogo di.",
        listOf(
            t("Les consonnes finales ne se prononcent souvent pas : petit [peti], grand [grã], vous [vu], ils parlent [il parl].", "Consonne laban tɛ fɔ tuma caman : petit, grand, vous."),
            t("Sons à bien distinguer : é (été), è (mère), ou (vous), u (tu), on / an / in (bon, dans, vin).", "é, è, ou, u, on, an, in."),
            t("Liaison : on prononce la consonne finale devant une voyelle : les amis [lez ami], vous avez [vuz ave], un ami [œ̃n ami].", "Liaison : les amis [lez ami], vous avez.")
        ),
        listOf(
            t("« Ils parlent » : on n'entend pas -ent. « Les enfants » : on entend le z de la liaison, mais pas de liaison après « et » : un homme et une femme.", "« Ils parlent » : -ent tɛ fɔ."),
            t("Le « h » ne se prononce pas : l'homme, l'hôtel. Entraîne-toi en répétant lentement, puis plus vite.", "h tɛ fɔ : l'homme.")
        ),
        listOf(
            w("les amis", "[lez ami] : liaison en z", "teriw"), w("vous avez", "[vuz ave] : liaison en z"), w("un enfant", "[œ̃n ɑ̃fɑ̃] : liaison en n"),
            w("petit", "le t final ne se prononce pas"), w("grand", "le d final ne se prononce pas"), w("heureux", "le h est muet"),
            w("beaucoup", "[boku] : le p final est muet"), w("parlent", "[parl] : -ent muet")
        ),
        listOf(
            w("Les amis arrivent.", "liaison : les-z-amis", "Teriw bɛ na."),
            w("Vous avez un enfant ?", "liaison : vous-z-avez", "Den bɛ aw fɛ wa?"),
            w("Ils parlent français.", "-ent muet", "U bɛ faransikan fɔ."),
            w("Un petit homme et une grande femme.", "pas de liaison après et", "Cɛ fitinin ni muso bon."),
            w("Les chaussettes de l'archiduchesse sont-elles sèches ?", "virelangue pour s'entraîner", "Fɔli kɛ ka teli.")
        ),
        listOf(
            l(0, "Vous avez des enfants ?"), l(1, "Oui, j'ai deux enfants."), l(0, "Ils habitent ici ?"),
            l(1, "Oui, ils habitent à Bamako avec leurs amis."), l(0, "C'est très bien !")
        ),
        listOf(
            q("« Les amis » : on prononce…", listOf("le ami", "lez ami", "les-s ami"), 1, "Liaison en z."),
            q("« Ils parlent » : -ent…", listOf("se prononce", "ne se prononce pas", "se prononce « ant »"), 1, "-ent est muet à la fin d'un verbe."),
            q("Le h de « l'homme » :", listOf("est muet", "se prononce fort", "devient k"), 0, "Le h est muet."),
            q("Pas de liaison après :", listOf("les", "et", "vous"), 1, "Jamais après « et ».")
        )
    )

private fun fr13() =
    Chapter(
        "✉️", "Écrire un message et une lettre", "Cakɛda ani bataki sɛbɛnni",
        "Pour bien écrire en français, il faut savoir faire un message poli : salutation, corps du message, formule de fin, signature.",
        "Ka faransikan sɛbɛn ɲuman, i ka kan ka cakɛda ɲuman kɛ : fo, ko fɔ, kuncɛ ni politesse, tɔgɔ.",
        listOf(
            t("Structure : 1) salutation (Bonjour Madame, Cher Moussa), 2) le sujet (Je vous écris pour…), 3) la demande ou l'info, 4) formule de fin (Cordialement), 5) signature.", "1) fo, 2) ko fɔ, 3) ɲini, 4) kuncɛ, 5) tɔgɔ."),
            t("Formules utiles : Je vous remercie d'avance. Je reste à votre disposition. Pourriez-vous me répondre ? Veuillez trouver ci-joint…", "Je vous remercie d'avance. Pourriez-vous… ?"),
            t("Entre amis (SMS) : Salut ! Ça va ? À demain ! Avec un chef ou un client : Bonjour Monsieur, Cordialement.", "Teri : Salut ! Kuntigi : Bonjour Monsieur.")
        ),
        listOf(
            t("« Salut » (familier) ≠ « Bonjour Madame » (poli). Avec une personne qu'on respecte, on écrit « vous », pas « tu ».", "Salut = teri. Bonjour Madame = mɔgɔ kɔrɔba."),
            t("« Je veux savoir… » ✗ (trop direct) → « Je voudrais savoir si… » ✓. Relis toujours : accents, majuscules, points.", "« Je voudrais savoir… » ɲuman ka tɛmɛ « Je veux ».")
        ),
        listOf(
            w("objet", "le sujet du message"), w("cordialement", "formule de fin polie", "ni jɔrɔ"), w("merci d'avance", "je remercie avant la réponse"),
            w("Madame / Monsieur", "formules de politesse"), w("ci-joint", "joint au message"), w("rendez-vous", "heure et lieu pour se voir", "ɲɔgɔn sigi"),
            w("demande", "ce qu'on veut obtenir", "ɲinini"), w("réponse", "ce qu'on répond", "jaabi")
        ),
        listOf(
            w("Bonjour Madame, je vous écris pour demander un rendez-vous.", "début d'un message poli", "I ni ce Madame, n bɛ sɛbɛn kɛ rendez-vous ɲini kama."),
            w("Je vous remercie d'avance de votre réponse.", "formule avant la fin", "N bɛ barika da i ye."),
            w("Veuillez trouver ci-joint mon document.", "joindre un fichier", "Sɛbɛn bɛ nin kɔnɔ."),
            w("Cordialement, Moussa Traoré.", "fin + signature", "Ni jɔrɔ, Moussa."),
            w("Salut Awa ! On se voit demain ?", "message entre amis", "Salut Awa ! An bɛna ɲɔgɔn ye sini wa?")
        ),
        listOf(
            l(0, "Je dois écrire à mon patron. Je commence comment ?"), l(1, "Écris : Bonjour Monsieur, je vous écris pour…"),
            l(0, "Et pour finir ?"), l(1, "Écris : Je vous remercie d'avance. Cordialement, puis ton nom."),
            l(0, "Merci, je relis pour vérifier les accents.")
        ),
        listOf(
            q("Début poli d'un message :", listOf("Salut !", "Bonjour Madame,", "Yo !"), 1, "Bonjour Madame."),
            q("Fin polie :", listOf("Cordialement,", "À plus", "Bisous"), 0, "Cordialement."),
            q("Poli pour demander :", listOf("Je veux un rendez-vous.", "Je voudrais un rendez-vous.", "Donne-moi un rendez-vous."), 1, "Je voudrais."),
            q("Avec un chef on écrit :", listOf("tu", "vous", "toi"), 1, "Vous.")
        )
    )

private fun fr14() =
    Chapter(
        "🧰", "Le travail et la vie quotidienne", "Baara ani ɲɛnamaya",
        "Tu apprends le vocabulaire du travail et à parler de ta journée, utile à l'oral comme à l'écrit.",
        "I bɛna baara kumaw kalan ani ka i ka don kuma.",
        listOf(
            t("Dire son métier sans article : Je suis vendeur. Je suis chauffeur. Avec un adjectif : C'est un bon vendeur.", "Je suis vendeur (article tɛ)."),
            t("Dire ses horaires : Je travaille de huit heures à dix-sept heures. Je commence à… et je finis à…", "Je travaille de huit heures à dix-sept heures."),
            t("Raconter sa journée dans l'ordre : d'abord, ensuite, puis, enfin.", "d'abord, ensuite, puis, enfin.")
        ),
        listOf(
            t("« Je suis un vendeur » ✗ → « Je suis vendeur » ✓ (pas d'article devant un métier). Au contraire en anglais : « I am a seller ».", "« Je suis un vendeur » ✗ → « Je suis vendeur »."),
            t("« Je travaille à mon compte » = je suis mon propre patron. « Je suis en congé » = je ne travaille pas aujourd'hui.", "à mon compte = n yɛrɛ ka baara.")
        ),
        listOf(
            w("le travail", "l'activité qu'on fait pour gagner de l'argent", "baara"), w("le patron", "le chef", "kuntigi"), w("le salaire", "l'argent du travail", "sara"),
            w("le client", "la personne qui achète", "sugulɛ"), w("l'horaire", "l'heure de début et de fin"), w("la réunion", "rencontre de travail"),
            w("le commerçant", "la personne qui vend", "sugufɛ"), w("le chauffeur", "celui qui conduit", "mobili ɲɛmɔgɔ")
        ),
        listOf(
            w("Je suis commerçant.", "métier sans article", "N ye sugufɛ ye."),
            w("Je travaille de huit heures à dix-sept heures.", "horaires", "N bɛ baara kɛ lɛrɛ segin ka se lɛrɛ tan ni wolonwula ma."),
            w("D'abord, je prépare le marché, ensuite je vends.", "ordre des actions", "Fɔlɔ n bɛ sugu labɛn, o kɔ n bɛ feere kɛ."),
            w("Mon patron est très gentil.", "parler du patron", "N ka kuntigi ka ɲi kosɛbɛ."),
            w("Je suis en congé aujourd'hui.", "ne pas travailler", "N tɛ baara kɛ bi.")
        ),
        listOf(
            l(0, "Quel est ton métier ?"), l(1, "Je suis commerçant. Je vends du riz au marché."), l(0, "Tu travailles de quelle heure à quelle heure ?"),
            l(1, "De huit heures à dix-sept heures. D'abord je prépare le marché, ensuite je vends."), l(0, "C'est un beau métier !")
        ),
        listOf(
            q("Phrase correcte :", listOf("Je suis un vendeur.", "Je suis vendeur.", "Je suis le vendeur."), 1, "Pas d'article devant le métier."),
            q("« Client » =", listOf("celui qui vend", "celui qui achète", "le chef"), 1, "Le client achète."),
            q("Pour raconter dans l'ordre :", listOf("d'abord, ensuite, enfin", "donc, mais, car", "hier, demain"), 0, "Mots de l'ordre."),
            q("Horaire correct :", listOf("de huit heures à dix-sept heures", "à huit heures jusqu'à dix-sept", "de huit à dix-sept à heures"), 0, "de … à …")
        )
    )

private fun fr15() =
    Chapter(
        "🔗", "Les pronoms : le, la, les, lui, leur, y, en", "Pronom : le, la, lui, y, en",
        "Les pronoms évitent de répéter les mots. Ils sont très utilisés à l'oral et font parler comme un vrai francophone. Dans ce grand chapitre, tu apprends à remplacer un nom par le, la, les (COD), lui, leur (COI), y (lieu) et en (quantité).",
        "Pronom bɛ kuma bɛ dɔ bɔ kuma kɔnɔ walasa a kana segin. Nin chapitre bɛ kalan le, la, les, lui, leur, y, en la.",
        listOf(
            t("COD (on voit / on regarde quelqu'un ou quelque chose) : le (masculin), la (féminin), les (pluriel), l' devant voyelle. Je vois Moussa → Je le vois. Je mange la mangue → Je la mange. J'achète les livres → Je les achète.", "COD : le, la, les. Je le vois. Je la mange."),
            t("COI (on parle à, on donne à, on répond à quelqu'un) : lui (à lui / à elle), leur (à eux / à elles). Je parle à Awa → Je lui parle. Je réponds aux clients → Je leur réponds.", "COI : lui, leur. Je lui parle. Je leur réponds."),
            t("y remplace un lieu ou « à + chose » : Je vais à Bamako → J'y vais. Je pense à mon examen → J'y pense.", "y = lieu walima « à + chose »."),
            t("en remplace « de + chose » ou une quantité : Je viens de Ségou → J'en viens. J'ai deux frères → J'en ai deux. Tu veux du riz ? → Oui, j'en veux.", "en = « de + chose » walima hakɛ."),
            t("Place : devant le verbe (Je le vois). Au passé composé : devant l'auxiliaire (Je l'ai vu). À l'impératif affirmatif : après le verbe (Donne-le-moi). À l'impératif négatif : devant (Ne le donne pas).", "Pronom sigi verbe ɲɛ : Je le vois. Je l'ai vu.")
        ),
        listOf(
            t("« Je vois le » ✗ → « Je le vois » ✓. « Je lui vois » ✗ → « Je le vois » ✓ (voir = COD, pas COI).", "« Je vois le » ✗ → « Je le vois »."),
            t("Avec parler, répondre, donner, écrire, téléphoner : on dit « à quelqu'un » → lui / leur. « Je lui parle » ✓ (✗ je le parle).", "parler, répondre, donner : lui / leur."),
            t("« J'ai deux enfants » → « J'en ai deux » : n'oublie pas « en » quand tu donnes un nombre sans répéter le nom. ✗ « J'ai deux ».", "« J'en ai deux » (✗ J'ai deux)."),
            t("Au passé composé le participe s'accorde avec le COD placé avant : « Les fleurs, je les ai cueillies. » « La lettre ? Je l'ai écrite. »", "Participe bɛ sɔn COD ye : Je l'ai écrite.")
        ),
        listOf(
            w("le", "il / ça (masculin) : je le vois"), w("la", "elle (féminin) : je la vois"), w("les", "eux / elles (pluriel) : je les vois"), w("lui", "à lui / à elle : je lui parle"),
            w("leur", "à eux / à elles : je leur parle"), w("y", "à cet endroit : j'y vais"), w("en", "de cela / une quantité : j'en veux"), w("me", "moi : il me parle"),
            w("te", "toi : je te vois"), w("nous", "nous : il nous aide"), w("vous", "vous : je vous remercie"), w("voir", "quelqu'un (COD)", "ye"),
            w("parler à", "quelqu'un (COI)", "kuma ni"), w("répondre à", "quelqu'un (COI)", "jaabi"), w("penser à", "quelque chose (y)", "miiri"), w("donner à", "quelqu'un (COI)", "di")
        ),
        listOf(
            w("Je le vois tous les jours.", "COD masculin : le", "N b'a ye don o don."),
            w("Je la connais bien.", "COD féminin : la", "N b'a lɔn ka ɲɛ."),
            w("Il les achète au marché.", "COD pluriel : les", "A bɛ u san sugu la."),
            w("Je lui téléphone ce soir.", "COI : lui", "N bɛna a wele bi su."),
            w("Je leur donne du riz.", "COI pluriel : leur", "N bɛ malo di u ma."),
            w("Tu vas au marché ? Oui, j'y vais.", "y = lieu", "I bɛ taa sugu la wa? Awɔ, n bɛ taa yen."),
            w("Tu as des frères ? J'en ai trois.", "en = quantité", "Balimaw bɛ i fɛ wa? U saba bɛ n fɛ."),
            w("Je l'ai vu hier.", "pronom + auxiliaire", "N ye a ye kunu."),
            w("Donne-le-moi, s'il te plaît.", "impératif affirmatif", "A di n ma."),
            w("Ne les oublie pas !", "impératif négatif", "I kana u kɛlɛ !")
        ),
        listOf(
            l(0, "Tu connais Awa ?"), l(1, "Oui, je la connais depuis deux ans."), l(0, "Tu lui parles souvent ?"),
            l(1, "Oui, je lui téléphone chaque semaine."), l(0, "Tu as acheté les livres ?"), l(1, "Oui, je les ai achetés hier."),
            l(0, "Tu vas au marché demain ?"), l(1, "Oui, j'y vais le matin."), l(0, "Tu veux du riz ?"),
            l(1, "Oui, j'en veux un peu, merci."), l(0, "Donne-moi ton cahier."), l(1, "Voilà, je te le donne.")
        ),
        listOf(
            q("Je ___ vois. (Moussa)", listOf("le", "lui", "y"), 0, "Voir quelqu'un = COD : le."),
            q("Je ___ parle. (Awa)", listOf("la", "lui", "en"), 1, "Parler à quelqu'un : lui."),
            q("Tu vas à Bamako ? Oui, j'___ vais.", listOf("en", "y", "le"), 1, "Lieu : y."),
            q("Tu as des enfants ? Oui, j'___ ai deux.", listOf("y", "en", "les"), 1, "Quantité : en."),
            q("Les livres ? Je ___ ai achetés.", listOf("les", "leur", "lui"), 0, "COD pluriel : les (l'ai achetés)."),
            q("Impératif : « ___ le-moi. » (donner)", listOf("Donne", "Donnes", "Donner"), 0, "Impératif du 1er groupe : donne."),
            q("Je ___ réponds. (les clients)", listOf("les", "leur", "y"), 1, "Répondre à : leur."),
            q("Phrase correcte :", listOf("Je vois le.", "Je le vois.", "Je vois lui."), 1, "Pronom devant le verbe.")
        )
    )

private fun fr16() =
    Chapter(
        "🌈", "Le conditionnel et le subjonctif", "Conditionnel ni subjonctif",
        "Le conditionnel sert à être poli (je voudrais), à rêver (si j'avais de l'argent, j'achèterais) et à donner un conseil (tu devrais). Le subjonctif s'utilise après certaines expressions (il faut que, pour que). Ces deux temps font parler plus poliment et mieux.",
        "Conditionnel bɛ kuma ni politesse ye (je voudrais). Subjonctif bɛ kɛ « il faut que » kɔ.",
        listOf(
            t("Conditionnel présent = radical du futur + terminaisons de l'imparfait : je parlerais, tu parlerais, il parlerait, nous parlerions, vous parleriez, ils parleraient.", "Conditionnel = futur radical + ais, ais, ait, ions, iez, aient."),
            t("Politesse : Je voudrais un café. J'aimerais savoir… Pourriez-vous m'aider ? Il faudrait partir. Tu devrais te reposer. (conseil)", "Je voudrais… Pourriez-vous… Tu devrais…"),
            t("Hypothèse : si + imparfait → conditionnel. Si j'avais de l'argent, j'achèterais une maison. Si tu venais, nous mangerions ensemble.", "si + imparfait → conditionnel."),
            t("Subjonctif présent après : il faut que, pour que, afin que, bien que, avant que. Il faut que je parte. Je travaille pour que ma famille vive bien.", "il faut que, pour que, bien que, avant que."),
            t("Formes irrégulières : être → que je sois / que nous soyons ; avoir → que j'aie ; aller → que j'aille ; faire → que je fasse ; pouvoir → que je puisse ; vouloir → que je veuille.", "sois, aie, aille, fasse, puisse, veuille.")
        ),
        listOf(
            t("« Si j'aurais de l'argent » ✗ → « Si j'avais de l'argent » ✓. Après « si » : jamais de conditionnel.", "si kɔ conditionnel tɛ."),
            t("« Il faut que je vais » ✗ → « Il faut que j'aille » ✓. « Il faut que tu fais » ✗ → « que tu fasses » ✓.", "« il faut que » kɔ subjonctif."),
            t("« Je veux un café » est direct ; « Je voudrais un café, s'il vous plaît » est poli. À l'écrit comme à l'oral, préfère le conditionnel.", "Je voudrais ka ɲi ka tɛmɛ Je veux kan.")
        ),
        listOf(
            w("je voudrais", "politesse : je veux, mais poli", "n b'a fɛ"), w("j'aimerais", "politesse : j'aime, mais poli"), w("pourriez-vous", "demande très polie"), w("il faudrait", "conseil : il serait nécessaire"),
            w("tu devrais", "conseil : il vaut mieux que tu…"), w("si", "introduit une condition", "ni"), w("à condition que", "uniquement si (subjonctif)"), w("il faut que", "obligation (subjonctif)"),
            w("pour que", "dans le but que (subjonctif)"), w("bien que", "même si (subjonctif)"), w("avant que", "avant le moment où (subjonctif)"), w("afin que", "pour que (subjonctif)"),
            w("que je sois", "subjonctif de être"), w("que j'aie", "subjonctif de avoir"), w("que j'aille", "subjonctif de aller"), w("que je fasse", "subjonctif de faire")
        ),
        listOf(
            w("Je voudrais un café, s'il vous plaît.", "politesse", "N b'a fɛ kafe, s'il vous plaît."),
            w("Pourriez-vous m'aider ?", "demande polie", "I bɛ se ka n dɛmɛ wa?"),
            w("Tu devrais te reposer.", "conseil", "I ka kan ka lafiya."),
            w("Si j'avais de l'argent, j'achèterais une maison.", "hypothèse", "Ni wari tun bɛ n fɛ, n tun bɛna so san."),
            w("Si tu venais, nous mangerions ensemble.", "hypothèse", "Ni i nana, an tun bɛna dumuni kɛ ɲɔgɔn fɛ."),
            w("Il faut que je parte maintenant.", "subjonctif de partir", "N ka kan ka taa sisan."),
            w("Il faut que tu fasses tes devoirs.", "subjonctif de faire", "I ka kan ka i ka baara kɛ."),
            w("Je travaille pour que ma famille vive bien.", "but (pour que)", "N bɛ baara kɛ walasa n ka denbaya ka ɲɛ."),
            w("Bien qu'il soit fatigué, il travaille.", "opposition (bien que)", "O bɛɛ n'a sɛgɛnnen don a bɛ baara kɛ."),
            w("Je voudrais que tu viennes demain.", "vouloir que + subjonctif", "N b'a fɛ i ka na sini.")
        ),
        listOf(
            l(0, "Bonjour Madame, je voudrais un renseignement."), l(1, "Bien sûr. Pourriez-vous préciser votre question ?"),
            l(0, "Je voudrais savoir où je pourrais acheter un billet."), l(1, "Il faut que vous alliez à la gare routière."),
            l(0, "Et s'il y avait trop de monde ?"), l(1, "Si vous arriviez tôt, vous attendriez moins."),
            l(0, "Vous avez raison. Il faut que je parte avant sept heures."), l(1, "C'est mieux. Bien qu'il y ait beaucoup de monde, les bus sont nombreux."),
            l(0, "Merci beaucoup pour votre aide."), l(1, "Avec plaisir. Bon voyage !")
        ),
        listOf(
            q("Poli pour demander :", listOf("Je veux un café.", "Je voudrais un café.", "Donne un café."), 1, "Conditionnel : je voudrais."),
            q("Si j'___ de l'argent, j'achèterais une maison.", listOf("aurais", "avais", "ai"), 1, "Si + imparfait."),
            q("Il faut que je ___ . (aller)", listOf("vais", "aille", "irai"), 1, "Subjonctif : aille."),
            q("Il faut que tu ___ ton travail. (faire)", listOf("fais", "fasses", "feras"), 1, "Subjonctif : fasses."),
            q("Tu ___ te reposer. (conseil)", listOf("devrais", "dois pas", "devais"), 0, "Conseil : devrais."),
            q("Je travaille pour que ma famille ___ bien. (vivre)", listOf("vit", "vive", "vivra"), 1, "Pour que + subjonctif."),
            q("Si tu venais, nous ___ ensemble.", listOf("mangerions", "mangerons", "mangeons"), 0, "Conditionnel."),
            q("Bien qu'il ___ fatigué, il travaille.", listOf("est", "soit", "sera"), 1, "Bien que + subjonctif.")
        )
    )

private fun fr17() =
    Chapter(
        "🗣️", "Les connecteurs et donner son avis", "Connecteur ni i ka miiri fɔli",
        "Pour parler et écrire comme une personne qui maîtrise le français, il faut relier les idées et donner son avis avec des mots comme mais, donc, car, pourtant, d'abord, ensuite. Ce grand chapitre t'aide à faire un petit exposé, une opinion ou un texte organisé.",
        "Ka kuma ɲuman, i ka kan ka ideew ɲɔgɔn don ni connecteur ye : mais, donc, car, d'abord, ensuite.",
        listOf(
            t("Ajouter : et, de plus, aussi, en plus. Opposer : mais, pourtant, cependant, par contre, alors que. Expliquer : parce que, car, puisque, en effet. Conclure : donc, c'est pourquoi, en conclusion.", "et, mais, parce que, donc."),
            t("Organiser : d'abord / premièrement, ensuite / deuxièmement, puis, enfin / pour finir. Donner un exemple : par exemple, comme.", "d'abord, ensuite, puis, enfin."),
            t("Donner son avis : à mon avis, je pense que, je trouve que, selon moi. Être d'accord : je suis d'accord, tu as raison. Ne pas être d'accord : je ne suis pas d'accord, je ne pense pas que…", "à mon avis, je pense que, je suis d'accord."),
            t("Construire un texte en 4 parties : introduction (sujet), idée 1 (+ exemple), idée 2 (+ exemple), conclusion (mon avis).", "4 pas : daminɛ, ideew fila, kuncɛ.")
        ),
        listOf(
            t("« car » ne commence pas une phrase (✗ Car il pleut, je reste) → « parce que » ou « puisque » peuvent commencer. « Je reste, car il pleut » ✓.", "car ma kan ka daminɛ."),
            t("« donc » = résultat (Il pleut, donc je reste). « alors » est plus familier à l'écrit. Évite de répéter « et puis, et puis… » : varie avec d'abord, ensuite, enfin.", "donc = résultat."),
            t("Après « je ne pense pas que », on utilise le subjonctif : « Je ne pense pas qu'il vienne. » Mais après « je pense que » : indicatif (« Je pense qu'il vient »).", "je ne pense pas que + subjonctif.")
        ),
        listOf(
            w("mais", "pour opposer", "nka"), w("donc", "résultat, conséquence"), w("car", "explication (au milieu)"), w("parce que", "explication (début ou milieu)", "katuguni"),
            w("pourtant", "malgré cela"), w("cependant", "mais (plus écrit)"), w("par contre", "au contraire (oral)"), w("d'abord", "en premier"),
            w("ensuite", "après"), w("puis", "après, ensuite"), w("enfin", "en dernier"), w("par exemple", "pour illustrer"),
            w("à mon avis", "selon moi", "n ka miiri la"), w("je suis d'accord", "j'approuve"), w("en conclusion", "pour finir"), w("en effet", "confirme ce qu'on vient de dire")
        ),
        listOf(
            w("Il pleut, donc je reste à la maison.", "conséquence", "Sanji bɛ na, o la n bɛ to so."),
            w("Je reste, car il pleut.", "cause (car)", "N bɛ to, katuguni sanji bɛ na."),
            w("J'aime le riz, mais je préfère le poisson.", "opposition", "N bɛ malo fɛ, nka n bɛ jɛgɛ fɛ ka tɛmɛ."),
            w("D'abord je me lève, ensuite je prie, enfin je pars au travail.", "ordre", "Fɔlɔ n bɛ lɔ, o kɔ n bɛ taa baara la."),
            w("À mon avis, l'école est très importante.", "donner son avis", "N ka miiri la, kalan nafa ka bon."),
            w("Je suis d'accord avec toi.", "accord", "N sɔnna i ye."),
            w("Je ne suis pas d'accord, car c'est trop cher.", "désaccord + cause", "N ma sɔn, katuguni a ka gɛlɛn."),
            w("Par exemple, dans mon village il y a une seule école.", "exemple", "Misali la, n ka dugu la kalanso kelen bɛ yen."),
            w("Il est fatigué, pourtant il travaille.", "opposition", "A sɛgɛnnen don, o bɛɛ n'a bɛ baara kɛ."),
            w("En conclusion, apprendre le français est utile.", "conclusion", "A kuncɛ la, faransikan kalan nafa ka bon.")
        ),
        listOf(
            l(0, "À ton avis, faut-il apprendre le français et l'anglais ?"), l(1, "Oui, à mon avis, c'est très utile."),
            l(0, "Pourquoi ?"), l(1, "D'abord, ça aide pour le travail. Ensuite, on peut voyager."),
            l(0, "Je suis d'accord, mais c'est difficile."), l(1, "C'est vrai, pourtant en pratiquant chaque jour on progresse."),
            l(0, "Tu as un exemple ?"), l(1, "Par exemple, moi, je lis dix minutes tous les soirs."),
            l(0, "Donc la clé, c'est la régularité."), l(1, "Exactement ! En conclusion, il faut pratiquer un peu chaque jour.")
        ),
        listOf(
            q("Il pleut, ___ je reste.", listOf("donc", "mais", "car"), 0, "Conséquence : donc."),
            q("Je reste ___ il pleut.", listOf("donc", "car", "pourtant"), 1, "Cause : car."),
            q("« Au contraire » (oral) :", listOf("par contre", "donc", "d'abord"), 0, "Par contre."),
            q("Premier mot pour organiser :", listOf("enfin", "d'abord", "ensuite"), 1, "D'abord."),
            q("Donner son avis :", listOf("À mon avis", "En effet", "Puis"), 0, "À mon avis."),
            q("Dernier mot pour organiser :", listOf("enfin", "d'abord", "puis"), 0, "Enfin."),
            q("Phrase correcte :", listOf("Car il pleut, je reste.", "Je reste, car il pleut.", "Je car reste il pleut."), 1, "Car au milieu."),
            q("Pour donner un exemple :", listOf("par exemple", "pourtant", "donc"), 0, "Par exemple.")
        )
    )

private fun fr18() =
    Chapter(
        "🧩", "Les verbes irréguliers et l'accord du participe", "Verbe irrégulier ni accord",
        "Ce grand chapitre donne 20 verbes irréguliers très utiles au présent et au participe passé, puis les règles d'accord du participe. Ce sont les points où l'on fait le plus de fautes à l'écrit.",
        "Nin chapitre bɛ verbe irrégulier 20 di, ani participe accord sariyaw.",
        listOf(
            t("Au présent, les verbes irréguliers changent beaucoup : aller (je vais, nous allons), faire (je fais, vous faites), pouvoir (je peux, ils peuvent), vouloir (je veux, ils veulent), venir (je viens, ils viennent), dire (je dis, vous dites), prendre (je prends, ils prennent).", "aller : je vais ; faire : je fais ; pouvoir : je peux."),
            t("Participes passés irréguliers à retenir : fait, pris, vu, dit, eu, été, pu, voulu, venu, su, dû, lu, écrit, mis, ouvert, reçu, connu, cru, bu.", "fait, pris, vu, dit, eu, été, pu, voulu."),
            t("Accord avec être : le participe s'accorde avec le sujet. Elle est allée. Ils sont partis. Nous sommes arrivées (si nous = des femmes).", "être : participe bɛ sɔn sujet ye."),
            t("Accord avec avoir : le participe ne s'accorde pas avec le sujet. Mais il s'accorde avec le COD s'il est placé AVANT le verbe : « Les fleurs que j'ai cueillies. » « Je l'ai vue. » (la = Awa).", "avoir : sujet ye ; COD ɲɛ la dɔrɔn."),
            t("Verbes pronominaux (se laver, se lever…) : auxiliaire être. Elle s'est lavée. Ils se sont levés.", "pronominal : être.")
        ),
        listOf(
            t("« J'ai allé » ✗ → « Je suis allé » ✓. « Ils ont partis » ✗ → « Ils sont partis » ✓.", "« J'ai allé » ✗ → « Je suis allé »."),
            t("« Vous faites » ✓ (✗ vous faisez). « Vous dites » ✓ (✗ vous disez). Ce sont les deux seuls verbes où « vous » ne finit pas par -ez.", "vous faites, vous dites."),
            t("« Elle a mangé » (pas d'accord, car le sujet « elle » n'est pas le COD). « La mangue qu'elle a mangée » (accord avec « la mangue », COD placé avant).", "mangée : COD ɲɛ la.")
        ),
        listOf(
            w("aller", "je vais · nous allons · allé", "taa"), w("faire", "je fais · vous faites · fait", "kɛ"), w("pouvoir", "je peux · ils peuvent · pu", "se"), w("vouloir", "je veux · ils veulent · voulu", "fɛ"),
            w("venir", "je viens · ils viennent · venu", "na"), w("dire", "je dis · vous dites · dit", "fɔ"), w("prendre", "je prends · ils prennent · pris", "ta"), w("voir", "je vois · ils voient · vu", "ye"),
            w("savoir", "je sais · ils savent · su", "lɔn"), w("devoir", "je dois · ils doivent · dû", "kan"), w("lire", "je lis · ils lisent · lu", "kalan"), w("écrire", "j'écris · ils écrivent · écrit", "sɛbɛn"),
            w("mettre", "je mets · ils mettent · mis", "da"), w("partir", "je pars · ils partent · parti", "bɔ"), w("sortir", "je sors · ils sortent · sorti", "bɔ"), w("ouvrir", "j'ouvre · ils ouvrent · ouvert", "da bɔ"),
            w("recevoir", "je reçois · ils reçoivent · reçu", "sɔrɔ"), w("connaître", "je connais · ils connaissent · connu", "lɔn"), w("croire", "je crois · ils croient · cru", "dɔnnɔ"), w("boire", "je bois · ils boivent · bu", "min")
        ),
        listOf(
            w("Je vais au marché et je fais les courses.", "aller et faire", "N bɛ taa sugu la ka sugu kɛ."),
            w("Vous faites du bon travail.", "vous faites (pas faisez)", "Aw bɛ baara ɲuman kɛ."),
            w("Elle est partie hier matin.", "être + accord (e)", "A bɔra kunu sɔgɔma."),
            w("Ils sont arrivés tard.", "être + accord (s)", "U sera ka kɔrɔ."),
            w("J'ai pris le bus et j'ai vu mon frère.", "avoir + participe", "N ye bus ta ka n balimakɛ ye."),
            w("La lettre que j'ai écrite est courte.", "accord avec COD avant", "Bataki n ye min sɛbɛn a surun."),
            w("Les mangues qu'elle a achetées sont mûres.", "accord avec COD avant", "Mangoro u ye min san u ka mɔgɔ."),
            w("Elle s'est levée tôt ce matin.", "pronominal + accord", "A lɔra ka teli bi sɔgɔma."),
            w("Je ne peux pas venir, je dois travailler.", "pouvoir et devoir", "N tɛ se ka na, n ka kan ka baara kɛ."),
            w("Tu veux savoir ? Je te dis tout.", "vouloir, savoir, dire", "I b'a fɛ ka lɔn wa? N bɛ a bɛɛ fɔ i ye.")
        ),
        listOf(
            l(0, "Tu es allé où hier ?"), l(1, "Je suis allé au marché. J'ai pris du riz."), l(0, "Et ta sœur, elle est venue ?"),
            l(1, "Oui, elle est venue avec moi. Elle a vu ses amies."), l(0, "Tu as lu ma lettre ?"), l(1, "Oui, je l'ai lue ce matin. Elle est très belle."),
            l(0, "Tu veux venir demain ?"), l(1, "Je veux bien, mais je dois travailler."), l(0, "Vous pouvez venir après le travail ?"),
            l(1, "Oui, nous pouvons venir à six heures."), l(0, "Parfait. Vous faites des gâteaux ?"), l(1, "Oui, nous les faisons ensemble.")
        ),
        listOf(
            q("Il ___ allé au marché.", listOf("a", "est"), 1, "Aller → être."),
            q("Elle est ___ hier. (partir)", listOf("parti", "partie", "partis"), 1, "Féminin singulier : partie."),
            q("Vous ___ du bon travail. (faire)", listOf("faisez", "faites", "faisent"), 1, "Vous faites."),
            q("La lettre que j'ai ___ . (écrire)", listOf("écrit", "écrite", "écrits"), 1, "COD « la lettre » avant : écrite."),
            q("Participe de « prendre » :", listOf("prendu", "pris", "prenu"), 1, "Prendre → pris."),
            q("Ils ___ arrivés tard.", listOf("ont", "sont", "est"), 1, "Arriver → être."),
            q("Elle s'est ___ tôt. (lever)", listOf("levé", "levée", "levés"), 1, "Pronominal accord : levée."),
            q("Participe de « voir » :", listOf("vu", "voyu", "voit"), 0, "Voir → vu.")
        )
    )

private fun fr19() =
    Chapter(
        "📍", "Les prépositions et les verbes + à / de", "Préposition ni verbe + à / de",
        "Les petits mots à, de, en, dans, chez, au, aux posent beaucoup de problèmes à l'écrit comme à l'oral. Ce grand chapitre t'apprend à choisir la bonne préposition pour les lieux, les pays et les verbes les plus courants.",
        "À, de, en, dans, chez, au bɛ fili caman bɔ. Nin chapitre bɛ i dɛmɛ ka sugandi ɲuman kɛ.",
        listOf(
            t("Villes : à (à Bamako, à Paris). Pays masculins : au (au Mali, au Sénégal, au Burkina Faso). Pays féminins (en -e) : en (en France, en Côte d'Ivoire, en Guinée). Pays pluriels : aux (aux États-Unis).", "Ville : à. Pays masculin : au. Pays féminin : en."),
            t("chez + personne : chez le médecin, chez ma mère, chez moi. dans + lieu fermé : dans la maison, dans le bus. sur + surface : sur la table. sous, devant, derrière, entre, près de, loin de.", "chez + mɔgɔ ; dans + yɔrɔ ; sur + surface."),
            t("Verbes + à : penser à, parler à, répondre à, téléphoner à, aider quelqu'un à, apprendre à, commencer à, réussir à. Verbes + de : parler de, avoir besoin de, avoir envie de, finir de, venir de, essayer de, se souvenir de, s'occuper de.", "penser à, parler à ; parler de, avoir besoin de."),
            t("Verbes SANS préposition (construction directe) : aimer, regarder, écouter, chercher, attendre, demander, payer. J'écoute la radio. Je cherche mes clés. J'attends le bus.", "aimer, regarder, écouter, chercher, attendre : préposition tɛ."),
            t("Contractions : à + le = au ; à + les = aux ; de + le = du ; de + les = des. Je vais au marché. Je viens du village. Je parle des enfants.", "à + le = au ; de + le = du.")
        ),
        listOf(
            t("« Je vais en Mali » ✗ → « Je vais au Mali » ✓. « J'habite à France » ✗ → « J'habite en France » ✓.", "✗ en Mali → au Mali."),
            t("« J'ai besoin ça » ✗ → « J'ai besoin de ça » ✓. « Je pense de toi » ✗ → « Je pense à toi » ✓. « Je parle avec lui » est correct à l'oral mais « Je lui parle » est mieux.", "✗ besoin ça → besoin de ça."),
            t("« J'écoute à la radio » ✗ → « J'écoute la radio » ✓. « J'attends pour le bus » ✗ → « J'attends le bus » ✓. « Je cherche pour mes clés » ✗ → « Je cherche mes clés » ✓.", "✗ écouter à ; ✗ attendre pour ; ✗ chercher pour.")
        ),
        listOf(
            w("à", "lieu précis ou direction : à Bamako"), w("au", "à + le : au Mali, au marché"), w("aux", "à + les : aux États-Unis"), w("en", "pays féminin : en France"),
            w("chez", "dans la maison de quelqu'un : chez moi"), w("dans", "à l'intérieur : dans la maison"), w("sur", "au-dessus, en contact : sur la table"), w("sous", "en dessous : sous le lit"),
            w("devant", "en face / avant : devant la porte"), w("derrière", "à l'arrière : derrière l'école"), w("près de", "pas loin de : près du marché"), w("loin de", "pas près : loin du village"),
            w("penser à", "avoir dans l'esprit : je pense à toi"), w("parler de", "au sujet de : je parle de lui"), w("avoir besoin de", "nécessité : j'ai besoin d'aide"), w("venir de", "provenance : je viens du village"),
            w("finir de", "terminer : j'ai fini de manger"), w("commencer à", "débuter : je commence à comprendre"), w("essayer de", "tenter : j'essaie de parler"), w("s'occuper de", "prendre soin de : je m'occupe de ma sœur")
        ),
        listOf(
            w("Je vais au Mali et ma sœur va en France.", "pays masculin et féminin", "N bɛ taa Mali, n balimamuso bɛ taa Faransi."),
            w("J'habite à Bamako, chez mon oncle.", "ville et chez", "N sigilen bɛ Bamako, n ka fa dɔgɔkɛ fɛ."),
            w("Le livre est sur la table, sous le cahier.", "sur / sous", "Gafe bɛ tabali kan."),
            w("Je pense à mon examen et j'ai besoin de repos.", "penser à / avoir besoin de", "N bɛ miiri n ka examen na."),
            w("J'écoute la radio et j'attends le bus.", "construction directe", "N bɛ radio lamɛn."),
            w("Je viens du marché et je parle des prix.", "venir de / parler de", "N bɔra sugu la."),
            w("Elle commence à comprendre le français.", "commencer à", "A bɛ daminɛ ka faransikan faamu."),
            w("Il essaie de finir son travail.", "essayer de", "A bɛ a ka baara ban kɔrɔ."),
            w("Nous nous occupons de nos parents.", "s'occuper de", "An bɛ an ka bamaw lakana."),
            w("Il est devant l'école, près de la mosquée.", "devant / près de", "A bɛ kalanso ɲɛfɛ.")
        ),
        listOf(
            l(0, "Tu vas où demain ?"), l(1, "Je vais chez le médecin, puis au marché."), l(0, "Tu habites toujours à Bamako ?"),
            l(1, "Oui, mais ma sœur habite en France."), l(0, "Tu penses à voyager aussi ?"), l(1, "Oui, j'ai envie de voir la France."),
            l(0, "Tu as besoin d'un visa ?"), l(1, "Oui, je dois m'occuper de mes papiers."), l(0, "Tu écoutes la radio pour apprendre le français ?"),
            l(1, "Oui, j'écoute les nouvelles et je commence à comprendre."), l(0, "Bravo ! Tu viens du village, non ?"), l(1, "Oui, je viens de Ségou, près du fleuve.")
        ),
        listOf(
            q("Je vais ___ Mali.", listOf("en", "au", "à"), 1, "Mali est masculin : au."),
            q("Elle habite ___ France.", listOf("en", "au", "à la"), 0, "France est féminin : en."),
            q("J'ai besoin ___ aide.", listOf("à", "d'", "en"), 1, "Avoir besoin de."),
            q("Je pense ___ toi.", listOf("à", "de", "pour"), 0, "Penser à."),
            q("J'écoute ___ radio.", listOf("à la", "la", "de la"), 1, "Écouter sans préposition."),
            q("Je vais ___ médecin. (chez)", listOf("chez le", "au", "dans le"), 0, "Chez + personne."),
            q("Je viens ___ marché.", listOf("au", "du", "en"), 1, "De + le = du."),
            q("J'attends ___ bus.", listOf("pour le", "le", "à le"), 1, "Attendre sans préposition.")
        )
    )

private fun fr20() =
    Chapter(
        "🎭", "Les registres : familier, courant, soutenu", "Kuma cogo : familier, courant, soutenu",
        "On ne parle pas de la même façon à un ami, à un client ou à un directeur. Ce grand chapitre t'apprend les trois registres du français (familier, courant, soutenu) pour choisir le bon mot au bon moment, à l'oral comme à l'écrit.",
        "An t'a kuma cogo kelen fɛ ni teri, sugulɛ ani kuntigi ye. Nin chapitre bɛ registre saba kalan.",
        listOf(
            t("Familier : entre amis, en famille (bouffer, boulot, mec). Courant : tous les jours, avec tout le monde (manger, travail, homme). Soutenu : à l'écrit formel, discours (se restaurer, emploi, monsieur).", "familier = teri ; courant = bɛɛ ; soutenu = écrit formel."),
            t("Familier à l'oral : « T'as vu ? » « Je sais pas. » « On y va ! » « Ça va pas ? ». Courant : « Tu as vu ? » « Je ne sais pas. » « Nous y allons. ». À l'écrit, on garde ne … pas et on écrit tous les mots.", "T'as vu ? → Tu as vu ? ; Je sais pas → Je ne sais pas."),
            t("Choisis ton registre selon : la personne (ami / chef / client), le lieu (marché / bureau / école), le moyen (SMS / lettre / discours).", "Sugandi : mɔgɔ, yɔrɔ, cogo."),
            t("Abréviations SMS (slt, bjr, pk, dsl, mdr) : seulement entre amis. Jamais dans un mail pour un chef ou une lettre.", "slt, bjr : teri dɔrɔn.")
        ),
        listOf(
            t("« Salut Monsieur le directeur » ✗ → « Bonjour Monsieur le directeur » ✓. « Je veux voir le patron » ✗ (trop direct) → « Je voudrais voir le directeur, s'il vous plaît » ✓.", "Salut → Bonjour (kuntigi ye)."),
            t("Familier ≠ faux : « bagnole » est correct entre amis, mais à un entretien on dit « voiture ». Tout dépend de la situation.", "Familier ma jugu, nka a yɔrɔ ka kan."),
            t("« Tu » avec un ami ; « vous » avec un client, un chef, une personne âgée. Se tromper de « tu / vous » peut vexer.", "tu = teri ; vous = mɔgɔ kɔrɔba.")
        ),
        listOf(
            w("la voiture", "courant (familier : la bagnole)"), w("le travail", "courant (familier : le boulot ; soutenu : l'emploi)"), w("manger", "courant (familier : bouffer ; soutenu : se restaurer)"), w("l'argent", "courant (familier : le fric ; soutenu : les fonds)"),
            w("un homme", "courant (familier : un mec ; soutenu : un monsieur)"), w("un enfant", "courant (familier : un gamin)"), w("très bien", "courant (familier : super, génial)"), w("fatigué", "courant (familier : crevé ; soutenu : épuisé)"),
            w("partir", "courant (familier : se tirer ; soutenu : s'en aller)"), w("parler", "courant (familier : causer ; soutenu : s'exprimer)"), w("un problème", "courant (familier : un souci ; soutenu : une difficulté)"), w("pas mal", "familier : assez bien"),
            w("Salut !", "familier : entre amis"), w("Bonjour", "courant : avec tout le monde"), w("Bonsoir Madame", "courant / soutenu : poli"), w("Veuillez agréer…", "soutenu : fin de lettre formelle")
        ),
        listOf(
            w("T'as faim ? On mange ensemble !", "familier", "Kɔngɔ bɛ i la wa? An ka dumuni kɛ ɲɔgɔn fɛ!"),
            w("Tu as faim ? Nous mangeons ensemble.", "courant", "Kɔngɔ bɛ i la wa? An bɛ dumuni kɛ ɲɔgɔn fɛ."),
            w("Je sais pas où est mon boulot.", "familier", "N t'a lɔn n ka baara bɛ min."),
            w("Je ne sais pas où est mon travail.", "courant", "N t'a lɔn n ka baara bɛ min."),
            w("Bonjour Monsieur, je voudrais prendre rendez-vous.", "courant poli", "I ni ce, n b'a fɛ ka rendez-vous ta."),
            w("Je vous prie de bien vouloir m'excuser.", "soutenu", "N b'i deli i k'a yafa n ma."),
            w("Ce mec est super sympa.", "familier", "O cɛ in ka ɲi kosɛbɛ."),
            w("Cet homme est très gentil.", "courant", "O cɛ in ka ɲi kosɛbɛ."),
            w("Dsl, j'arrive pas, j'ai un souci.", "SMS familier", "Yafa, n tɛ se ka na."),
            w("Je suis désolé, je ne peux pas venir, j'ai un problème.", "courant", "Yafa, n tɛ se ka na.")
        ),
        listOf(
            l(0, "Salut Moussa ! Ça va ?"), l(1, "Ça va, et toi ? Tu fais quoi ?"), l(0, "Je vais voir le directeur pour mon boulot."),
            l(1, "Dis « Bonjour Monsieur » et pas « Salut », hein !"), l(0, "Tu as raison. Que dois-je dire ?"), l(1, "Dis : « Bonjour Monsieur, je voudrais vous parler de mon travail. »"),
            l(0, "Et à la fin ?"), l(1, "Dis : « Je vous remercie. Bonne journée, Monsieur. »"), l(0, "Et si je suis avec toi ?"),
            l(1, "Là, tu peux dire « Salut, à plus ! » sans problème."), l(0, "Merci, c'est clair maintenant."), l(1, "Avec plaisir ! Pratique chaque jour.")
        ),
        listOf(
            q("« Bouffer » est…", listOf("familier", "soutenu", "faux"), 0, "Bouffer = familier."),
            q("À un directeur, on dit :", listOf("Salut !", "Bonjour Monsieur.", "Yo !"), 1, "Bonjour Monsieur."),
            q("Courant :", listOf("Je sais pas.", "Je ne sais pas.", "Chais pas."), 1, "Je ne sais pas."),
            q("« Le fric » signifie :", listOf("l'argent", "la voiture", "le travail"), 0, "Le fric = l'argent."),
            q("Avec un client, on dit :", listOf("tu", "vous", "toi"), 1, "Vous."),
            q("Dans un mail à un chef, on évite :", listOf("Bonjour Monsieur", "slt", "Cordialement"), 1, "Slt est familier."),
            q("« Se restaurer » est…", listOf("soutenu", "familier", "SMS"), 0, "Se restaurer = soutenu."),
            q("Poli pour demander :", listOf("Je voudrais voir le directeur.", "Je veux voir le patron.", "Où il est le chef ?"), 0, "Conditionnel poli.")
        )
    )

private fun fr21() =
    Chapter(
        "📖", "Raconter une histoire (le récit)", "Ka tulon fɔ (récit)",
        "Savoir raconter une histoire, un conte ou ce qui s'est passé, c'est utiliser ensemble l'imparfait (le décor), le passé composé (les actions) et des mots qui organisent le récit : il était une fois, un jour, soudain, ensuite, finalement. Ce grand chapitre t'apprend à raconter comme un vrai conteur.",
        "Ka tulon walima fɛn kɛra cogo min fɔ, i bɛ imparfait (dɔnkili), passé composé (kɛwalew) ni kuma labɛnnenw fara ɲɔgɔn kan.",
        listOf(
            t("Plan d'un récit : 1) situation de départ (qui, où, quand → imparfait) ; 2) élément déclencheur (un jour… → passé composé) ; 3) péripéties (soudain, alors, ensuite) ; 4) fin (finalement) ; 5) morale (dans un conte).", "5 pas : daminɛ, ko kura, ko caman, laban, morale."),
            t("Imparfait = le décor et les habitudes : Il était une fois un lièvre qui habitait dans la forêt. Il était petit mais très rusé. Passé composé = les actions : Un jour, il a rencontré un lion.", "Imparfait = décor ; passé composé = action."),
            t("Mots du récit : il était une fois, un jour, ce jour-là, soudain, tout à coup, alors, ensuite, puis, pendant ce temps, finalement, à la fin, depuis ce jour.", "il était une fois, un jour, soudain, ensuite, finalement."),
            t("Dialogues : on met un tiret ou des guillemets : « Bonjour, dit le lièvre. » Verbes pour dire : dit, répondit, demanda, cria, murmura.", "dit, répondit, demanda, cria.")
        ),
        listOf(
            t("« Un jour, il rencontrait un lion » ✗ → « Un jour, il a rencontré un lion » ✓ (action précise = passé composé). « Il a été petit » ✗ → « Il était petit » ✓ (description = imparfait).", "Action = passé composé ; description = imparfait."),
            t("En bambara on raconte souvent avec « Tuma dɔ la… ». En français on dit « Un jour… » ou « Il était une fois… ». Garde la même idée.", "« Tuma dɔ la » = « Un jour »."),
            t("La morale se dit au présent : « Moralité : il vaut mieux réfléchir avant d'agir. »", "Morale : présent.")
        ),
        listOf(
            w("il était une fois", "début d'un conte", "tuma dɔ la"), w("un jour", "un moment précis dans le passé", "don dɔ"), w("ce jour-là", "ce jour précis"), w("soudain", "tout à coup, d'un seul coup", "ɲɛɲɛ"),
            w("alors", "à ce moment, par conséquent"), w("ensuite", "après", "o kɔ"), w("pendant ce temps", "au même moment"), w("finalement", "à la fin", "a laban na"),
            w("depuis ce jour", "à partir de ce jour"), w("la morale", "la leçon de l'histoire"), w("le héros", "le personnage principal"), w("le lièvre", "petit animal rusé", "sɔrɔbɔ"),
            w("la hyène", "animal gourmand", "sosɔ"), w("la tortue", "animal lent et sage", "sɔnsɔn"), w("le lion", "roi des animaux", "waraba"), w("la forêt", "grand espace d'arbres", "tyɛ")
        ),
        listOf(
            w("Il était une fois un lièvre qui habitait dans la forêt.", "début du conte (imparfait)", "Tuma dɔ la, sɔrɔbɔ dɔ tun bɛ tyɛ kɔnɔ."),
            w("Il était petit, mais il était très rusé.", "description (imparfait)", "A tun ka fitinin, nka a tun ka hakilitigi."),
            w("Un jour, il a rencontré un lion affamé.", "événement (passé composé)", "Don dɔ, a ye waraba kɔngɔtɔ ye."),
            w("Soudain, le lion a rugi : « Je vais te manger ! »", "action + dialogue", "Ɲɛɲɛ, waraba ye kulu."),
            w("Le lièvre a répondu : « Attends, j'ai une meilleure idée. »", "dialogue", "Sɔrɔbɔ ye jaabi : « Kɔrɔ, hakili dɔ bɛ n fɛ. »"),
            w("Ensuite, il a conduit le lion près d'un grand puits.", "ordre du récit", "O kɔ, a ye waraba ta ka taa kɔlɔn dɔ fɛ."),
            w("Le lion a vu son reflet et il a sauté dans le puits.", "enchaînement d'actions", "Waraba ye a yɛrɛ ye ji la ka bin."),
            w("Finalement, le lièvre est rentré chez lui, sain et sauf.", "fin", "A laban na, sɔrɔbɔ segira a ka so."),
            w("Depuis ce jour, tous les animaux respectent le lièvre.", "fin de l'histoire", "O don ɲɛ, bagan bɛɛ bɛ sɔrɔbɔ bonya."),
            w("Moralité : l'intelligence vaut mieux que la force.", "morale (présent)", "Morale : hakili ka fisa ka tɛmɛ fanga kan.")
        ),
        listOf(
            l(0, "Grand frère, raconte-moi une histoire, s'il te plaît."), l(1, "Il était une fois un lièvre qui habitait dans une grande forêt."),
            l(0, "Il était comment, le lièvre ?"), l(1, "Il était petit, mais très rusé."), l(0, "Et qu'est-ce qui s'est passé ?"),
            l(1, "Un jour, il a rencontré un lion affamé qui voulait le manger."), l(0, "Oh non ! Et alors ?"),
            l(1, "Soudain, le lièvre a eu une idée. Il a conduit le lion près d'un puits."), l(0, "Et le lion, qu'est-ce qu'il a fait ?"),
            l(1, "Il a vu son reflet dans l'eau, il a cru voir un autre lion et il a sauté."), l(0, "Quelle est la morale ?"),
            l(1, "La morale, c'est que l'intelligence vaut mieux que la force.")
        ),
        listOf(
            q("Début d'un conte :", listOf("Il était une fois", "Hier soir", "En conclusion"), 0, "Il était une fois."),
            q("La description du décor se met à :", listOf("l'imparfait", "l'impératif", "le futur"), 0, "Décor = imparfait."),
            q("Une action précise se met au :", listOf("passé composé", "présent d'habitude", "conditionnel"), 0, "Action = passé composé."),
            q("« Tout à coup » :", listOf("soudain", "finalement", "ensuite"), 0, "Soudain."),
            q("Le dernier mot du récit :", listOf("finalement", "d'abord", "un jour"), 0, "Finalement."),
            q("La morale d'un conte se dit :", listOf("au présent", "au futur", "au passé simple"), 0, "Morale : présent."),
            q("Il ___ petit mais rusé. (description)", listOf("était", "a été", "serait"), 0, "Imparfait : était."),
            q("Un jour, il ___ un lion. (action)", listOf("rencontrait", "a rencontré", "rencontre"), 1, "Passé composé.")
        )
    )

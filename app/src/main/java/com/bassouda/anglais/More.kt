package com.bassouda.anglais

// Chapitres supplémentaires (suite du cours).
private fun t(fr: String, bm: String) = Tip(fr, bm)
private fun w(en: String, fr: String, bm: String = fr) = Word(en, fr, bm)
private fun l(who: Int, en: String, fr: String = "") = Line(who, en, fr)
private fun q(q: String, o: List<String>, a: Int, why: String) = Quiz(q, o, a, why)

val EN_MORE: List<Chapter> by lazy { listOf(em1(), em2(), em3(), em4(), em5(), em6()) }
val FR_MORE: List<Chapter> by lazy { listOf(fm1(), fm2(), fm3()) }

// ======================================================================= ANGLAIS
private fun em1() = Chapter(
    "✏️", "Les règles d'orthographe : pluriels, -ing, -ed, -er / -est", "Sɛbɛnni sariyaw",
    "Pour écrire sans faute en anglais, il faut connaître les règles qui changent la fin des mots : le pluriel (-s, -es, -ies, -ves), la forme en -ing, le passé en -ed et les comparatifs. Ce grand chapitre rassemble toutes ces règles avec beaucoup d'exemples.",
    "Ka angilɛkan sɛbɛn fili tɛ, i ka kan ka sariya lɔn minnu bɛ kuma laban yɛlɛma : pluriel, -ing, -ed ani -er / -est.",
    listOf(
        t("Pluriel : +s (cat → cats) · +es après s, x, z, ch, sh (box → boxes, bus → buses, watch → watches, dish → dishes) · consonne + y → ies (baby → babies) mais voyelle + y → +s (day → days) · f / fe → ves (knife → knives, leaf → leaves) · o : potato → potatoes, mais photo → photos.", "Pluriel : +s, +es, y → ies, f → ves."),
        t("Troisième personne du singulier : mêmes règles que le pluriel : he goes, she watches, it studies, he plays.", "he / she / it : s ni es."),
        t("Forme en -ing : on enlève le e muet (make → making) ; on double la consonne finale pour un mot court consonne-voyelle-consonne (run → running, sit → sitting, stop → stopping) ; ie → ying (lie → lying) ; on garde le y (study → studying) ; w, x, y ne se doublent pas (play → playing, fix → fixing).", "-ing : e bɔ ; consonne fila."),
        t("Passé en -ed : + ed (work → worked) · mot en e : + d (like → liked) · consonne + y → ied (study → studied) · double consonne pour consonne-voyelle-consonne (stop → stopped, plan → planned) · voyelle + y : + ed (play → played).", "-ed : +ed, +d, y → ied."),
        t("Comparatifs et superlatifs : + er / + est (small → smaller → smallest) · mot en e : + r / + st (nice → nicer → nicest) · double consonne (big → bigger → biggest) · y → ier / iest (happy → happier → happiest).", "-er, -est : y → ier, iest."),
        t("« i before e, except after c » : believe, friend, receive, ceiling. Exceptions : weird, science, neighbour, foreign.", "i before e except after c.")
    ),
    listOf(
        t("L'anglais n'a pas d'accents : café, naïve, fiancé s'écrivent souvent sans accent. Mais attention aux doubles consonnes : address, tomorrow, beginning, successful, necessary (1 c, 2 s).", "Accent tɛ angilɛkan na."),
        t("Anglais britannique ≠ américain : colour / color, favourite / favorite, centre / center, organise / organize, travelled / traveled, grey / gray. Choisis un style et garde-le dans tout le texte.", "UK / US : colour / color."),
        t("Les fautes classiques : ✗ babys → babies ; ✗ studing → studying ; ✗ stoped → stopped ; ✗ happyer → happier ; ✗ writeing → writing ; ✗ knifes → knives.", "✗ babys → babies ; ✗ writeing → writing.")
    ),
    listOf(
        w("box → boxes", "s, x, z, ch, sh : +es"), w("watch → watches", "ch : +es"), w("baby → babies", "consonne + y : ies"), w("day → days", "voyelle + y : +s"), w("knife → knives", "fe → ves"),
        w("leaf → leaves", "f → ves"), w("potato → potatoes", "o : +es"), w("photo → photos", "mot court : +s"), w("man → men", "pluriel irrégulier"), w("child → children", "pluriel irrégulier"),
        w("make → making", "on enlève le e"), w("run → running", "on double la consonne"), w("sit → sitting", "on double la consonne"), w("lie → lying", "ie → ying"), w("play → playing", "y reste"),
        w("work → worked", "+ed"), w("like → liked", "+d"), w("study → studied", "y → ied"), w("stop → stopped", "on double la consonne"), w("play → played", "voyelle + y : +ed"),
        w("big → bigger → biggest", "on double la consonne"), w("nice → nicer → nicest", "+r, +st"), w("happy → happier → happiest", "y → ier, iest"), w("believe", "ie après l"), w("receive", "ei après c"),
        w("beginning", "n double"), w("necessary", "1 c, 2 s"), w("address", "d double, s double")
    ),
    listOf(
        w("The babies are playing with the boxes.", "pluriels"), w("She watches the dishes and washes the knives.", "-es et -ves"), w("He is running and sitting at the same time.", "-ing double"),
        w("I am making a cake and writing a letter.", "-ing sans e"), w("We stopped and planned the trip.", "-ed double"), w("She studied and worked all day.", "-ied et -ed"),
        w("This house is bigger and nicer than that one.", "-er"), w("She is the happiest girl in the class.", "-iest"), w("I believe you will receive my letter.", "ie / ei"),
        w("It is necessary to write the address.", "doubles lettres"), w("The photos and the potatoes are on the table.", "o"), w("My favourite colour is green.", "UK : our")
    ),
    listOf(
        l(0, "Can you check my spelling?", "Peux-tu vérifier mon orthographe ?"), l(1, "Sure. You wrote babys. It should be babies.", "Bien sûr. Tu as écrit babys. Il faut babies."),
        l(0, "Why? Because of the y?", "Pourquoi ? À cause du y ?"), l(1, "Yes. After a consonant, y becomes ies.", "Oui. Après une consonne, y devient ies."),
        l(0, "And running? I wrote runing.", "Et running ? J'ai écrit runing."), l(1, "Double the n: running.", "Double le n : running."),
        l(0, "OK. And I wrote writeing.", "D'accord. Et j'ai écrit writeing."), l(1, "Drop the e: writing.", "Enlève le e : writing."),
        l(0, "What about studed?", "Et studed ?"), l(1, "It is studied. Y becomes ied.", "C'est studied. Y devient ied."),
        l(0, "Thank you! Now it is perfect.", "Merci ! Maintenant c'est parfait."), l(1, "Great work!", "Beau travail !")
    ),
    listOf(
        q("Pluriel de « baby » :", listOf("babys", "babies", "babyes"), 1, "Consonne + y → ies."),
        q("Pluriel de « knife » :", listOf("knifes", "knives", "knifs"), 1, "fe → ves."),
        q("run + ing =", listOf("runing", "running", "runeing"), 1, "On double le n."),
        q("make + ing =", listOf("makeing", "making", "makking"), 1, "On enlève le e."),
        q("study + ed =", listOf("studyed", "studied", "studed"), 1, "y → ied."),
        q("stop + ed =", listOf("stoped", "stopped", "stopeed"), 1, "On double le p."),
        q("happy → comparatif :", listOf("happyer", "happier", "more happy"), 1, "y → ier."),
        q("Pluriel de « watch » :", listOf("watchs", "watches", "watchies"), 1, "ch → +es.")
    )
)

private fun em2() = Chapter(
    "🔗", "Les propositions relatives : who, which, that, whose, where", "Kuma ɲɔgɔn don : who, which, that, whose, where",
    "Les propositions relatives permettent de relier deux phrases et de donner plus d'informations : « The man who lives here is my uncle. » Ce grand chapitre t'apprend à choisir entre who, which, that, whose, where et when, à les omettre quand c'est possible et à bien placer la virgule.",
    "Kuma ɲɔgɔn don bɛ kuma fila fara ɲɔgɔn kan : « The man who lives here is my uncle ». I bɛna who, which, that, whose, where sugandi ka kalan.",
    listOf(
        t("who = pour les personnes (sujet) : The man who lives here is my uncle. which = pour les choses : The book which is on the table is mine. that = personnes ou choses (très courant) : The book that I read was good.", "who = mɔgɔ ; which = fɛn ; that = bɛɛ."),
        t("whose = possession : The girl whose mother is a teacher is my friend. where = lieu : The town where I live is small. when = moment : The day when I met you was Monday.", "whose = a ta ; where = yɔrɔ ; when = waati."),
        t("On peut supprimer who / which / that quand il est COMPLÉMENT d'objet : The book (that) I read was good. The man (who) I saw is a doctor. On ne peut pas le supprimer quand il est sujet : The man who lives here…", "Who / which / that bɛ bɔ ni a ye complément ye."),
        t("Relative déterminative (sans virgule) : précise de qui on parle : My brother who lives in Bamako is a doctor (j'ai plusieurs frères). Relative explicative (avec virgules, jamais that) : My brother, who lives in Bamako, is a doctor (j'en ai un seul).", "Sans virgule : précise ; avec virgule : ajoute."),
        t("Avec une préposition : The man to whom I spoke / The man who I spoke to (plus courant) / The man I spoke to (le plus courant).", "The man I spoke to.")
    ),
    listOf(
        t("Français : qui (sujet) = who / which / that ; que (objet) = that / who / rien ; dont = whose / of which ; où = where. L'anglais n'a pas de « dont » simple : « le livre dont je parle » = « the book (that) I am talking about ».", "qui → who / which ; que → that ; dont → whose ; où → where."),
        t("Ne répète JAMAIS le pronom personnel : ✗ « The man who he lives here » → ✓ « The man who lives here ». ✗ « The book that I read it » → ✓ « The book that I read ».", "✗ The man who he lives → ✓ The man who lives."),
        t("« who » pour une personne, « which » pour une chose : ✗ « The book who is on the table » → ✓ « The book which / that is on the table ».", "who = mɔgɔ ; which = fɛn.")
    ),
    listOf(
        w("who", "qui (personne)"), w("which", "qui / que (chose)"), w("that", "qui / que (personne ou chose)"), w("whose", "dont / à qui"), w("where", "où (lieu)"), w("when", "où / quand (temps)"),
        w("the man who", "l'homme qui"), w("the book which", "le livre qui / que"), w("the girl whose", "la fille dont"), w("the town where", "la ville où"), w("the day when", "le jour où"), w("the thing that", "la chose qui / que"),
        w("neighbour", "voisin"), w("uncle", "oncle"), w("teacher", "professeur"), w("doctor", "médecin"), w("village", "village"), w("market", "marché"),
        w("friend", "ami"), w("story", "histoire"), w("shop", "boutique"), w("lesson", "leçon"), w("idea", "idée"), w("problem", "problème")
    ),
    listOf(
        w("The man who lives here is my uncle.", "who = sujet, personne"), w("The book which is on the table is mine.", "which = chose"), w("The book that I read was very good.", "that = objet"),
        w("The girl whose mother is a teacher is my friend.", "whose = possession"), w("The town where I live is small.", "where = lieu"), w("I remember the day when we met.", "when = moment"),
        w("The man I saw yesterday is a doctor.", "pronom supprimé"), w("My brother, who lives in Bamako, is a doctor.", "relative explicative"), w("The shop where I buy rice is near.", "where"),
        w("This is the story that I told you.", "that, objet"), w("The friend I spoke to is a teacher.", "préposition à la fin"), w("That is the idea that changed my life.", "that, sujet")
    ),
    listOf(
        l(0, "Who is that man?", "C'est qui cet homme ?"), l(1, "He is the teacher who lives next door.", "C'est le professeur qui habite à côté."),
        l(0, "And the woman with him?", "Et la femme avec lui ?"), l(1, "She is the lady whose son is my friend.", "C'est la dame dont le fils est mon ami."),
        l(0, "Where do they work?", "Où travaillent-ils ?"), l(1, "In the school where I study.", "À l'école où j'étudie."),
        l(0, "Which book is yours?", "Quel livre est le tien ?"), l(1, "The one that is on the table.", "Celui qui est sur la table."),
        l(0, "Is it the book you read last week?", "C'est le livre que tu as lu la semaine dernière ?"), l(1, "Yes, it is the book I read. It was very good.", "Oui, c'est le livre que j'ai lu. Il était très bien."),
        l(0, "Can I borrow it?", "Je peux l'emprunter ?"), l(1, "Of course. Here you are.", "Bien sûr. Tiens.")
    ),
    listOf(
        q("The man ___ lives here is my uncle.", listOf("who", "which", "whose"), 0, "Personne, sujet : who."),
        q("The book ___ is on the table is mine.", listOf("who", "which", "where"), 1, "Chose : which / that."),
        q("The girl ___ mother is a teacher is my friend.", listOf("who", "whose", "which"), 1, "Possession : whose."),
        q("The town ___ I live is small.", listOf("where", "who", "whose"), 0, "Lieu : where."),
        q("Correct :", listOf("The book that I read it.", "The book that I read.", "The book what I read."), 1, "Pas de pronom répété."),
        q("On peut supprimer le pronom dans :", listOf("The man (who) I saw", "The man (who) lives here"), 0, "Objet : on peut supprimer."),
        q("« dont » = ", listOf("whose", "which", "when"), 0, "Whose."),
        q("Avec virgules, on ne peut pas utiliser :", listOf("that", "who", "which"), 0, "Jamais that avec virgules.")
    )
)

private fun em3() = Chapter(
    "🔄", "La voix passive (be + participe passé)", "Passif (be + participe)",
    "La voix passive met en avant ce qui subit l'action : « The rice was cooked by Awa. » On l'utilise quand on ne sait pas qui fait l'action, quand ce n'est pas important, ou dans les textes officiels et les nouvelles. Ce grand chapitre t'apprend à la former à tous les temps.",
    "Passif bɛ kuma fɛn min kan baara kɛra kan : « The rice was cooked by Awa ». A bɛ kɛ ni baarakɛla tɛ lɔn walima a ma ɲi.",
    listOf(
        t("Formation : be + participe passé. Présent : The rice is cooked. Passé : The rice was cooked. Futur : The rice will be cooked. Present perfect : The rice has been cooked. Avec un modal : The rice must be cooked.", "be + participe passé."),
        t("Actif → passif : Awa cooked the rice → The rice was cooked by Awa. (l'objet devient le sujet ; le sujet devient « by + agent », ou disparaît si inutile)", "Actif → passif."),
        t("Quand l'utiliser : l'auteur est inconnu (My phone was stolen), non important (English is spoken in many countries), évident (The thief was arrested) ou dans un texte formel (The meeting is held every Monday).", "Passif : baarakɛla tɛ lɔn walima a ma ɲi."),
        t("Verbes utiles au passif : make (made), build (built), write (written), sell (sold), speak (spoken), grow (grown), give (given), find (found), steal (stolen), invite (invited).", "made, built, written, sold, spoken, grown."),
        t("Question et négation : Is rice sold here? The rice was not cooked. Was the book written by Awa? Where was it made?", "Is rice sold here? Was the book written…?")
    ),
    listOf(
        t("« On parle anglais ici » = « English is spoken here » (pas de « on » en anglais). « On m'a volé mon téléphone » = « My phone was stolen ». « On dit que… » = « It is said that… ».", "« On parle anglais » = English is spoken."),
        t("Les verbes à deux objets : « Awa gave me a book » → « I was given a book (by Awa) » (très courant) ou « A book was given to me ».", "I was given a book."),
        t("✗ « The house is building » → ✓ « The house is being built » (en train d'être construite). N'oublie jamais le participe passé !", "The house is being built.")
    ),
    listOf(
        w("is made", "est fabriqué"), w("was built", "a été construit"), w("is written", "est écrit"), w("was sold", "a été vendu"), w("is spoken", "est parlé"), w("was stolen", "a été volé"),
        w("is grown", "est cultivé"), w("was given", "a été donné"), w("was found", "a été trouvé"), w("was invited", "a été invité"), w("will be done", "sera fait"), w("has been finished", "a été terminé"),
        w("by", "par (agent)"), w("steal / stole / stolen", "voler"), w("build / built / built", "construire"), w("make / made / made", "fabriquer"),
        w("write / wrote / written", "écrire"), w("sell / sold / sold", "vendre"), w("speak / spoke / spoken", "parler"), w("grow / grew / grown", "cultiver / pousser"),
        w("thief", "voleur"), w("police", "police"), w("language", "langue"), w("factory", "usine")
    ),
    listOf(
        w("The rice is cooked every day.", "présent passif"), w("The house was built in 2020.", "passé passif"), w("English is spoken in many countries.", "passif général"),
        w("My phone was stolen yesterday.", "auteur inconnu"), w("The thief was arrested by the police.", "agent avec by"), w("The lesson will be finished tomorrow.", "futur passif"),
        w("The books have been sold.", "present perfect passif"), w("Is rice grown in Mali?", "question passive"), w("The letter was not written by me.", "négation passive"),
        w("The house is being built now.", "présent continu passif"), w("I was given a book by my teacher.", "deux objets"), w("This cake was made by my mother.", "agent")
    ),
    listOf(
        l(0, "Is rice grown in Mali?", "Est-ce qu'on cultive du riz au Mali ?"), l(1, "Yes, it is grown near the river.", "Oui, on le cultive près du fleuve."),
        l(0, "Where is it sold?", "Où est-il vendu ?"), l(1, "It is sold at the market.", "Il est vendu au marché."),
        l(0, "Was this shop built recently?", "Cette boutique a-t-elle été construite récemment ?"), l(1, "Yes, it was built last year.", "Oui, elle a été construite l'année dernière."),
        l(0, "My phone was stolen yesterday.", "Mon téléphone a été volé hier."), l(1, "Oh no! Was the thief arrested?", "Oh non ! Le voleur a-t-il été arrêté ?"),
        l(0, "Not yet. But the police have been called.", "Pas encore. Mais la police a été appelée."), l(1, "I hope your phone will be found.", "J'espère que ton téléphone sera retrouvé."),
        l(0, "Thank you. It was a gift from my father.", "Merci. C'était un cadeau de mon père."), l(1, "That is sad. Good luck!", "C'est triste. Bonne chance !")
    ),
    listOf(
        q("The house ___ built in 2020.", listOf("was", "is", "were"), 0, "Passé singulier : was."),
        q("English ___ in many countries.", listOf("speaks", "is spoken", "spoke"), 1, "Passif : is spoken."),
        q("My phone ___ yesterday.", listOf("was stolen", "stole", "is steal"), 0, "was + stolen."),
        q("« On parle anglais ici » :", listOf("English is spoken here.", "On speak English here.", "English speaks here."), 0, "Pas de « on »."),
        q("The lesson ___ finished tomorrow.", listOf("will be", "will", "is"), 0, "Futur passif : will be + pp."),
        q("The books ___ sold.", listOf("have been", "have", "has"), 0, "Present perfect passif."),
        q("Participe de « write » :", listOf("wrote", "written", "writed"), 1, "Written."),
        q("« by » sert à introduire :", listOf("l'agent", "le lieu", "le temps"), 0, "By + agent.")
    )
)

private fun em4() = Chapter(
    "💬", "Le discours rapporté (he said that…)", "Kuma ladon (he said that…)",
    "Le discours rapporté sert à répéter ce que quelqu'un a dit sans citer ses mots exacts : « He said that he was tired. » Il faut changer le temps du verbe, les pronoms et les mots de temps. Ce grand chapitre t'apprend toutes les règles, pour les phrases, les questions et les ordres.",
    "Kuma ladon bɛ fɔ mɔgɔ dɔ ye min fɔ, a ka kuma yɛrɛ ma bɔ : « He said that he was tired ». Waati ni pronom bɛ yɛlɛma.",
    listOf(
        t("Recul des temps (backshift) : présent simple → passé simple (« I am tired » → He said he was tired) · présent continu → passé continu (« I am working » → she said she was working) · passé simple → past perfect (« I went » → he said he had gone) · will → would · can → could · must → had to.", "Waati bɛ segin kɔfɛ : present → past."),
        t("Changement des pronoms et des mots de temps : I → he / she ; my → his / her ; here → there ; now → then ; today → that day ; tomorrow → the next day ; yesterday → the day before ; last week → the week before.", "I → he ; here → there ; today → that day."),
        t("say / tell : tell est toujours suivi d'une personne : He told me that… (✗ He said me). say sans personne : He said that… ; say to me : He said to me that…", "tell + mɔgɔ ; say + mɔgɔ tɛ."),
        t("Questions oui / non : if / whether + ordre normal : « Are you ready? » → She asked if I was ready. Questions en wh- : mot interrogatif + ordre normal : « Where do you live? » → He asked where I lived.", "Ɲininkali : if / whether ; ordre normal."),
        t("Ordres et demandes : told / asked + personne + (not) to + verbe : « Open the door! » → She told me to open the door. « Don't be late. » → He told us not to be late.", "told / asked + mɔgɔ + to + verbe.")
    ),
    listOf(
        t("En français on a un recul des temps similaire mais moins strict (« Il a dit qu'il est fatigué » est possible). En anglais, si le verbe d'introduction est au passé, le recul est la règle : ✗ « He said that he is tired » (si c'était hier) → ✓ « He said that he was tired ».", "Anglais : recul des temps bɛ kan ka kɛ."),
        t("✗ « He said me that… » → ✓ « He told me that… ». ✗ « She asked me where do I live » → ✓ « She asked me where I lived » (pas d'inversion, pas de do).", "✗ asked where do I live → ✓ asked where I lived."),
        t("Si ce qui est dit est toujours vrai, le temps peut rester au présent : « He said that the earth is round ».", "Tiɲɛ ye tiɲɛ ye : présent bɛ to.")
    ),
    listOf(
        w("said (that)", "a dit que"), w("told me (that)", "m'a dit que"), w("asked (if)", "a demandé si"), w("asked (where)", "a demandé où"), w("told me to", "m'a dit de"), w("asked me to", "m'a demandé de"),
        w("explained", "a expliqué"), w("answered", "a répondu"), w("promised", "a promis"), w("warned", "a prévenu"), w("then", "alors / à ce moment-là"), w("that day", "ce jour-là"),
        w("the next day", "le lendemain"), w("the day before", "la veille"), w("the week before", "la semaine précédente"), w("there", "là-bas"),
        w("had to", "devait"), w("would", "ferait (futur du passé)"), w("could", "pouvait"), w("had gone", "était allé"),
        w("whether", "si (alternative)"), w("exactly", "exactement"), w("repeat", "répéter"), w("report", "rapporter")
    ),
    listOf(
        w("He said that he was tired.", "présent → passé"), w("She said she was working.", "continu → continu au passé"), w("He told me that he had gone to Bamako.", "passé → past perfect"),
        w("They said they would come tomorrow.", "will → would"), w("She said she could help me.", "can → could"), w("He asked if I was ready.", "question oui / non"),
        w("She asked where I lived.", "question en where"), w("He told me to open the door.", "ordre"), w("She asked us not to be late.", "ordre négatif"),
        w("He said that he would call the next day.", "tomorrow → the next day"), w("I told her that I had seen him the day before.", "yesterday → the day before"), w("They promised to come.", "promise + to")
    ),
    listOf(
        l(0, "What did the teacher say?", "Qu'a dit le professeur ?"), l(1, "He said that the lesson was finished.", "Il a dit que la leçon était terminée."),
        l(0, "And what did he ask?", "Et qu'a-t-il demandé ?"), l(1, "He asked if we had done our homework.", "Il a demandé si nous avions fait nos devoirs."),
        l(0, "Did he tell you something about tomorrow?", "T'a-t-il dit quelque chose pour demain ?"), l(1, "Yes, he told us to come early.", "Oui, il nous a dit de venir tôt."),
        l(0, "What time did he say?", "Quelle heure a-t-il dit ?"), l(1, "He said that the lesson would start at eight.", "Il a dit que la leçon commencerait à huit heures."),
        l(0, "And he asked where we lived?", "Et il a demandé où nous habitions ?"), l(1, "Yes, he asked where we lived.", "Oui, il a demandé où nous habitions."),
        l(0, "Good. Don't be late tomorrow!", "Bien. Ne sois pas en retard demain !"), l(1, "I promise I will not be late.", "Je promets que je ne serai pas en retard.")
    ),
    listOf(
        q("« I am tired » → He said that he ___ tired.", listOf("was", "is", "were"), 0, "Présent → passé."),
        q("« I will come » → She said she ___ come.", listOf("would", "will", "can"), 0, "Will → would."),
        q("✗ ou ✓ : « He said me that… »", listOf("✓ correct", "✗ He told me that…", "✗ He says me"), 1, "Tell + personne."),
        q("« Are you ready? » → She asked ___ I was ready.", listOf("if", "that", "to"), 0, "Question oui / non : if."),
        q("« Where do you live? » → He asked where ___ .", listOf("I lived", "did I live", "do I live"), 0, "Ordre normal."),
        q("« Open the door! » → She told me ___ the door.", listOf("to open", "open", "opening"), 0, "told + to + verbe."),
        q("tomorrow → ", listOf("the next day", "that day", "yesterday"), 0, "Tomorrow → the next day."),
        q("here → ", listOf("there", "here", "then"), 0, "Here → there.")
    )
)

private fun em5() = Chapter(
    "🔁", "Verbe + -ing ou verbe + to : gérondif et infinitif", "Verbe + -ing walima verbe + to",
    "Après certains verbes, on met la forme en -ing (gérondif) ; après d'autres, on met « to + verbe » (infinitif). Ce grand chapitre t'apprend les listes de verbes, les cas où le sens change, et le français « avant de partir » qui devient « before leaving » en anglais.",
    "Verbe dɔw kɔ -ing bɛ kɛ, dɔw kɔ « to + verbe ». Nin chapitre bɛ lisɛ ni sɛnɛ jira.",
    listOf(
        t("Verbe + -ing : enjoy, finish, stop, keep, mind, avoid, suggest, practise, imagine, give up, can't help : I enjoy cooking. She finished working. Do you mind opening the window?", "enjoy, finish, stop, keep, mind : -ing."),
        t("Verbe + to : want, need, hope, decide, plan, learn, promise, agree, refuse, manage, would like, afford : I want to learn English. He decided to travel. I would like to help.", "want, need, hope, decide : to + verbe."),
        t("Les deux sont possibles (même sens) : like, love, hate, prefer, start, begin, continue : I like cooking / I like to cook. It started raining / It started to rain.", "like, love, start : fila bɛɛ ɲɛ."),
        t("Le sens change : remember / forget + to = ne pas oublier de faire (Remember to call me) ; remember / forget + -ing = se souvenir d'avoir fait (I remember calling him). stop + -ing = arrêter de faire (He stopped smoking) ; stop + to = s'arrêter pour faire (He stopped to rest).", "remember to / remember -ing : sens yɛlɛma."),
        t("Après une PRÉPOSITION, on met toujours -ing : interested in learning, good at cooking, before leaving, after eating, thank you for helping, without saying.", "Préposition kɔ : -ing."),
        t("make / let + objet + verbe SANS to : She made me laugh. He let me go. Les adjectifs + to : easy to learn, happy to help, ready to go.", "make / let + verbe sans to.")
    ),
    listOf(
        t("Le français dit « avant de partir », « après avoir mangé », « sans dire » (infinitif). L'anglais dit « before leaving », « after eating », « without saying » (-ing). ✗ « before to leave » est une faute classique.", "avant de partir = before leaving."),
        t("« J'aime cuisiner » = « I like cooking » ou « I like to cook ». « Je voudrais cuisiner » = « I would like to cook » (pas -ing après would like).", "would like to + verbe."),
        t("✗ « I want cooking » → ✓ « I want to cook ». ✗ « I enjoy to cook » → ✓ « I enjoy cooking ». Apprends les deux listes par cœur.", "✗ enjoy to cook → ✓ enjoy cooking.")
    ),
    listOf(
        w("enjoy + -ing", "aimer faire (plaisir)"), w("finish + -ing", "finir de faire"), w("stop + -ing", "arrêter de faire"), w("keep + -ing", "continuer à faire"), w("mind + -ing", "déranger (do you mind…)"), w("avoid + -ing", "éviter de faire"),
        w("suggest + -ing", "suggérer de faire"), w("practise + -ing", "s'entraîner à faire"), w("want + to", "vouloir faire"), w("need + to", "avoir besoin de faire"), w("hope + to", "espérer faire"), w("decide + to", "décider de faire"),
        w("plan + to", "prévoir de faire"), w("learn + to", "apprendre à faire"), w("promise + to", "promettre de faire"), w("refuse + to", "refuser de faire"),
        w("manage + to", "réussir à faire"), w("would like + to", "voudrais faire"), w("like + -ing / to", "aimer faire"), w("start + -ing / to", "commencer à faire"),
        w("remember + to", "penser à faire"), w("remember + -ing", "se souvenir d'avoir fait"), w("interested in + -ing", "intéressé par"), w("good at + -ing", "bon pour")
    ),
    listOf(
        w("I enjoy cooking and reading.", "enjoy + -ing"), w("She finished working at six.", "finish + -ing"), w("Do you mind opening the window?", "mind + -ing"),
        w("I want to learn English.", "want + to"), w("He decided to travel to Bamako.", "decide + to"), w("I would like to help you.", "would like + to"),
        w("It started raining. / It started to rain.", "start : les deux"), w("Remember to call me tomorrow.", "remember to"), w("I remember calling him yesterday.", "remember -ing"),
        w("Before leaving, close the door.", "préposition + -ing"), w("I am interested in learning French.", "interested in + -ing"), w("She made me laugh.", "make + verbe sans to")
    ),
    listOf(
        l(0, "What do you enjoy doing?", "Qu'aimes-tu faire ?"), l(1, "I enjoy cooking and playing football.", "J'aime cuisiner et jouer au foot."),
        l(0, "What do you want to do next year?", "Que veux-tu faire l'année prochaine ?"), l(1, "I want to learn English and French.", "Je veux apprendre l'anglais et le français."),
        l(0, "Are you good at learning languages?", "Es-tu bon pour apprendre les langues ?"), l(1, "I am getting better at speaking every day.", "Je m'améliore chaque jour à l'oral."),
        l(0, "Did you remember to bring your book?", "As-tu pensé à apporter ton livre ?"), l(1, "Yes, I remembered to bring it.", "Oui, j'ai pensé à l'apporter."),
        l(0, "Would you mind helping me?", "Tu voudrais bien m'aider ?"), l(1, "Not at all. I would like to help.", "Pas du tout. Avec plaisir."),
        l(0, "Thank you for helping me.", "Merci de m'aider."), l(1, "You are welcome. Keep practising!", "Je vous en prie. Continue à pratiquer !")
    ),
    listOf(
        q("I enjoy ___ .", listOf("cooking", "to cook", "cook"), 0, "Enjoy + -ing."),
        q("I want ___ English.", listOf("learning", "to learn", "learn"), 1, "Want + to."),
        q("Before ___ , close the door.", listOf("leaving", "to leave", "leave"), 0, "Préposition + -ing."),
        q("Remember ___ me tomorrow. (ne pas oublier)", listOf("to call", "calling", "call"), 0, "Remember to."),
        q("He stopped ___ . (il a arrêté de fumer)", listOf("smoking", "to smoke", "smoke"), 0, "Stop + -ing."),
        q("She made me ___ .", listOf("laugh", "to laugh", "laughing"), 0, "Make + verbe sans to."),
        q("I would like ___ you.", listOf("to help", "helping", "help"), 0, "Would like + to."),
        q("Do you mind ___ the window?", listOf("opening", "to open", "open"), 0, "Mind + -ing.")
    )
)

private fun em6() = Chapter(
    "✉️", "Écrire en anglais : e-mails, lettres et messages", "Angilɛkan sɛbɛnni : e-mail ni bataki",
    "Savoir écrire un e-mail, une lettre ou un message en anglais ouvre beaucoup de portes (travail, études, voyage). Ce grand chapitre t'apprend la structure, les formules formelles et informelles, les demandes polies, comment joindre un fichier et comment terminer.",
    "Ka e-mail, bataki walima cakɛda sɛbɛn angilɛkan na, o bɛ yɔrɔ caman da i ye : baara, kalan, taama. Nin chapitre bɛ i dɛmɛ.",
    listOf(
        t("Structure d'un e-mail : 1) Subject (objet) ; 2) Greeting (formule d'appel) ; 3) Opening (je vous écris pour…) ; 4) Body (le message) ; 5) Closing (formule de fin) ; 6) Name (nom).", "E-mail : subject, greeting, opening, body, closing, name."),
        t("Formel : Dear Mr Traoré, / Dear Madam, / Dear Sir or Madam, ; I am writing to… ; Yours sincerely (si tu connais le nom) / Yours faithfully (si tu ne connais pas le nom) / Best regards. Informel : Hi Awa, / Hello Moussa, ; Hope you are well. ; Take care, / Best wishes, / See you soon,", "Formel : Dear Mr… Informel : Hi…"),
        t("Demandes polies : Could you please send me…? / I would be grateful if you could… / Would it be possible to…? / Please find attached… / I look forward to hearing from you.", "Could you please…? I look forward to…"),
        t("Remercier et s'excuser : Thank you for your email. / Thank you for your help. / I am sorry for the delay. / Sorry for the inconvenience.", "Thank you for your email."),
        t("Phrases utiles : I am writing to ask about… / I would like to apply for… / I am interested in… / I have attached my CV. / Please let me know if you need more information.", "I am writing to ask about…"),
        t("Relis toujours : majuscules (I, Mali, Monday), ponctuation, orthographe, pas d'abréviations SMS dans un e-mail formel (pls, thx, u).", "Pls, thx, u : formel la ka kan ka bila.")
    ),
    listOf(
        t("En français « Je vous prie d'agréer… » est très long. En anglais, « Yours sincerely » ou « Best regards » suffit. Reste simple et direct : une idée par phrase.", "Yours sincerely suffit."),
        t("✗ « I want a job » (trop direct) → ✓ « I would like to apply for the job ». ✗ « Send me the document » → ✓ « Could you please send me the document? ».", "Politesse : would like, could you please."),
        t("Le sujet de l'e-mail est court et clair : « Job application – Moussa Traoré », « Question about the course », « Meeting on Monday ».", "Subject surun ani jɛlen.")
    ),
    listOf(
        w("subject", "objet du message"), w("greeting", "formule d'appel"), w("closing", "formule de fin"), w("attachment", "pièce jointe"), w("Dear Sir or Madam", "Madame, Monsieur"), w("Dear Mr Traoré", "Cher Monsieur Traoré"),
        w("Hi Awa", "Salut Awa"), w("Yours sincerely", "Cordialement (nom connu)"), w("Yours faithfully", "Cordialement (nom inconnu)"), w("Best regards", "Bien cordialement"), w("Take care", "Prends soin de toi"), w("See you soon", "À bientôt"),
        w("I am writing to", "je vous écris pour"), w("I would like to", "je voudrais"), w("Could you please", "pourriez-vous s'il vous plaît"), w("I would be grateful if", "je vous serais reconnaissant si"),
        w("Please find attached", "veuillez trouver ci-joint"), w("I look forward to", "j'attends avec impatience"), w("apply for", "postuler à"), w("reply", "répondre / réponse"),
        w("deadline", "date limite"), w("appointment", "rendez-vous"), w("invoice", "facture"), w("CV", "curriculum vitae")
    ),
    listOf(
        w("Dear Mr Traoré, I am writing to ask about the English course.", "début formel"), w("I would like to apply for the job of sales assistant.", "candidature"), w("Could you please send me the price list?", "demande polie"),
        w("Please find attached my CV.", "pièce jointe"), w("Thank you for your email and your help.", "remerciement"), w("I am sorry for the delay in replying.", "excuse"),
        w("I look forward to hearing from you.", "formule de fin"), w("Yours sincerely, Moussa Traoré.", "fin formelle"), w("Hi Awa, hope you are well!", "début informel"),
        w("Can we meet on Monday at ten o'clock?", "rendez-vous"), w("Let me know if you need more information.", "proposer de l'aide"), w("Take care and see you soon!", "fin informelle")
    ),
    listOf(
        l(0, "I need to write an email to a school. How do I start?", "Je dois écrire un e-mail à une école. Comment commencer ?"), l(1, "Write: Dear Sir or Madam,", "Écris : Dear Sir or Madam,"),
        l(0, "And then?", "Et ensuite ?"), l(1, "Write: I am writing to ask about the English course.", "Écris : I am writing to ask about the English course."),
        l(0, "How do I ask for information politely?", "Comment demander poliment des informations ?"), l(1, "Write: Could you please send me more information?", "Écris : Could you please send me more information ?"),
        l(0, "And how do I end?", "Et pour finir ?"), l(1, "Write: I look forward to hearing from you. Yours faithfully, Moussa Traoré.", "Écris : I look forward to hearing from you. Yours faithfully, Moussa Traoré."),
        l(0, "What about the subject?", "Et l'objet ?"), l(1, "Write: Question about the English course.", "Écris : Question about the English course."),
        l(0, "Thank you, I can write it now.", "Merci, je peux l'écrire maintenant."), l(1, "Read it twice before you send it!", "Relis-le deux fois avant de l'envoyer !")
    ),
    listOf(
        q("Début formel (nom inconnu) :", listOf("Dear Sir or Madam,", "Hi guys,", "Yo,"), 0, "Dear Sir or Madam."),
        q("Fin formelle (nom connu) :", listOf("Yours sincerely,", "See ya,", "Bye bye,"), 0, "Yours sincerely."),
        q("Demande polie :", listOf("Could you please send me…?", "Send me…", "I want…"), 0, "Could you please…?"),
        q("« Please find attached » =", listOf("veuillez trouver ci-joint", "veuillez trouver dehors", "veuillez attacher"), 0, "Pièce jointe."),
        q("Pour postuler :", listOf("I would like to apply for…", "I want job", "Give me job"), 0, "Apply for."),
        q("« I look forward to hearing from you » =", listOf("j'attends votre réponse avec impatience", "je regarde en avant", "je vous entends"), 0, "Formule de fin."),
        q("Dans un e-mail formel on évite :", listOf("thx, pls, u", "Thank you", "Dear Mr Traoré"), 0, "Pas d'abréviations SMS."),
        q("Le sujet de l'e-mail doit être :", listOf("court et clair", "très long", "vide"), 0, "Court et clair.")
    )
)

// ======================================================================= FRANÇAIS
private fun fm1() = Chapter(
    "🔗", "Les pronoms relatifs : qui, que, dont, où", "Kuma ɲɔgɔn don : qui, que, dont, où",
    "Les pronoms relatifs relient deux phrases : « L'homme qui parle est mon oncle. » Ils font parler et écrire comme un vrai francophone. Ce grand chapitre t'apprend à choisir entre qui, que, dont, où et lequel, et à éviter les fautes les plus fréquentes.",
    "Pronom relatif bɛ kuma fila fara ɲɔgɔn kan : « L'homme qui parle est mon oncle ». I bɛna qui, que, dont, où sugandi kalan.",
    listOf(
        t("qui = sujet (il remplace la personne ou la chose qui FAIT l'action) : L'homme qui parle est mon oncle. Le livre qui est sur la table est à moi.", "qui = sujet."),
        t("que (qu') = complément d'objet direct (il remplace ce que l'on voit, achète…) : Le livre que j'ai lu est bon. L'homme que je vois est médecin. Le participe s'accorde avec « que » : les fleurs que j'ai cueillies.", "que = COD."),
        t("dont = remplace « de + chose / personne » : Le livre dont je parle (je parle DE ce livre). La fille dont la mère est professeur. L'outil dont j'ai besoin (j'ai besoin DE cet outil).", "dont = de + nom."),
        t("où = lieu ou temps : La ville où j'habite. Le jour où nous nous sommes rencontrés. D'où = d'où je viens. Par où = par où passer.", "où = yɔrɔ walima waati."),
        t("lequel, laquelle, lesquels, lesquelles (après une préposition) : La table sur laquelle je travaille. Les amis avec lesquels je joue.", "lequel : préposition kɔ."),
        t("ce qui, ce que, ce dont : Je sais ce qui est important. Dis-moi ce que tu veux. Voilà ce dont j'ai besoin.", "ce qui, ce que, ce dont.")
    ),
    listOf(
        t("« L'homme que parle » ✗ → « L'homme qui parle » ✓ (qui = sujet). « Le livre qui j'ai lu » ✗ → « Le livre que j'ai lu » ✓ (que = objet).", "✗ l'homme que parle → ✓ l'homme qui parle."),
        t("« Le livre que j'ai besoin » ✗ → « Le livre dont j'ai besoin » ✓. « La ville que j'habite » ✗ → « La ville où j'habite » ✓. « La femme que je parle » ✗ → « La femme dont je parle » ✓.", "✗ que j'ai besoin → ✓ dont j'ai besoin."),
        t("Devant une voyelle, que devient qu' mais qui ne change jamais : L'ami qu'elle aime / L'ami qui arrive. Astuce : remplace par « il » (qui) ou « le / la » (que).", "que → qu' ; qui ma yɛlɛma.")
    ),
    listOf(
        w("qui", "sujet : qui parle ?"), w("que / qu'", "objet : que je vois"), w("dont", "de + nom : dont je parle"), w("où", "lieu / temps"), w("lequel", "après une préposition"), w("ce qui", "chose qui (sujet)"),
        w("ce que", "chose que (objet)"), w("ce dont", "chose dont"), w("l'homme", "la personne masculine"), w("la femme", "la personne féminine"), w("le livre", "objet"), w("la ville", "lieu"),
        w("le jour", "moment"), w("l'ami", "personne qu'on aime"), w("l'outil", "objet utile"), w("le travail", "activité"), w("le village", "lieu"), w("la maison", "lieu où on habite"),
        w("avoir besoin de", "dont : j'en ai besoin"), w("parler de", "dont : je parle de"), w("rêver de", "dont : je rêve de"), w("se souvenir de", "dont : je me souviens de")
    ),
    listOf(
        w("L'homme qui parle est mon oncle.", "qui = sujet"), w("Le livre que j'ai lu est très bon.", "que = objet"), w("La ville où j'habite est petite.", "où = lieu"),
        w("Le jour où nous nous sommes rencontrés était lundi.", "où = temps"), w("Le livre dont je parle est sur la table.", "dont = de"), w("La fille dont la mère est professeur est mon amie.", "dont = possession"),
        w("L'outil dont j'ai besoin est cassé.", "dont avec avoir besoin de"), w("Les fleurs que j'ai cueillies sont belles.", "accord avec que"), w("La table sur laquelle je travaille est grande.", "lequel"),
        w("Je sais ce qui est important.", "ce qui"), w("Dis-moi ce que tu veux.", "ce que"), w("Voilà ce dont j'ai besoin.", "ce dont")
    ),
    listOf(
        l(0, "Qui est cet homme ?"), l(1, "C'est l'homme qui habite à côté."), l(0, "Et la femme avec lui ?"), l(1, "C'est la dame dont le fils est mon ami."),
        l(0, "Où travaillent-ils ?"), l(1, "Dans l'école où j'étudie."), l(0, "Quel livre cherches-tu ?"), l(1, "Celui que j'ai lu hier. C'est le livre dont je t'ai parlé."),
        l(0, "Tu en as besoin ?"), l(1, "Oui, c'est le livre dont j'ai besoin pour mon cours."), l(0, "Le voilà, sur la table."), l(1, "Merci, c'est exactement ce que je cherchais.")
    ),
    listOf(
        q("L'homme ___ parle est mon oncle.", listOf("qui", "que", "dont"), 0, "Sujet : qui."),
        q("Le livre ___ j'ai lu est bon.", listOf("qui", "que", "où"), 1, "Objet : que."),
        q("Le livre ___ j'ai besoin.", listOf("que", "dont", "qui"), 1, "Avoir besoin de : dont."),
        q("La ville ___ j'habite est petite.", listOf("que", "dont", "où"), 2, "Lieu : où."),
        q("Les fleurs que j'ai ___ . (cueillir)", listOf("cueilli", "cueillies", "cueillit"), 1, "Accord avec que (les fleurs)."),
        q("La table sur ___ je travaille.", listOf("laquelle", "lequel", "lesquels"), 0, "Table = féminin : laquelle."),
        q("Dis-moi ___ tu veux.", listOf("ce que", "ce qui", "ce dont"), 0, "Ce que (objet)."),
        q("L'ami ___ elle aime.", listOf("qui", "qu'", "dont"), 1, "Que devient qu' devant voyelle.")
    )
)

private fun fm2() = Chapter(
    "🔄", "La voix passive et l'accord des adjectifs", "Passif ni adjectif sɔnni",
    "Ce grand chapitre réunit deux sujets importants pour bien écrire : la voix passive (« Le riz est cuisiné par Awa ») et l'accord des adjectifs (masculin / féminin, singulier / pluriel, place de l'adjectif).",
    "Nin chapitre bɛ fɛn fila ɲɔgɔn fara : passif ani adjectif sɔnni (cɛ / muso, kelen / caman).",
    listOf(
        t("Voix passive : être + participe passé (accordé avec le sujet). Le riz est cuisiné par Awa. Les maisons sont construites en terre. Elle a été invitée. Les lettres seront envoyées demain.", "Passif : être + participe passé."),
        t("Actif → passif : Awa cuisine le riz → Le riz est cuisiné par Awa. On l'utilise quand l'auteur est inconnu ou sans importance : Mon téléphone a été volé.", "Awa cuisine → Le riz est cuisiné."),
        t("Féminin des adjectifs : +e (petit → petite) · -eux → -euse (heureux → heureuse) · -if → -ive (actif → active) · -eur → -euse (menteur → menteuse) · -er → -ère (premier → première) · -on → -onne (bon → bonne) · -el → -elle (réel → réelle) · -al → -ale (national → nationale).", "Féminin : +e, -euse, -ive, -ère, -onne."),
        t("Pluriel : +s (petits, petites) · -eau → -eaux (beau → beaux) · -al → -aux (national → nationaux) · mots en -s ou -x : ne changent pas (gris, heureux).", "Pluriel : +s, -aux, -eaux."),
        t("Place : la plupart après le nom (une maison rouge, un livre intéressant). Avant le nom (BAGS) : Beauté, Âge, Grandeur, Santé… beau, joli, jeune, vieux, petit, grand, gros, bon, mauvais : une belle maison, un petit enfant.", "Adjectif : nom kɔfɛ ; beau, petit, grand : nom ɲɛ."),
        t("beau / bel / belle : un beau garçon, un bel homme (devant voyelle), une belle fille. Même chose : nouveau / nouvel / nouvelle ; vieux / vieil / vieille.", "beau / bel / belle.")
    ),
    listOf(
        t("« Les enfants sont content » ✗ → « Les enfants sont contents » ✓. « Elle est content » ✗ → « Elle est contente » ✓. L'adjectif s'accorde TOUJOURS avec le nom (ou le sujet).", "L'adjectif bɛ sɔn nom ye."),
        t("Participe du passif : toujours accordé avec le sujet : « Elle est invité » ✗ → « Elle est invitée » ✓. « Les lettres sont envoyé » ✗ → « envoyées » ✓.", "Participe passif bɛ sɔn sujet ye."),
        t("Les couleurs : un nom de fruit ou de chose (orange, marron) ne s'accorde pas : des chaussures marron. Les couleurs composées ne s'accordent pas : des yeux bleu clair.", "orange, marron : ne s'accorde pas.")
    ),
    listOf(
        w("petit / petite", "féminin : +e"), w("grand / grande", "féminin : +e"), w("heureux / heureuse", "-eux → -euse"), w("actif / active", "-if → -ive"), w("premier / première", "-er → -ère"), w("bon / bonne", "-on → -onne"),
        w("beau / belle", "devant voyelle : bel"), w("nouveau / nouvelle", "devant voyelle : nouvel"), w("vieux / vieille", "devant voyelle : vieil"), w("national / nationale", "pluriel : nationaux"), w("gris / grise", "pluriel : gris"), w("content / contente", "+e"),
        w("rouge", "masculin = féminin"), w("jeune", "masculin = féminin"), w("riche", "masculin = féminin"), w("pauvre", "masculin = féminin"),
        w("cuisiné", "participe de cuisiner"), w("construit", "participe de construire"), w("envoyé", "participe de envoyer"), w("invité", "participe de inviter"),
        w("volé", "participe de voler"), w("vendu", "participe de vendre"), w("écrit", "participe de écrire"), w("fait", "participe de faire")
    ),
    listOf(
        w("Le riz est cuisiné par Awa.", "passif présent"), w("Les maisons sont construites en terre.", "passif pluriel"), w("Elle a été invitée à la fête.", "passif passé composé"),
        w("Les lettres seront envoyées demain.", "passif futur"), w("Mon téléphone a été volé hier.", "auteur inconnu"), w("Une petite fille heureuse joue.", "adjectifs féminins"),
        w("Un bel homme et une belle femme.", "bel / belle"), w("Les nouveaux élèves sont contents.", "pluriel et accord"), w("Elle est première de la classe.", "-ère"),
        w("Des chaussures marron et des yeux bleu clair.", "couleurs invariables"), w("C'est une bonne idée.", "bon / bonne"), w("Les journaux nationaux sont vendus ici.", "-aux")
    ),
    listOf(
        l(0, "Qui a cuisiné ce riz ?"), l(1, "Ce riz a été cuisiné par ma mère."), l(0, "Il est très bon ! Et ces maisons ?"), l(1, "Elles sont construites en terre, c'est très ancien."),
        l(0, "Tu es invité à la fête ?"), l(1, "Oui, et ma sœur est invitée aussi."), l(0, "Les invitations ont été envoyées quand ?"), l(1, "Elles ont été envoyées hier."),
        l(0, "Tu as une belle robe."), l(1, "Merci, c'est une robe neuve. Elle est très jolie."), l(0, "Tu es heureuse ?"), l(1, "Oui, je suis très heureuse.")
    ),
    listOf(
        q("Le riz est ___ par Awa. (cuisiner)", listOf("cuisiné", "cuisinée", "cuisiner"), 0, "Riz = masculin."),
        q("Elle a été ___ . (inviter)", listOf("invité", "invitée", "invitées"), 1, "Féminin : invitée."),
        q("Féminin de « heureux » :", listOf("heureuse", "heureuxe", "heureuze"), 0, "-eux → -euse."),
        q("Féminin de « premier » :", listOf("première", "premiere", "premièrr"), 0, "-er → -ère."),
        q("Pluriel de « national » :", listOf("nationals", "nationaux", "nationales"), 1, "-al → -aux."),
        q("Devant voyelle : un ___ homme.", listOf("beau", "bel", "belle"), 1, "Bel homme."),
        q("Les chaussures ___ . (marron)", listOf("marrons", "marron", "marronnes"), 1, "Marron est invariable."),
        q("Les enfants sont ___ . (content)", listOf("content", "contente", "contents"), 2, "Pluriel masculin : contents.")
    )
)

private fun fm3() = Chapter(
    "🏙️", "Vocabulaire : la ville, la santé et le corps", "Dugu, kɛnɛya ani farikolo",
    "Un grand chapitre de vocabulaire utile tous les jours : les lieux de la ville, les parties du corps et les mots de la santé. Tu apprends aussi à dire où tu as mal, à demander ton chemin et à parler au médecin ou à la pharmacie.",
    "Kuma caman minnu nafa bɛ don o don : dugu yɔrɔw, farikolo yɔrɔw ani kɛnɛya kumaw.",
    listOf(
        t("Dans la ville : une rue, une place, une mairie, un hôpital, une pharmacie, une gare, un marché, une école, une mosquée, une église, une banque, une poste, un commissariat, un pont, un feu rouge, un carrefour.", "Dugu : rue, place, mairie, hôpital, pharmacie, gare…"),
        t("Pour demander son chemin : Où est la pharmacie ? Comment aller à la gare ? Est-ce loin d'ici ? Réponses : tout droit, à gauche, à droite, au carrefour, au feu rouge, en face de, à côté de.", "Où est… ? Tout droit, à gauche, à droite."),
        t("Le corps : la tête, le visage, l'œil (les yeux), le nez, la bouche, l'oreille, la dent, le cou, l'épaule, le bras, la main, le doigt, le ventre, le dos, la jambe, le genou, le pied.", "Farikolo : tête, yeux, bouche, bras, main, jambe, pied."),
        t("Dire où on a mal : J'ai mal à la tête / au ventre / aux dents / au dos / à la jambe. (à + le = au ; à + les = aux).", "J'ai mal à la tête, au ventre, aux dents."),
        t("La santé : un médecin, une infirmière, un hôpital, une pharmacie, un médicament, une ordonnance, la fièvre, la toux, un rhume, une blessure, la douleur, se reposer, guérir.", "Santé : médecin, médicament, fièvre, toux, rhume."),
        t("Chez le médecin : Qu'est-ce qui ne va pas ? Depuis quand avez-vous mal ? Vous devriez vous reposer et boire beaucoup d'eau. Prenez ce médicament deux fois par jour.", "Médecin ka kuma : Qu'est-ce qui ne va pas ?")
    ),
    listOf(
        t("« J'ai mal à la tête » ✓ (✗ je suis mal à la tête, ✗ j'ai de la mal). On dit « avoir mal à + partie du corps ».", "✗ je suis mal → ✓ j'ai mal à."),
        t("« Une pharmacie » ≠ « une pharmacienne » (la personne). « Un médecin » (femme ou homme) : « une médecin » est aussi accepté. Ne confonds pas « un hôpital » et « un hôtel ».", "hôpital ≠ hôtel."),
        t("« Les yeux » (pluriel de œil) est irrégulier. « Un genou » → « des genoux » (avec x). « Un bras » → « des bras ».", "œil → yeux ; genou → genoux.")
    ),
    listOf(
        w("la rue", "chemin dans la ville", "sira"), w("la place", "grand espace public"), w("la mairie", "bâtiment de la commune"), w("l'hôpital", "lieu pour les malades"), w("la pharmacie", "lieu pour acheter des médicaments", "furakɛyɔrɔ"),
        w("la gare", "lieu où on prend le bus / train"), w("le marché", "lieu pour acheter", "sugu"), w("la banque", "lieu pour l'argent"), w("la poste", "lieu pour les lettres"), w("le pont", "traverse le fleuve"),
        w("le feu rouge", "signal de la route"), w("le carrefour", "croisement de routes"), w("la tête", "haut du corps", "kun"), w("l'œil", "pour voir (pluriel : les yeux)", "ɲɛ"), w("la bouche", "pour manger et parler", "da"),
        w("la dent", "dans la bouche", "ɲin"), w("le bras", "du côté de l'épaule", "bolo"), w("la main", "au bout du bras", "bolo"), w("le ventre", "partie du corps", "kɔnɔ"), w("le dos", "arrière du corps", "kɔ"),
        w("la jambe", "pour marcher", "sen"), w("le pied", "au bout de la jambe", "sen"), w("la fièvre", "température élevée", "funteni"), w("la toux", "bruit de la gorge"), w("le médicament", "produit pour guérir", "furakɛ"),
        w("l'ordonnance", "papier du médecin"), w("le rhume", "nez qui coule"), w("se reposer", "faire une pause", "lafiya"), w("guérir", "redevenir en bonne santé", "ɲɛnamaya"), w("la douleur", "mal", "dimi")
    ),
    listOf(
        w("Où est la pharmacie, s'il vous plaît ?", "demander son chemin"), w("Allez tout droit, puis tournez à gauche.", "indiquer le chemin"), w("La gare est en face de la mairie.", "en face de"),
        w("J'ai mal à la tête et au ventre.", "avoir mal à"), w("Elle a mal aux dents depuis hier.", "aux = à + les"), w("J'ai de la fièvre et je tousse.", "symptômes"),
        w("Je voudrais voir un médecin, s'il vous plaît.", "demande poliment"), w("Le médecin m'a donné une ordonnance.", "ordonnance"), w("Prenez ce médicament deux fois par jour.", "conseil du médecin"),
        w("Vous devriez vous reposer et boire de l'eau.", "conseil"), w("L'hôpital est près du pont.", "près de"), w("Il y a une banque et une poste au carrefour.", "lieux")
    ),
    listOf(
        l(0, "Excusez-moi, où est la pharmacie ?"), l(1, "Allez tout droit, puis tournez à gauche au feu rouge."), l(0, "C'est loin ?"), l(1, "Non, c'est à cinq minutes à pied, en face de la banque."),
        l(0, "Merci. J'ai mal à la tête depuis hier."), l(1, "Vous avez de la fièvre ?"), l(0, "Oui, un peu, et je tousse aussi."), l(1, "Vous devriez voir un médecin."),
        l(0, "Où est l'hôpital ?"), l(1, "Il est près du pont, à côté de la gare."), l(0, "Merci beaucoup."), l(1, "De rien. Reposez-vous bien !")
    ),
    listOf(
        q("J'ai mal ___ la tête.", listOf("à", "de", "avec"), 0, "Avoir mal à."),
        q("Elle a mal ___ dents.", listOf("aux", "à les", "des"), 0, "à + les = aux."),
        q("Pluriel de « œil » :", listOf("œils", "yeux", "œux"), 1, "Œil → yeux."),
        q("Où achète-t-on des médicaments ?", listOf("à la pharmacie", "à la banque", "à la poste"), 0, "À la pharmacie."),
        q("« Tout droit » veut dire :", listOf("sans tourner", "à gauche", "en arrière"), 0, "Tout droit = sans tourner."),
        q("Le papier du médecin :", listOf("l'ordonnance", "la facture", "la lettre"), 0, "Ordonnance."),
        q("Pluriel de « genou » :", listOf("genous", "genoux", "genouxs"), 1, "Genoux."),
        q("« Se reposer » veut dire :", listOf("faire une pause", "courir", "travailler plus"), 0, "Se reposer = faire une pause.")
    )
)

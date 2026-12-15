package com.bassouda.anglais

// Contenu supplémentaire pour agrandir les premiers chapitres (anglais 1-20, français 1-14).
data class Extra(val words: List<Word>, val phrases: List<Word>, val dialogue: List<Line>, val quiz: List<Quiz>)

private fun w(en: String, fr: String, bm: String = fr) = Word(en, fr, bm)
private fun l(who: Int, en: String, fr: String = "") = Line(who, en, fr)
private fun q(q: String, o: List<String>, a: Int, why: String) = Quiz(q, o, a, why)

fun enrich(c: Chapter, x: Extra?): Chapter {
    if (x == null) return c
    val flip = c.dialogue.lastOrNull()?.who == 0
    val extra = x.dialogue.map { if (flip) it.copy(who = 1 - it.who) else it }
    return c.copy(words = c.words + x.words, phrases = c.phrases + x.phrases, dialogue = c.dialogue + extra, quiz = c.quiz + x.quiz)
}

val EN_EXTRA: List<Extra> by lazy {
    listOf(
        x1(), x2(), x3(), x4(), x5(), x6(), x7(), x8(), x9(), x10(),
        x11(), x12(), x13(), x14(), x15(), x16(), x17(), x18(), x19(), x20()
    )
}
val FR_EXTRA: List<Extra> by lazy { listOf(y1(), y2(), y3(), y4(), y5(), y6(), y7(), y8(), y9(), y10(), y11(), y12(), y13(), y14()) }

// ------------------------------------------------------------ ANGLAIS
private fun x1() = Extra(
    listOf(w("see you later", "à plus tard"), w("see you tomorrow", "à demain", "k'an bɛn sini"), w("good night", "bonne nuit"), w("welcome", "bienvenue", "ni ce"),
        w("how about you?", "et toi ?"), w("excuse me", "excusez-moi"), w("great", "super"), w("nice", "agréable")),
    listOf(w("Good night, see you tomorrow.", "Bonne nuit, à demain."), w("Welcome to Mali!", "Bienvenue au Mali !", "Ni ce Mali la!"),
        w("Excuse me, what is your name?", "Excusez-moi, comment vous appelez-vous ?"), w("I am a student and I live in Bamako.", "Je suis étudiant et j'habite à Bamako.")),
    listOf(l(0, "Excuse me, are you new here?", "Excusez-moi, vous êtes nouveau ici ?"), l(1, "Yes, I am. My name is Ali. And you?", "Oui. Je m'appelle Ali. Et vous ?"),
        l(0, "I am Awa. Welcome to Bamako!", "Je suis Awa. Bienvenue à Bamako !"), l(1, "Thank you. See you later!", "Merci. À plus tard !")),
    listOf(q("Which greeting is for 7 pm?", listOf("Good evening", "Good morning", "Good night"), 0, "Good evening = bonsoir."),
        q("« See you tomorrow » means:", listOf("à demain", "à hier", "bonne nuit"), 0, "Tomorrow = demain."),
        q("« How about you? » means:", listOf("et toi ?", "où es-tu ?", "comment faire ?"), 0, "Pour renvoyer la question."),
        q("« Welcome! » means:", listOf("Bienvenue !", "Au revoir !", "Merci !"), 0, "Welcome = bienvenue."))
)

private fun x2() = Extra(
    listOf(w("alone", "seul"), w("ready", "prêt"), w("late", "en retard"), w("early", "tôt"), w("busy", "occupé"), w("free", "libre"), w("here", "ici", "yan"), w("there", "là-bas", "yen")),
    listOf(w("I am ready.", "Je suis prêt."), w("He is late today.", "Il est en retard aujourd'hui."), w("We are busy and tired.", "Nous sommes occupés et fatigués."), w("Are they at home?", "Sont-ils à la maison ?")),
    listOf(l(0, "Are you free tomorrow?", "Tu es libre demain ?"), l(1, "No, I am busy. I am at work.", "Non, je suis occupé. Je suis au travail."),
        l(0, "Is your brother free?", "Ton frère est libre ?"), l(1, "Yes, he is at home.", "Oui, il est à la maison.")),
    listOf(q("He ___ late.", listOf("is", "are", "am"), 0, "He → is."), q("Are you ready? Yes, I ___ .", listOf("am", "is", "are"), 0, "I → am."),
        q("« Busy » means:", listOf("occupé", "libre", "fatigué"), 0, "Busy = occupé."), q("They ___ here.", listOf("is", "are", "am"), 1, "They → are."))
)

private fun x3() = Extra(
    listOf(w("thirty", "trente"), w("forty", "quarante"), w("fifty", "cinquante"), w("sixty", "soixante"), w("seventy", "soixante-dix"), w("eighty", "quatre-vingts"),
        w("ninety", "quatre-vingt-dix"), w("thousand", "mille", "ba"), w("first", "premier"), w("second", "deuxième")),
    listOf(w("Fifty people came.", "Cinquante personnes sont venues."), w("It costs three thousand francs.", "Ça coûte trois mille francs."),
        w("I live on the second floor.", "J'habite au deuxième étage."), w("My phone number is seven, five, two, one.", "Mon numéro est sept, cinq, deux, un.")),
    listOf(l(0, "What is your phone number?", "Quel est ton numéro de téléphone ?"), l(1, "It is seven five, two one, three four.", "C'est soixante-quinze, vingt et un, trente-quatre."),
        l(0, "How old is your brother?", "Quel âge a ton frère ?"), l(1, "He is seventeen.", "Il a dix-sept ans.")),
    listOf(q("15 =", listOf("fifteen", "fifty", "fiveteen"), 0, "Fifteen = 15 ; fifty = 50."), q("50 =", listOf("fifteen", "fifty", "five"), 1, "Fifty = 50."),
        q("1000 =", listOf("a thousand", "a hundred", "ten hundred"), 0, "A thousand."), q("« Second » (rang) =", listOf("deuxième", "seconde (temps)", "premier"), 0, "Second = deuxième."))
)

private fun x4() = Extra(
    listOf(w("change", "monnaie"), w("discount", "réduction"), w("cash", "argent liquide"), w("kilo", "kilo"), w("bag", "sac"), w("fresh", "frais"), w("weigh", "peser"), w("bargain", "marchander")),
    listOf(w("Do you have change?", "Vous avez de la monnaie ?"), w("Can I get a discount?", "Je peux avoir une réduction ?"), w("Two kilos of tomatoes, please.", "Deux kilos de tomates, s'il vous plaît."),
        w("These mangoes are very fresh.", "Ces mangues sont très fraîches.")),
    listOf(l(0, "Fresh fish! Fresh fish!", "Poisson frais ! Poisson frais !"), l(1, "How much is one kilo?", "C'est combien le kilo ?"),
        l(0, "Two thousand francs.", "Deux mille francs."), l(1, "Can I get a discount if I take two kilos?", "J'ai une réduction si je prends deux kilos ?")),
    listOf(q("« Monnaie » :", listOf("change", "cash", "price"), 0, "Change = monnaie."), q("« Fresh » =", listOf("frais", "cher", "vieux"), 0, "Fresh = frais."),
        q("« Discount » =", listOf("réduction", "prix", "client"), 0, "Discount = réduction."), q("Two ___ of rice.", listOf("kilos", "kilo's", "kiloes"), 0, "Kilos."))
)

private fun x5() = Extra(
    listOf(w("uncle", "oncle"), w("aunt", "tante"), w("cousin", "cousin / cousine"), w("grandfather", "grand-père"), w("parents", "parents"), w("twins", "jumeaux"), w("married", "marié"), w("single", "célibataire")),
    listOf(w("My uncle lives in Segou.", "Mon oncle habite à Ségou."), w("She has two cousins.", "Elle a deux cousins."), w("My parents are old.", "Mes parents sont âgés."), w("He is married and has three children.", "Il est marié et a trois enfants.")),
    listOf(l(0, "Who is this in the photo?", "C'est qui sur la photo ?"), l(1, "This is my uncle and his wife.", "C'est mon oncle et sa femme."),
        l(0, "Do they have children?", "Ont-ils des enfants ?"), l(1, "Yes, they have twins.", "Oui, ils ont des jumeaux.")),
    listOf(q("He ___ three children.", listOf("have", "has", "haves"), 1, "He → has."), q("« Aunt » =", listOf("tante", "oncle", "cousine"), 0, "Aunt = tante."),
        q("They ___ twins.", listOf("have", "has", "is"), 0, "They → have."), q("« Single » (état civil) =", listOf("célibataire", "seul", "unique"), 0, "Single = célibataire."))
)

private fun x6() = Extra(
    listOf(w("wake up", "se réveiller"), w("wash", "laver"), w("go to bed", "aller se coucher"), w("usually", "d'habitude"), w("sometimes", "parfois"), w("never", "jamais"), w("often", "souvent"), w("every morning", "chaque matin")),
    listOf(w("I usually wake up at six.", "Je me réveille d'habitude à six heures."), w("She never eats meat.", "Elle ne mange jamais de viande."), w("We often play football.", "Nous jouons souvent au foot."), w("He sometimes works on Sunday.", "Il travaille parfois le dimanche.")),
    listOf(l(0, "What time do you wake up?", "À quelle heure te réveilles-tu ?"), l(1, "I wake up at six.", "Je me réveille à six heures."),
        l(0, "Do you eat breakfast?", "Tu prends le petit-déjeuner ?"), l(1, "Yes, I always eat bread and tea.", "Oui, je mange toujours du pain et du thé.")),
    listOf(q("She ___ rice every day.", listOf("eat", "eats", "eating"), 1, "She → eats."), q("I ___ work on Sunday. (non)", listOf("don't", "doesn't", "isn't"), 0, "I → don't."),
        q("« Never » =", listOf("jamais", "toujours", "parfois"), 0, "Never = jamais."), q("I ___ eat fish. (souvent)", listOf("often", "ofter", "oft"), 0, "Often = souvent."))
)

private fun x7() = Extra(
    listOf(w("tooth / teeth", "dent / dents"), w("foot / feet", "pied / pieds"), w("person / people", "personne / gens"), w("day / days", "jour / jours"), w("week / weeks", "semaine / semaines"), w("year / years", "année / années")),
    listOf(w("I have a phone and two pens.", "J'ai un téléphone et deux stylos."), w("The teacher has an umbrella.", "Le professeur a un parapluie."), w("Three children are playing.", "Trois enfants jouent."), w("My feet are tired.", "Mes pieds sont fatigués.")),
    listOf(l(0, "Do you have a pen?", "Tu as un stylo ?"), l(1, "Yes, I have two pens and a pencil.", "Oui, j'ai deux stylos et un crayon."),
        l(0, "Can I borrow the pencil?", "Je peux emprunter le crayon ?"), l(1, "Of course. Here you are.", "Bien sûr. Tiens.")),
    listOf(q("Plural of tooth:", listOf("tooths", "teeth", "teeths"), 1, "Tooth → teeth."), q("Plural of foot:", listOf("foots", "feet", "feets"), 1, "Foot → feet."),
        q("___ umbrella", listOf("a", "an"), 1, "Umbrella commence par une voyelle."), q("Plural of day:", listOf("days", "daies", "dayes"), 0, "Voyelle + y : +s."))
)

private fun x8() = Extra(
    listOf(w("mine", "le mien"), w("yours", "le tien / le vôtre"), w("his", "le sien (à lui)"), w("hers", "le sien (à elle)"), w("ours", "le nôtre"), w("theirs", "le leur"), w("myself", "moi-même"), w("whose", "à qui")),
    listOf(w("This book is mine.", "Ce livre est à moi."), w("Whose phone is this?", "C'est le téléphone de qui ?"), w("It is hers, not his.", "C'est à elle, pas à lui."), w("They love their children.", "Ils aiment leurs enfants.")),
    listOf(l(0, "Whose bag is this?", "C'est le sac de qui ?"), l(1, "It is mine.", "C'est le mien."), l(0, "And that phone?", "Et ce téléphone ?"), l(1, "It is hers. She is my sister.", "C'est le sien. C'est ma sœur.")),
    listOf(q("This book is mine = ", listOf("ce livre est à moi", "ce livre est à toi", "ce livre est à lui"), 0, "Mine = le mien."), q("« Whose » =", listOf("à qui", "qui", "quand"), 0, "Whose = à qui."),
        q("Is this bag ___ ? (à vous)", listOf("your", "yours", "you"), 1, "Yours sans nom après."), q("We love ___ country.", listOf("our", "ours", "us"), 0, "Our + nom."))
)

private fun x9() = Extra(
    listOf(w("yesterday evening", "hier soir"), w("last month", "le mois dernier"), w("last year", "l'année dernière"), w("two days ago", "il y a deux jours"), w("already", "déjà"), w("then", "ensuite"), w("after that", "après cela"), w("finally", "finalement")),
    listOf(w("Last month I visited my uncle.", "Le mois dernier, j'ai rendu visite à mon oncle."), w("We ate and then we slept.", "Nous avons mangé puis nous avons dormi."), w("I didn't go to school yesterday.", "Je ne suis pas allé à l'école hier."), w("Did she call you?", "Elle t'a appelé ?")),
    listOf(l(0, "Did you go to the market yesterday?", "Es-tu allé au marché hier ?"), l(1, "No, I didn't. I stayed at home.", "Non. Je suis resté à la maison."),
        l(0, "What did you do?", "Qu'as-tu fait ?"), l(1, "I cleaned the house and cooked.", "J'ai nettoyé la maison et cuisiné.")),
    listOf(q("I ___ to school last year.", listOf("go", "went", "gone"), 1, "Passé de go : went."), q("Did you ___ him?", listOf("saw", "see", "seen"), 1, "Did + base."),
        q("I ___ not go yesterday.", listOf("did", "do", "was"), 0, "Did not = didn't."), q("Past of cook:", listOf("cooked", "cooken", "cook"), 0, "Régulier : cooked."))
)

private fun x10() = Extra(
    listOf(w("which", "lequel / quel"), w("whose", "à qui"), w("how long", "combien de temps"), w("how often", "à quelle fréquence"), w("what time", "à quelle heure"), w("how old", "quel âge")),
    listOf(w("Which bus goes to Bamako?", "Quel bus va à Bamako ?"), w("How long does it take?", "Ça prend combien de temps ?"), w("How often do you study?", "À quelle fréquence étudies-tu ?"), w("What time does the shop open?", "À quelle heure ouvre la boutique ?")),
    listOf(l(0, "How long is the trip?", "Combien de temps dure le voyage ?"), l(1, "It takes two hours.", "Ça prend deux heures."), l(0, "How much is the ticket?", "Combien coûte le billet ?"), l(1, "It is three thousand francs.", "C'est trois mille francs.")),
    listOf(q("___ old are you?", listOf("How", "What", "Who"), 0, "How old."), q("« Which » =", listOf("lequel", "quand", "pourquoi"), 0, "Which = lequel."),
        q("___ time is it?", listOf("What", "How", "Where"), 0, "What time."), q("How ___ do you study? (fréquence)", listOf("often", "long", "much"), 0, "How often."))
)

private fun x11() = Extra(
    listOf(w("may", "pouvoir (permission)"), w("could", "pourrait (poli)"), w("would", "voudrait (poli)"), w("should", "devrait (conseil)"), w("have to", "devoir (obligation)"), w("ought to", "devrait"), w("able to", "capable de"), w("allowed to", "autorisé à")),
    listOf(w("May I come in?", "Puis-je entrer ?"), w("You should drink more water.", "Tu devrais boire plus d'eau."), w("I have to go now.", "Je dois partir maintenant."), w("Could you open the door?", "Pourriez-vous ouvrir la porte ?")),
    listOf(l(0, "May I sit here?", "Puis-je m'asseoir ici ?"), l(1, "Of course, you may.", "Bien sûr."), l(0, "I have to go soon.", "Je dois bientôt partir."), l(1, "You should come again tomorrow.", "Tu devrais revenir demain.")),
    listOf(q("Demande très polie :", listOf("Could you help me?", "Help me!", "You help?"), 0, "Could you…?"), q("I ___ go now. (obligation)", listOf("have to", "can to", "may to"), 0, "Have to."),
        q("You ___ rest. (conseil)", listOf("should", "must to", "can to"), 0, "Should."), q("« May I » =", listOf("Puis-je", "Je suis", "Je dois"), 0, "May I = puis-je."))
)

private fun x12() = Extra(
    listOf(w("morning", "matin"), w("afternoon", "après-midi"), w("evening", "soir"), w("night", "nuit"), w("noon", "midi"), w("weekend", "week-end"),
        w("January", "janvier"), w("March", "mars"), w("May", "mai"), w("July", "juillet"), w("October", "octobre"), w("December", "décembre")),
    listOf(w("My birthday is in March.", "Mon anniversaire est en mars."), w("The weekend is Saturday and Sunday.", "Le week-end, c'est samedi et dimanche."), w("It is half past two.", "Il est deux heures et demie."), w("See you at noon.", "À midi.")),
    listOf(l(0, "When is your birthday?", "Quand est ton anniversaire ?"), l(1, "It is on the tenth of May.", "C'est le dix mai."), l(0, "What time is the party?", "À quelle heure est la fête ?"), l(1, "At seven in the evening.", "À sept heures du soir.")),
    listOf(q("My birthday is ___ March.", listOf("in", "on", "at"), 0, "Mois : in."), q("« Half past two » =", listOf("2:30", "2:15", "1:30"), 0, "Half past = et demie."),
        q("Écriture correcte :", listOf("may", "May"), 1, "Mois : majuscule."), q("« Noon » =", listOf("midi", "minuit", "matin"), 0, "Noon = midi."))
)

private fun x13() = Extra(
    listOf(w("walking", "en train de marcher"), w("waiting", "en train d'attendre"), w("studying", "en train d'étudier"), w("helping", "en train d'aider"), w("watching", "en train de regarder"), w("listening", "en train d'écouter")),
    listOf(w("I am waiting for the bus.", "J'attends le bus."), w("They are watching television.", "Ils regardent la télévision."), w("She is helping her mother.", "Elle aide sa mère."), w("Are you listening to me?", "Tu m'écoutes ?")),
    listOf(l(0, "What is he doing?", "Qu'est-ce qu'il fait ?"), l(1, "He is studying English.", "Il étudie l'anglais."), l(0, "Are they playing outside?", "Jouent-ils dehors ?"), l(1, "No, they are helping their mother.", "Non, ils aident leur mère.")),
    listOf(q("He ___ for the bus.", listOf("is waiting", "waits", "wait"), 0, "Maintenant : is waiting."), q("Are you ___ to me?", listOf("listening", "listen", "listens"), 0, "Are + -ing."),
        q("study + ing =", listOf("studying", "studing", "studiing"), 0, "On garde le y : studying."), q("We ___ not sleeping.", listOf("is", "are", "am"), 1, "We → are."))
)

private fun x14() = Extra(
    listOf(w("next month", "le mois prochain"), w("next year", "l'année prochaine"), w("in two days", "dans deux jours"), w("definitely", "certainement"), w("probably", "probablement"), w("hope", "espérer"), w("expect", "s'attendre à"), w("prepare", "préparer")),
    listOf(w("I will travel next month.", "Je voyagerai le mois prochain."), w("We are going to build a house.", "Nous allons construire une maison."), w("It will probably rain.", "Il va probablement pleuvoir."), w("I hope you will come.", "J'espère que tu viendras.")),
    listOf(l(0, "What will you do next year?", "Que feras-tu l'année prochaine ?"), l(1, "I am going to study English.", "Je vais étudier l'anglais."), l(0, "Will you travel?", "Voyageras-tu ?"), l(1, "Maybe. I hope I will visit Bamako.", "Peut-être. J'espère visiter Bamako.")),
    listOf(q("I ___ help you. (offre)", listOf("will", "am", "do"), 0, "Offre spontanée : will."), q("Un plan déjà prévu :", listOf("going to", "will to", "going"), 0, "Be going to."),
        q("« Probably » =", listOf("probablement", "jamais", "souvent"), 0, "Probably = probablement."), q("She ___ come. (non)", listOf("won't", "willn't", "don't"), 0, "Won't."))
)

private fun x15() = Extra(
    listOf(w("breakfast", "petit-déjeuner"), w("lunch", "déjeuner"), w("dinner", "dîner"), w("spicy", "épicé"), w("sweet", "sucré"), w("salt", "sel"), w("sugar", "sucre"), w("glass", "verre")),
    listOf(w("What is for lunch?", "Qu'est-ce qu'il y a à manger à midi ?"), w("This food is too spicy.", "Ce plat est trop épicé."), w("A glass of water, please.", "Un verre d'eau, s'il vous plaît."), w("The soup needs some salt.", "La soupe a besoin de sel.")),
    listOf(l(0, "Is the food spicy?", "Le plat est-il épicé ?"), l(1, "A little. Do you like spicy food?", "Un peu. Tu aimes la cuisine épicée ?"), l(0, "Yes, but not too much.", "Oui, mais pas trop."), l(1, "Then I recommend the chicken.", "Alors je recommande le poulet.")),
    listOf(q("Repas du matin :", listOf("breakfast", "dinner", "lunch"), 0, "Breakfast."), q("« Spicy » =", listOf("épicé", "sucré", "salé"), 0, "Spicy = épicé."),
        q("A ___ of water.", listOf("glass", "plate", "knife"), 0, "A glass of water."), q("« Sugar » =", listOf("sucre", "sel", "poivre"), 0, "Sugar = sucre."))
)

private fun x16() = Extra(
    listOf(w("crossroads", "carrefour"), w("bridge", "pont"), w("traffic light", "feu rouge"), w("road", "route"), w("map", "carte"), w("lost", "perdu"), w("north", "nord"), w("south", "sud")),
    listOf(w("I am lost.", "Je suis perdu."), w("Turn right at the traffic light.", "Tournez à droite au feu."), w("Cross the bridge.", "Traversez le pont."), w("Do you have a map?", "Avez-vous une carte ?")),
    listOf(l(0, "Excuse me, I am lost.", "Excusez-moi, je suis perdu."), l(1, "Where do you want to go?", "Où voulez-vous aller ?"), l(0, "To the hospital.", "À l'hôpital."), l(1, "Cross the bridge, then turn left.", "Traversez le pont, puis tournez à gauche.")),
    listOf(q("I am ___ . (perdu)", listOf("lost", "left", "late"), 0, "Lost = perdu."), q("« Pont » :", listOf("bridge", "road", "map"), 0, "Bridge."),
        q("« Feu rouge » :", listOf("traffic light", "crossroads", "corner"), 0, "Traffic light."), q("« Carrefour » :", listOf("crossroads", "bridge", "street"), 0, "Crossroads."))
)

private fun x17() = Extra(
    listOf(w("cough", "toux"), w("cold", "rhume"), w("pharmacy", "pharmacie"), w("pill", "comprimé"), w("injury", "blessure"), w("healthy", "en bonne santé"), w("rest", "se reposer / repos"), w("pain", "douleur")),
    listOf(w("I have a cough.", "J'ai de la toux."), w("Go to the pharmacy.", "Va à la pharmacie."), w("He has a cold.", "Il a un rhume."), w("Drink water and rest.", "Bois de l'eau et repose-toi.")),
    listOf(l(0, "You look tired. Are you sick?", "Tu as l'air fatigué. Tu es malade ?"), l(1, "I have a cold and a cough.", "J'ai un rhume et de la toux."), l(0, "You should go to the pharmacy.", "Tu devrais aller à la pharmacie."), l(1, "Yes, I will go this afternoon.", "Oui, j'irai cet après-midi.")),
    listOf(q("« Pharmacy » =", listOf("pharmacie", "hôpital", "médecin"), 0, "Pharmacy."), q("I have a ___ . (toux)", listOf("cough", "cold hand", "pill"), 0, "Cough."),
        q("« Healthy » =", listOf("en bonne santé", "malade", "fatigué"), 0, "Healthy."), q("You ___ rest.", listOf("should", "can't", "are"), 0, "Conseil : should."))
)

private fun x18() = Extra(
    listOf(w("employee", "employé"), w("manager", "directeur / responsable"), w("interview", "entretien"), w("experience", "expérience"), w("skill", "compétence"), w("contract", "contrat"), w("hire", "embaucher"), w("apply", "postuler")),
    listOf(w("I have an interview tomorrow.", "J'ai un entretien demain."), w("She has a lot of experience.", "Elle a beaucoup d'expérience."), w("He applied for a job.", "Il a postulé à un emploi."), w("The manager is very busy.", "Le directeur est très occupé.")),
    listOf(l(0, "Do you have experience?", "As-tu de l'expérience ?"), l(1, "Yes, I have worked in a shop for two years.", "Oui, j'ai travaillé deux ans dans une boutique."), l(0, "Great. When can you start?", "Super. Quand peux-tu commencer ?"), l(1, "I can start on Monday.", "Je peux commencer lundi.")),
    listOf(q("« Interview » =", listOf("entretien", "réunion", "contrat"), 0, "Interview."), q("« Apply for a job » =", listOf("postuler", "perdre", "quitter"), 0, "Apply = postuler."),
        q("« Manager » =", listOf("directeur", "client", "voisin"), 0, "Manager."), q("I can start ___ Monday.", listOf("on", "in", "at"), 0, "Jour : on."))
)

private fun x19() = Extra(
    listOf(w("tall", "grand (taille)"), w("short", "petit / court"), w("heavy", "lourd"), w("light", "léger"), w("easy", "facile"), w("difficult", "difficile"), w("old / older", "vieux / plus vieux"), w("young / younger", "jeune / plus jeune")),
    listOf(w("He is taller than me.", "Il est plus grand que moi."), w("This bag is heavier than that one.", "Ce sac est plus lourd que celui-là."), w("English is easier than I thought.", "L'anglais est plus facile que je pensais."), w("She is the tallest in the class.", "Elle est la plus grande de la classe.")),
    listOf(l(0, "Is your brother taller than you?", "Ton frère est-il plus grand que toi ?"), l(1, "Yes, he is much taller.", "Oui, il est beaucoup plus grand."), l(0, "Is he older?", "Est-il plus âgé ?"), l(1, "No, he is younger.", "Non, il est plus jeune.")),
    listOf(q("tall → (comparatif)", listOf("taller", "more tall", "tallest"), 0, "Taller."), q("heavy → (comparatif)", listOf("heavyer", "heavier", "more heavy"), 1, "y → ier."),
        q("easy → (comparatif)", listOf("easier", "more easy", "easyer"), 0, "Easier."), q("Le plus grand :", listOf("the tallest", "the most tall", "the tallest than"), 0, "The tallest."))
)

private fun x20() = Extra(
    listOf(w("next to", "à côté de"), w("opposite", "en face de"), w("behind", "derrière"), w("in front of", "devant"), w("between", "entre"), w("under", "sous"), w("above", "au-dessus de"), w("inside", "à l'intérieur")),
    listOf(w("The shop is opposite the school.", "La boutique est en face de l'école."), w("The cat is under the table.", "Le chat est sous la table."), w("I sit between my brothers.", "Je suis assis entre mes frères."), w("The key is inside the bag.", "La clé est dans le sac.")),
    listOf(l(0, "Where is my phone?", "Où est mon téléphone ?"), l(1, "It is on the table, next to the book.", "Il est sur la table, à côté du livre."), l(0, "And my keys?", "Et mes clés ?"), l(1, "They are in your bag.", "Elles sont dans ton sac.")),
    listOf(q("« Entre » :", listOf("between", "behind", "under"), 0, "Between."), q("« Sous » :", listOf("under", "above", "next to"), 0, "Under."),
        q("« En face de » :", listOf("opposite", "behind", "inside"), 0, "Opposite."), q("The keys are ___ the bag.", listOf("in", "at", "to"), 0, "In = dans."))
)

// ------------------------------------------------------------ FRANÇAIS
private fun y1() = Extra(
    listOf(w("café", "boisson chaude ; lieu où on boit", "kafe"), w("élève", "enfant qui apprend à l'école", "kalanden"), w("hôtel", "lieu où on dort en voyage"), w("ça", "cela : ça va ?"), w("être", "verbe : exister"), w("où", "à quel endroit ?")),
    listOf(w("Où est mon cahier ?", "où avec accent"), w("C'est un élève français.", "é, ç, accents"), w("Ça va très bien.", "ç avec cédille"), w("J'ai déjà fini.", "déjà avec accents")),
    listOf(l(0, "Tu es élève ?"), l(1, "Oui, je suis élève à Bamako."), l(0, "Tu as un cahier ?"), l(1, "Oui, j'ai un cahier et un stylo.")),
    listOf(q("Quel mot est bien écrit ?", listOf("mere", "mère", "mèr"), 1, "mère avec accent grave."), q("Quel mot est bien écrit ?", listOf("ca va", "ça va", "sa va"), 1, "ça avec cédille."),
        q("___ habites-tu ?", listOf("Ou", "Où"), 1, "Où = lieu."), q("Il va ___ l'école.", listOf("a", "à"), 1, "À = direction."))
)

private fun y2() = Extra(
    listOf(w("en retard", "après l'heure prévue"), w("à l'heure", "à l'heure exacte"), w("ensemble", "l'un avec l'autre", "ɲɔgɔn fɛ"), w("heureux", "très content"), w("triste", "pas content"), w("prêt", "préparé"), w("seul", "sans personne"), w("ensuite", "après")),
    listOf(w("Nous sommes en retard.", "être"), w("Elle a quinze ans.", "avoir pour l'âge"), w("Vous êtes très gentils.", "vous êtes"), w("Ils ont une grande maison.", "ils ont")),
    listOf(l(0, "Tu es prêt ?"), l(1, "Oui, je suis prêt. J'ai mon sac."), l(0, "Nous sommes à l'heure ?"), l(1, "Oui, nous avons dix minutes.")),
    listOf(q("Tu ___ prêt. (être)", listOf("es", "est", "as"), 0, "Tu es."), q("Nous ___ une maison. (avoir)", listOf("avons", "avez", "sommes"), 0, "Nous avons."),
        q("Elle ___ quinze ans.", listOf("est", "a", "ont"), 1, "L'âge : avoir."), q("Vous ___ gentils. (être)", listOf("êtes", "est", "avez"), 0, "Vous êtes."))
)

private fun y3() = Extra(
    listOf(w("danser", "faire des pas de danse", "dɔn"), w("chanter", "dire une chanson", "dɔnkili da"), w("jouer", "s'amuser", "tulon"), w("laver", "rendre propre", "ko"), w("porter", "avoir sur soi"), w("penser", "réfléchir", "miiri"), w("trouver", "découvrir"), w("montrer", "faire voir")),
    listOf(w("Je chante avec mes amis.", "je chante"), w("Tu joues au football.", "tu joues"), w("Nous trouvons la clé.", "nous trouvons"), w("Ils portent des sacs.", "ils portent")),
    listOf(l(0, "Tu joues au football ?"), l(1, "Oui, nous jouons tous les samedis."), l(0, "Vous chantez aussi ?"), l(1, "Oui, nous chantons après le match.")),
    listOf(q("Nous ___ (chanter)", listOf("chantons", "chantez", "chantent"), 0, "Nous → -ons."), q("Elles ___ (porter)", listOf("porte", "portes", "portent"), 2, "Elles → -ent."),
        q("Tu ___ (trouver)", listOf("trouve", "trouves", "trouvent"), 1, "Tu → -es."), q("Je ___ (laver)", listOf("lave", "laves", "lavent"), 0, "Je → -e."))
)

private fun y4() = Extra(
    listOf(w("un cahier", "masculin singulier"), w("une chaise", "féminin singulier"), w("un animal", "pluriel : des animaux"), w("un journal", "pluriel : des journaux"), w("un cheval", "pluriel : des chevaux"), w("un bureau", "pluriel : des bureaux"), w("une classe", "féminin"), w("un arbre", "masculin")),
    listOf(w("Les animaux sont dans la forêt.", "pluriel -aux"), w("Ce sont de beaux bureaux.", "pluriel -x"), w("Elle porte une robe rouge.", "accord au féminin"), w("Les journaux sont sur la table.", "journal → journaux")),
    listOf(l(0, "Combien d'animaux vois-tu ?"), l(1, "Je vois deux chevaux."), l(0, "Et dans la classe ?"), l(1, "Il y a des chaises et des bureaux.")),
    listOf(q("Pluriel de « journal » :", listOf("journals", "journaux", "journales"), 1, "-al → -aux."), q("Pluriel de « bureau » :", listOf("bureaus", "bureaux", "bureau"), 1, "-eau → -eaux."),
        q("___ chaise", listOf("Un", "Une", "Le"), 1, "Chaise est féminin."), q("Pluriel de « cheval » :", listOf("chevals", "chevaux", "chevales"), 1, "-al → -aux."))
)

private fun y5() = Extra(
    listOf(w("hier soir", "le soir d'hier"), w("ce matin", "aujourd'hui le matin"), w("la semaine dernière", "il y a une semaine"), w("déjà", "avant maintenant"), w("pas encore", "toujours pas"), w("il y a deux jours", "deux jours avant"), w("enfin", "à la fin"), w("tout à l'heure", "il y a peu de temps ou bientôt")),
    listOf(w("Ce matin, j'ai pris le bus.", "avoir + pris"), w("Nous avons fini le travail.", "avoir + fini"), w("Il n'est pas encore venu.", "négation + être"), w("Elles sont arrivées hier soir.", "être + accord")),
    listOf(l(0, "Tu as déjà mangé ?"), l(1, "Oui, j'ai mangé à midi."), l(0, "Ta sœur est partie ?"), l(1, "Oui, elle est partie ce matin.")),
    listOf(q("Elle est ___ (arriver)", listOf("arrivé", "arrivée", "arriver"), 1, "Féminin : arrivée."), q("J'ai ___ (finir)", listOf("fini", "finit", "finir"), 0, "Participe : fini."),
        q("Nous avons ___ (prendre)", listOf("prendu", "pris", "prit"), 1, "Prendre → pris."), q("Ils sont ___ (partir)", listOf("parti", "partis", "partie"), 1, "Masculin pluriel : partis."))
)

private fun y6() = Extra(
    listOf(w("ne … plus", "ce n'est plus vrai : je ne fume plus"), w("ne … rien", "aucune chose"), w("ne … personne", "aucune personne"), w("est-ce que", "pour poser une question"), w("pourquoi pas", "c'est possible"), w("peut-être", "il est possible que")),
    listOf(w("Je ne veux rien.", "ne … rien"), w("Il n'y a personne.", "ne … personne"), w("Je ne mange plus de viande.", "ne … plus"), w("Est-ce que tu viens ce soir ?", "est-ce que")),
    listOf(l(0, "Est-ce que tu veux du thé ?"), l(1, "Non merci, je ne bois plus de thé."), l(0, "Pourquoi ?"), l(1, "Parce que je ne dors pas bien.")),
    listOf(q("Je ne vois ___ . (personne ici)", listOf("personne", "rien", "jamais"), 0, "Aucune personne : personne."), q("Je ne mange ___ de viande. (maintenant, c'est fini)", listOf("plus", "pas", "rien"), 0, "Ne … plus."),
        q("Est-ce ___ tu viens ?", listOf("que", "qui", "quoi"), 0, "Est-ce que."), q("Il n'y a ___ ici. (aucune chose)", listOf("rien", "personne", "plus"), 0, "Ne … rien."))
)

private fun y7() = Extra(
    listOf(w("dans deux jours", "après deux jours"), w("l'année prochaine", "dans un an"), w("la semaine prochaine", "dans sept jours"), w("plus tard", "après"), w("un jour", "dans l'avenir"), w("bientôt", "dans peu de temps"), w("ensuite", "après cela"), w("tout à l'heure", "dans peu de temps")),
    listOf(w("Je viendrai demain.", "futur simple"), w("Nous irons au marché.", "aller au futur"), w("Tu feras tes devoirs.", "faire au futur"), w("Ils seront contents.", "être au futur")),
    listOf(l(0, "Que feras-tu l'année prochaine ?"), l(1, "J'irai à l'université."), l(0, "Tu seras content ?"), l(1, "Oui, j'étudierai beaucoup.")),
    listOf(q("Futur de avoir (je) :", listOf("aurai", "avrai", "aurais"), 0, "J'aurai."), q("Futur de faire (je) :", listOf("ferai", "ferais", "faisrai"), 0, "Je ferai."),
        q("Futur de venir (il) :", listOf("viendra", "venira", "vienra"), 0, "Il viendra."), q("Nous ___ (aller)", listOf("irons", "allerons", "allons"), 0, "Nous irons."))
)

private fun y8() = Extra(
    listOf(w("ce / se", "ce = cela ; se = devant un verbe"), w("ces / ses", "ces = ceux-ci ; ses = à lui / à elle"), w("leur / leurs", "leur (un seul) ; leurs (plusieurs)"), w("quand / quant", "quand = à quel moment ; quant à = en ce qui concerne"),
        w("la / là", "la = article ; là = endroit"), w("mais / mes", "mais = opposition ; mes = possessif"), w("tout / tous", "tout (singulier) ; tous (pluriel)"), w("on / ont", "on = nous ; ont = avoir")),
    listOf(w("Ce sont ses cahiers.", "ce / ses"), w("Il se lave les mains.", "se + verbe"), w("Quand viens-tu ?", "quand = moment"), w("Je vois mes amis, mais pas Awa.", "mes / mais")),
    listOf(l(0, "Ce sont tes cahiers ?"), l(1, "Non, ce sont ses cahiers."), l(0, "Il se lave ?"), l(1, "Oui, il se lave maintenant.")),
    listOf(q("Il ___ lave.", listOf("se", "ce"), 0, "Se devant un verbe."), q("___ cahiers sont à lui.", listOf("Ces", "Ses"), 1, "Ses = à lui."),
        q("Je viens, ___ je suis fatigué.", listOf("mais", "mes"), 0, "Mais = opposition."), q("Il est ___ . (endroit)", listOf("la", "là"), 1, "Là = endroit."))
)

private fun y9() = Extra(
    listOf(w("avec votre permission", "formule polie avant de parler"), w("je vous en prie", "réponse à merci"), w("de rien", "réponse familière à merci"), w("à votre service", "formule de politesse"), w("bonne journée", "souhait en partant"), w("bon courage", "encouragement"), w("félicitations", "pour dire bravo"), w("mes remerciements", "merci très poli")),
    listOf(w("Je vous en prie.", "réponse à merci"), w("Bonne journée à tous !", "souhait"), w("Félicitations pour votre travail.", "bravo"), w("Avec votre permission, je commence.", "début poli")),
    listOf(l(0, "Merci beaucoup pour votre aide."), l(1, "Je vous en prie, c'est normal."), l(0, "Bonne journée, Monsieur."), l(1, "À vous aussi, bon courage !")),
    listOf(q("Réponse polie à « merci » :", listOf("Je vous en prie.", "Salut.", "Rien."), 0, "Je vous en prie."), q("Pour dire bravo :", listOf("Félicitations", "Excusez-moi", "Au revoir"), 0, "Félicitations."),
        q("Avant de parler en public :", listOf("Avec votre permission", "Taisez-vous", "Alors"), 0, "Formule polie."), q("En partant :", listOf("Bonne journée", "Bonjour", "Bienvenue"), 0, "Bonne journée."))
)

private fun y10() = Extra(
    listOf(w("plus petit", "moins grand"), w("le moins cher", "le prix le plus bas"), w("autant que", "la même quantité que"), w("pire", "plus mauvais"), w("le pire", "le plus mauvais"), w("meilleur", "plus bon"), w("ressembler à", "avoir l'air de"), w("différent", "pas pareil")),
    listOf(w("Il court plus vite que moi.", "plus … que"), w("Ce marché est moins cher.", "moins + adjectif"), w("Elle chante aussi bien que sa sœur.", "aussi … que"), w("C'est le meilleur élève de la classe.", "superlatif")),
    listOf(l(0, "Ton frère est plus grand que toi ?"), l(1, "Oui, mais je suis plus rapide."), l(0, "Qui est le meilleur élève ?"), l(1, "C'est Awa, elle travaille plus que nous.")),
    listOf(q("bon → ___ (comparatif)", listOf("meilleur", "plus bon", "mieux"), 0, "Bon → meilleur."), q("bien → ___ (comparatif)", listOf("mieux", "meilleur", "plus bien"), 0, "Bien → mieux."),
        q("mauvais → ___ (comparatif)", listOf("pire", "plus mauvais bien", "mauvaiser"), 0, "Mauvais → pire."), q("aussi grand ___ lui", listOf("que", "comme", "de"), 0, "Aussi … que."))
)

private fun y11() = Extra(
    listOf(w("tous les matins", "chaque matin"), w("chaque soir", "tous les soirs"), w("à cette époque", "dans ce temps-là"), w("dans mon village", "là où j'habitais"), w("il y avait", "il existait"), w("c'était", "ça existait"), w("j'avais", "je possédais"), w("nous allions", "nous nous rendions")),
    listOf(w("À cette époque, il y avait un grand arbre.", "il y avait"), w("C'était un beau village.", "c'était"), w("J'avais un petit chat.", "j'avais"), w("Nous allions à l'école à pied.", "nous allions")),
    listOf(l(0, "Comment était ton village ?"), l(1, "C'était un petit village calme."), l(0, "Il y avait une école ?"), l(1, "Oui, nous y allions à pied.")),
    listOf(q("Il ___ un arbre. (avoir)", listOf("avait", "avais", "avoit"), 0, "Il avait."), q("C'___ beau. (être)", listOf("était", "étais", "été"), 0, "C'était."),
        q("Nous ___ (aller)", listOf("allions", "allons", "irions"), 0, "Nous allions."), q("Vous ___ (finir)", listOf("finissiez", "finissez", "finirez"), 0, "Vous finissiez."))
)

private fun y12() = Extra(
    listOf(w("août", "se prononce [ut] : le a ne s'entend pas"), w("fils", "se prononce [fis] : le l ne s'entend pas"), w("femme", "se prononce [fam]"), w("monsieur", "se prononce [məsjø]"), w("sept", "se prononce [sɛt] : le p est muet"), w("doigt", "se prononce [dwa] : le g et le t sont muets")),
    listOf(w("Les trois étudiants arrivent.", "liaison : trois-z-étudiants"), w("Ils ont un ami.", "liaison : ils-z-ont"), w("Mon fils est grand.", "fils [fis]"), w("Sept amis et huit enfants.", "sept [sɛt] / huit [ɥit]")),
    listOf(l(0, "Tu prononces comment ce mot ?"), l(1, "On dit [fam], pas [fɛm]."), l(0, "Et le mot « sept » ?"), l(1, "On prononce [sɛt] : le p ne se dit pas.")),
    listOf(q("Dans « sept », le p :", listOf("ne se prononce pas", "se prononce fort", "devient b"), 0, "Le p est muet."), q("Liaison : « les enfants »", listOf("lez enfants", "les enfants (s dit)", "le enfants"), 0, "Liaison en z."),
        q("Dans « ils parlent », le -ent :", listOf("ne se prononce pas", "se prononce", "devient an"), 0, "-ent muet."), q("Dans « fils », le l :", listOf("ne se prononce pas", "se prononce", "devient s"), 0, "Le l est muet."))
)

private fun y13() = Extra(
    listOf(w("bien reçu", "message bien arrivé"), w("je reviens vers vous", "je vous réponds plus tard"), w("pièce jointe", "fichier joint à un message"), w("à bientôt", "formule amicale de fin"), w("cher Monsieur", "début de lettre"), w("chère Madame", "début de lettre"), w("je vous prie d'agréer", "formule de fin de lettre formelle"), w("objet", "sujet du message")),
    listOf(w("Chère Madame, je vous écris pour…", "début de lettre formelle"), w("Je reviens vers vous demain.", "promettre une réponse"), w("Vous trouverez ma candidature en pièce jointe.", "joindre un document"), w("À bientôt et bonne journée.", "fin amicale")),
    listOf(l(0, "Comment je termine ma lettre ?"), l(1, "Écris : Je vous prie d'agréer mes salutations distinguées."), l(0, "Et pour un ami ?"), l(1, "Écris simplement : À bientôt !")),
    listOf(q("Début d'une lettre formelle :", listOf("Chère Madame,", "Salut !", "Yo !"), 0, "Chère Madame."), q("Fin amicale :", listOf("À bientôt !", "Je vous prie d'agréer…", "Veuillez recevoir…"), 0, "À bientôt."),
        q("« Pièce jointe » =", listOf("fichier joint", "pièce de théâtre", "pièce d'argent"), 0, "Fichier joint."), q("« Je vous prie d'agréer… » est…", listOf("une formule de fin", "un début", "une question"), 0, "Formule de fin."))
)

private fun y14() = Extra(
    listOf(w("un emploi", "un travail payé"), w("un entretien", "rendez-vous pour être embauché"), w("un contrat", "papier signé pour travailler"), w("une expérience", "ce qu'on a déjà fait"), w("un collègue", "personne qui travaille avec toi"), w("une entreprise", "société qui travaille"), w("un salaire", "argent du travail"), w("un horaire", "heures de travail")),
    listOf(w("J'ai un entretien demain.", "entretien"), w("Je travaille dans une entreprise.", "entreprise"), w("Mon collègue est gentil.", "collègue"), w("Je cherche un emploi.", "emploi")),
    listOf(l(0, "Tu as un nouvel emploi ?"), l(1, "Oui, j'ai un entretien demain."), l(0, "Tu as de l'expérience ?"), l(1, "Oui, j'ai travaillé deux ans dans un magasin.")),
    listOf(q("« Chercher du travail » :", listOf("chercher un emploi", "perdre un emploi", "finir un emploi"), 0, "Chercher un emploi."), q("« Salaire » :", listOf("l'argent du travail", "le chef", "le métier"), 0, "Le salaire."),
        q("« Collègue » :", listOf("personne qui travaille avec toi", "ton patron", "ton client"), 0, "Collègue."), q("« Entretien » (emploi) :", listOf("rendez-vous pour l'embauche", "réparation", "repas"), 0, "Entretien d'embauche."))
)

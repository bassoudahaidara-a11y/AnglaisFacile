package com.bassouda.anglais

// Chapitres de BASE : alphabet, prononciation, lecture (anglais et français).
private fun t(fr: String, bm: String) = Tip(fr, bm)
private fun w(en: String, fr: String, bm: String = fr) = Word(en, fr, bm)
private fun l(who: Int, en: String, fr: String = "") = Line(who, en, fr)
private fun q(q: String, o: List<String>, a: Int, why: String) = Quiz(q, o, a, why)

val EN_INTRO: List<Chapter> by lazy { listOf(ei1(), ei2(), ei3(), ei4(), ei5(), ei6()) }
val FR_INTRO: List<Chapter> by lazy { listOf(fi1(), fi2(), fi3()) }

// ======================================================================= ANGLAIS
private fun ei1() = Chapter(
    "🔤", "L'alphabet anglais : 26 lettres et leurs noms", "Angilɛkan alfabɛ : sɛbɛnnin 26",
    "L'alphabet anglais a 26 lettres, comme le français, mais les NOMS des lettres se disent très différemment. Dans ce grand chapitre tu apprends à dire chaque lettre, à épeler ton nom et un mot, à dire « double S » et à donner ton adresse e-mail. Touche chaque lettre pour l'écouter, puis répète à voix haute plusieurs fois.",
    "Angilɛkan alfabɛ la sɛbɛnnin 26 bɛ yen, i n'a fɔ faransikan na, nka u tɔgɔw bɛ yɛlɛma kosɛbɛ. I bɛna u kalan, ka i tɔgɔ sɛbɛn lɛtɛrɛ la ani ka i ka e-mail fɔ.",
    listOf(
        t("26 lettres : 5 voyelles (A, E, I, O, U) et 21 consonnes. Le Y joue parfois le rôle d'une voyelle (my, happy). Il n'y a PAS d'accents en anglais (é, è, à, ç n'existent pas, sauf dans des mots empruntés comme café).", "Sɛbɛnnin 26 : voyelle 5, consonne 21. Accent tɛ angilɛkan na."),
        t("Le NOM d'une lettre n'est pas son SON : la lettre A s'appelle [éï], mais dans « apple » elle fait [a]. On apprend d'abord les noms (pour épeler), puis les sons (pour lire : chapitres suivants).", "Sɛbɛnnin tɔgɔ ≠ a kan."),
        t("Pour épeler, on dit chaque lettre avec une courte pause. Deux lettres identiques : on dit « double » + la lettre. Moussa = M-O-U-double S-A. Letter = L-E-double T-E-R.", "Lettre fila ɲɔgɔn : double + lettre."),
        t("Majuscule = capital letter ; minuscule = small letter. Le « I » (je) s'écrit toujours en majuscule. Les noms propres, les jours et les mois prennent une majuscule : Mali, Monday, May.", "I, Mali, Monday : capital letter."),
        t("Z : en anglais américain « zee » [zi] ; en anglais britannique « zed » [zèd]. Les deux sont corrects. Dans une adresse e-mail : @ = « at », . = « dot », _ = « underscore », - = « dash ».", "Z = zee ou zed. @ = at ; . = dot.")
    ),
    listOf(
        t("Lettres dont le nom est TRÈS différent du français : A [éï], E [i], I [aï], G [dji], J [djéï], K [kéï], R [ar], U [iou], W [dœbeul-iou], Y [ouaï], H [éïtch].", "A, E, I, G, J, K, R, U, W, Y, H : yɛlɛma."),
        t("Piège principal : E se dit « i » et I se dit « aï ». Si tu dis « eu » pour E et « i » pour I, un anglophone ne comprend pas. Entraîne-toi chaque jour sur E-I-A-G-J-H.", "E = i ; I = aï."),
        t("Le H se prononce en anglais (hat, house), alors qu'il est souvent muet en français (l'homme). Souffle un peu d'air : hhhat.", "H bɛ fɔ angilɛkan na.")
    ),
    listOf(
        w("A", "[éï] · apple (pomme)"), w("B", "[bi] · ball (ballon)"), w("C", "[si] · cat (chat)"), w("D", "[di] · dog (chien)"), w("E", "[i] · egg (œuf)"),
        w("F", "[èf] · fish (poisson)"), w("G", "[dji] · goat (chèvre)"), w("H", "[éïtch] · house (maison)"), w("I", "[aï] · ice (glace)"), w("J", "[djéï] · juice (jus)"),
        w("K", "[kéï] · key (clé)"), w("L", "[èl] · lion (lion)"), w("M", "[èm] · moon (lune)"), w("N", "[èn] · night (nuit)"), w("O", "[ô] · orange (orange)"),
        w("P", "[pi] · pen (stylo)"), w("Q", "[kiou] · queen (reine)"), w("R", "[ar] · rice (riz)"), w("S", "[ès] · sun (soleil)"), w("T", "[ti] · tree (arbre)"),
        w("U", "[iou] · umbrella (parapluie)"), w("V", "[vi] · village (village)"), w("W", "[dœbeul-iou] · water (eau)"), w("X", "[èks] · box (boîte)"), w("Y", "[ouaï] · yellow (jaune)"), w("Z", "[zi] ou [zèd] · zebra (zèbre)")
    ),
    listOf(
        w("How do you spell your name?", "Comment épelles-tu ton nom ?"), w("M-O-U-double S-A.", "On dit « double S » pour SS."), w("Can you spell that, please?", "Peux-tu épeler, s'il te plaît ?"),
        w("A for apple, B for ball, C for cat.", "alphabet avec des mots"), w("D for dog, E for egg, F for fish.", "alphabet avec des mots"), w("G for goat, H for house, I for ice.", "alphabet avec des mots"),
        w("J for juice, K for key, L for lion.", "alphabet avec des mots"), w("M for moon, N for night, O for orange.", "alphabet avec des mots"), w("P for pen, Q for queen, R for rice.", "alphabet avec des mots"),
        w("S for sun, T for tree, U for umbrella.", "alphabet avec des mots"), w("V for village, W for water, X for box.", "alphabet avec des mots"), w("Y for yellow, Z for zebra.", "alphabet avec des mots"),
        w("My email is moussa dot traore at gmail dot com.", "adresse e-mail dite à voix haute")
    ),
    listOf(
        l(0, "How do you spell your name?", "Comment épelles-tu ton nom ?"), l(1, "M-O-U-double S-A.", "M-O-U-double S-A."),
        l(0, "Can you spell your family name too?", "Peux-tu épeler ton nom de famille aussi ?"), l(1, "T-R-A-O-R-E. Traoré.", "T-R-A-O-R-E."),
        l(0, "And what is your email?", "Et ton e-mail ?"), l(1, "M-O-U-S-S-A, dot, T-R-A-O-R-E, at, G-mail, dot, com.", "adresse e-mail"),
        l(0, "Is that with one S or two?", "C'est avec un S ou deux ?"), l(1, "Two S. Double S.", "Deux S."),
        l(0, "Thank you. I got it.", "Merci. J'ai compris."), l(1, "Perfect!", "Parfait !"),
        l(0, "What is your phone number?", "Quel est ton numéro ?"), l(1, "Zero, seven, five, two, one.", "0 7 5 2 1")
    ),
    listOf(
        q("Le nom de la lettre E se dit :", listOf("[i]", "[é]", "[eu]"), 0, "E = [i] en anglais."),
        q("Quelle lettre se dit [djéï] ?", listOf("J", "G", "K"), 0, "J = [djéï] ; G = [dji]."),
        q("Le nom de la lettre I se dit :", listOf("[i]", "[aï]", "[éï]"), 1, "I = [aï]."),
        q("« Double S » veut dire :", listOf("SS", "S2", "S+S+S"), 0, "Double S = SS."),
        q("Combien y a-t-il de lettres ?", listOf("24", "26", "28"), 1, "26 lettres."),
        q("La lettre W se dit :", listOf("[dœbeul-iou]", "[vé]", "[ouaï]"), 0, "W = double-u."),
        q("@ dans un e-mail se dit :", listOf("at", "dot", "dash"), 0, "@ = at."),
        q("La lettre H en anglais :", listOf("se prononce [éïtch]", "est toujours muette", "se dit [ach]"), 0, "H = [éïtch].")
    )
)

private fun ei2() = Chapter(
    "🅰️", "Les voyelles : sons courts, sons longs et groupes de voyelles", "Voyelle : kan surunw ani kan janw",
    "Les voyelles A E I O U changent de son selon les lettres autour. Ce grand chapitre t'apprend les sons courts (cat, bed, sit, hot, cup), les sons longs avec le « e magique » (cake, bike, home), les groupes de voyelles (ee, ea, ai, oa, oo, ou…) et le fameux son neutre [e] (schwa), le plus fréquent en anglais.",
    "Voyelle A E I O U kan bɛ yɛlɛma ni sɛbɛnnin tɔw ye. I bɛna kan surunw, kan janw ani voyelle fila-fila kalan.",
    listOf(
        t("Sons courts (mot court avec une consonne après la voyelle) : a [a] cat, e [è] bed, i [i] sit, o [o] hot, u [eu court] cup.", "Kan surunw : cat, bed, sit, hot, cup."),
        t("Le « e magique » : un e muet à la fin rend la voyelle précédente LONGUE (elle dit son nom) : cap → cape [kéïp], kit → kite [kaït], hop → hope [hôp], cut → cute [kiout].", "E muet laban : voyelle ja : cap → cape, kit → kite."),
        t("Groupes de voyelles : ee [i] tree · ea [i] eat · ai / ay [éï] rain, day · oa [ô] boat · oo [ou] moon · oo [u court] book · ou / ow [aou] house, cow · ow [ô] snow · oi / oy [oï] coin, boy · au / aw [o] autumn, saw · ie [aï] pie · igh [aï] night.", "ee, ea, ai, ay, oa, oo, ou, ow, oi, oy."),
        t("Voyelle + R : ar [ar] car · or [or] for · er / ir / ur [eur] her, bird, turn. Le r après une voyelle se prononce légèrement.", "ar, or, er, ir, ur."),
        t("Le son neutre [e] (schwa) : dans les syllabes non accentuées la voyelle devient faible [e] : about [ebaout], teacher [titcher], banana [benane]. C'est le son le plus fréquent de l'anglais.", "Schwa [e] : kan fanba."),
        t("Il y a des exceptions : bread [brèd] (ea court), put [put], love [leuv]. On les apprend par cœur au fur et à mesure.", "Exception dɔw bɛ yen : bread, put, love.")
    ),
    listOf(
        t("Le français a des sons que l'anglais n'a pas : le u français [y] (tu, rue) n'existe pas en anglais ; cup n'est PAS [kyp] mais [keup]. Le « eu » de peur est différent du [eu] anglais.", "u faransi [y] tɛ angilɛkan na."),
        t("Il n'y a PAS de voyelles nasales en anglais : « man », « ton », « on » ne se prononcent pas comme les mots français « an », « on ». On prononce le N normalement.", "Nasale tɛ angilɛkan na."),
        t("Beaucoup de Français disent « i » court à la place de « i » long : ship [chip] (bateau) ≠ sheep [chip long] (mouton). La durée de la voyelle change le sens.", "ship ≠ sheep : kan jan ni kan surun."),
        t("Le e final reste muet : home [hôm], like [laïk], name [néïm]. Ne dis jamais « home-eu ».", "E laban tɛ fɔ.")
    ),
    listOf(
        w("cat", "[kat] chat"), w("bed", "[bèd] lit"), w("sit", "[sit] s'asseoir"), w("hot", "[hot] chaud"), w("cup", "[keup] tasse"),
        w("cake", "[kéïk] gâteau"), w("bike", "[baïk] vélo"), w("home", "[hôm] maison"), w("use", "[iouz] utiliser"), w("tree", "[tri] arbre"),
        w("eat", "[it] manger"), w("rain", "[réïn] pluie"), w("day", "[déï] jour"), w("boat", "[bôt] bateau"), w("moon", "[moun] lune"),
        w("book", "[bouk] livre"), w("house", "[haous] maison"), w("cow", "[kaou] vache"), w("snow", "[snô] neige"), w("coin", "[koïn] pièce"),
        w("boy", "[boï] garçon"), w("saw", "[so] a vu"), w("pie", "[paï] tarte"), w("night", "[naït] nuit"), w("car", "[kar] voiture"),
        w("for", "[for] pour"), w("her", "[heur] elle (possessif)"), w("bird", "[beurd] oiseau"), w("turn", "[teurn] tourner"), w("about", "[ebaout] à propos de"), w("teacher", "[titcher] professeur"), w("bread", "[brèd] pain")
    ),
    listOf(
        w("The cat sat on the mat.", "sons courts : a"), w("I like my bike.", "i long avec e magique"), w("The boy has a coin.", "oy / oi"),
        w("It is a rainy day.", "ai / ay"), w("The moon is bright at night.", "oo / igh"), w("I read a book at home.", "oo court / o long"),
        w("The cow is in the house.", "ow / ou [aou]"), w("The bird turns her head.", "ir / ur / er"), w("A teacher about to eat a cake.", "schwa et e magique"),
        w("It is cold and there is snow.", "ow [ô]"), w("I saw a boat on the water.", "aw / oa"), w("Use the cup for the tea.", "u / e magique")
    ),
    listOf(
        l(0, "Say this word: cap.", "Dis ce mot : cap."), l(1, "Cap. [kap].", "cap = casquette"),
        l(0, "Now add an e: cape.", "Maintenant ajoute un e : cape."), l(1, "Cape. [kéïp]. The a is long now.", "Le a devient long."),
        l(0, "Good! What about hop and hope?", "Bien ! Et hop et hope ?"), l(1, "Hop [hop] and hope [hôp].", "o court / o long"),
        l(0, "And kit and kite?", "Et kit et kite ?"), l(1, "Kit [kit] and kite [kaït].", "i court / i long"),
        l(0, "Excellent. Now ship and sheep.", "Excellent. Maintenant ship et sheep."), l(1, "Ship is short, sheep is long.", "ship = court ; sheep = long"),
        l(0, "You are learning fast!", "Tu apprends vite !"), l(1, "Thank you! I practice every day.", "Merci ! Je pratique chaque jour.")
    ),
    listOf(
        q("« cake » se prononce :", listOf("[kak]", "[kéïk]", "[kèk]"), 1, "a + e magique = [éï]."),
        q("« bike » :", listOf("[bik]", "[baïk]", "[bèk]"), 1, "i + e magique = [aï]."),
        q("« moon » contient le son :", listOf("[ou] long", "[o]", "[u] court"), 0, "oo long : [ou]."),
        q("« house » se prononce :", listOf("[haous]", "[hous]", "[hoz]"), 0, "ou = [aou]."),
        q("Quel mot a le son [oï] ?", listOf("boy", "bay", "bee"), 0, "oy = [oï]."),
        q("Le son le plus fréquent :", listOf("le schwa [e]", "le [ou] long", "le [y]"), 0, "Schwa."),
        q("L'anglais a des voyelles nasales :", listOf("oui", "non"), 1, "Non : man ≠ « an » français."),
        q("« hop » + e magique :", listOf("hope", "hoppe", "hop-e"), 0, "hope [hôp].")
    )
)

private fun ei3() = Chapter(
    "🗣️", "Les consonnes et les groupes de lettres (th, sh, ch, ph, gh, ng, kn…)", "Consonne ani sɛbɛnnin ɲɔgɔn (th, sh, ch…)",
    "Les consonnes anglaises ressemblent au français, mais certaines sont très différentes : TH, H, R, W, NG. Dans ce grand chapitre tu apprends à bouger ta langue et tes lèvres pour les prononcer, et à reconnaître les groupes de lettres (sh, ch, ph, gh, kn, wr…) et les lettres muettes.",
    "Consonne caman bɛ ɲɔgɔn ma faransikan ni angilɛkan cɛ, nka dɔw ka gɛlɛn : TH, H, R, W, NG. I bɛna kalan ka i ka nɛnɛ ni i ka dalaw bɔ cogo ɲuman.",
    listOf(
        t("TH a deux sons. [θ] sans voix : think, three, thank (langue entre les dents, souffle). [ð] avec voix : this, that, the (langue entre les dents, avec vibration). Ne remplace pas par [s], [z], [t] ou [d].", "TH : nɛnɛ bɛ cɛ ni ɲin cɛ."),
        t("SH = [ʃ] comme le « ch » français de chat : ship, she, shop. CH = [tch] : chair, cheese, church. J et G doux = [dj] : jam, gentle.", "SH = ch faransi ; CH = tch ; J = dj."),
        t("PH = [f] : phone, photo. GH : muet dans night, though ; [f] dans laugh, enough. NG = [ŋ] nasal doux : sing, king (ne dis pas « ing-g »). CK = [k] : back, black. WH = [w] : what, where.", "PH = f ; NG ; CK = k ; WH = w."),
        t("Lettres muettes : KN → [n] (know, knife) · WR → [r] (write, wrong) · MB final → [m] (comb, climb) · GN → [n] (sign) · LK → talk, walk (le l est muet).", "kn, wr, mb : lettre dɔ tɛ fɔ."),
        t("C et G : devant e, i, y → doux (c = [s] city, g = [dj] gentle) ; sinon durs (c = [k] cat, g = [g] go). Exceptions : get, give, girl.", "c, g + e, i, y : doux."),
        t("R : la langue ne touche jamais le palais et ne se roule pas ; les lèvres sont un peu arrondies. H : on souffle (hhh). W : lèvres arrondies [w]. V : dents sur la lèvre inférieure ≠ B : lèvres fermées. S = [s] sun, mais [z] dans easy, is, dogs. X = [ks] box. QU = [kw] queen.", "R, H, W, V, S, X, QU.")
    ),
    listOf(
        t("En anglais les consonnes FINALES se prononcent : hat [hat], bed [bèd], big [big]. En français elles sont souvent muettes (petit, grand).", "Consonne laban bɛ fɔ angilɛkan na."),
        t("CH français [ʃ] ≠ CH anglais [tch] : chef [chèf] (mot emprunté) mais chair [tchèr]. SH est le « ch » du français.", "ch angilɛkan = tch."),
        t("TH : les Français disent souvent « s » ou « z » (sink pour think, zis pour this). Mets VRAIMENT la langue entre les dents : c'est le son qui montre que tu parles bien anglais.", "TH : nɛnɛ ka kan ka bɔ ɲin cɛ."),
        t("Le H : « house » commence par un souffle ; « hour » et « honest » ont un h muet (our, onest).", "hour, honest : h tɛ fɔ.")
    ),
    listOf(
        w("think", "[θink] penser"), w("three", "[θri] trois"), w("thank", "[θank] remercier"), w("this", "[ðis] ceci"), w("that", "[ðat] cela"), w("the", "[ðe] le / la / les"),
        w("ship", "[chip] bateau"), w("shop", "[chop] boutique"), w("she", "[chi] elle"), w("chair", "[tchèr] chaise"), w("cheese", "[tchiz] fromage"), w("church", "[tcheurtch] église"),
        w("phone", "[fôn] téléphone"), w("photo", "[fôtô] photo"), w("laugh", "[laf] rire"), w("enough", "[inef] assez"), w("night", "[naït] nuit (gh muet)"),
        w("sing", "[sing] chanter"), w("king", "[king] roi"), w("back", "[bak] dos / arrière"), w("black", "[blak] noir"), w("what", "[wot] quoi"), w("where", "[wèr] où"),
        w("know", "[nô] savoir (k muet)"), w("knife", "[naïf] couteau"), w("write", "[raït] écrire (w muet)"), w("wrong", "[rong] faux"), w("climb", "[claïm] grimper (b muet)"),
        w("city", "[siti] ville (c doux)"), w("gentle", "[djèntl] doux (g doux)"), w("go", "[gô] aller (g dur)"), w("queen", "[kouin] reine"), w("hour", "[aouer] heure (h muet)")
    ),
    listOf(
        w("Three thin thieves thought about Thursday.", "th sans voix"), w("This is that and that is this.", "th avec voix"), w("She sells sea shells on the seashore.", "s et sh"),
        w("Which chair is cheap?", "wh et ch"), w("I know the knife is in the kitchen.", "kn muet"), w("Write the wrong word again.", "wr muet"),
        w("The city is gentle at night.", "c doux, g doux"), w("I laugh when I sing.", "gh = f ; ng"), w("I have enough photos on my phone.", "ph et gh = f"),
        w("It takes an hour to climb.", "h et b muets"), w("The king asked the queen a question.", "ng, qu"), w("Hello, my name is Moussa. I am happy.", "h souffle")
    ),
    listOf(
        l(0, "Say: think.", "Dis : think."), l(1, "Sink?", "Il dit « sink » (mauvais)"),
        l(0, "No, put your tongue between your teeth: think.", "Non, mets la langue entre les dents : think."), l(1, "Think. Thank you. Three.", "think, thank, three"),
        l(0, "Very good! Now say: ship and chip.", "Très bien ! Maintenant : ship et chip."), l(1, "Ship [chip]. Chip [tchip].", "sh et ch"),
        l(0, "Excellent. What is the k in knife?", "Excellent. Que fait le k dans knife ?"), l(1, "The k is silent. Knife [naïf].", "k muet"),
        l(0, "And the w in write?", "Et le w dans write ?"), l(1, "Silent too. Write [raït].", "w muet"),
        l(0, "You are a star!", "Tu es une star !"), l(1, "Thank you. I will practice every day.", "Merci. Je pratiquerai chaque jour.")
    ),
    listOf(
        q("« think » commence par :", listOf("[θ] langue entre les dents", "[s]", "[t]"), 0, "TH = langue entre les dents."),
        q("« ship » se prononce :", listOf("[chip]", "[tchip]", "[sip]"), 0, "sh = [ch]."),
        q("« chair » commence par :", listOf("[tch]", "[ch]", "[k]"), 0, "ch = [tch]."),
        q("« phone » commence par :", listOf("[f]", "[p]", "[ph]"), 0, "ph = [f]."),
        q("Dans « know », la lettre muette :", listOf("k", "n", "w"), 0, "kn → [n]."),
        q("Dans « write », la lettre muette :", listOf("w", "r", "t"), 0, "wr → [r]."),
        q("« city » commence par :", listOf("[s]", "[k]", "[ch]"), 0, "c devant i = [s]."),
        q("Le h de « hour » :", listOf("est muet", "se prononce fort", "devient k"), 0, "Hour = [aouer].")
    )
)

private fun ei4() = Chapter(
    "📖", "Comment lire en anglais : syllabes, accent, rythme et intonation", "Angilɛkan kalan cogo",
    "Lire en anglais, ce n'est pas lire lettre par lettre. Il faut découper en syllabes, trouver la syllabe forte (l'accent tonique), faire les syllabes faibles très courtes et monter ou descendre la voix. Ce grand chapitre te donne les règles de lecture pour lire n'importe quel mot et toute phrase.",
    "Angilɛkan kalan tɛ sɛbɛnnin kelen kelen kalan ye. I ka kan ka mɔ kɛ syllabe la, ka syllabe fanga lɔn ani ka kan jigin walima ka a yɛlɛ.",
    listOf(
        t("Un mot a autant de syllabes que de sons de voyelles : cat (1), ta-ble (2), ba-na-na (3), ed-u-ca-tion (4). Sépare toujours : pen-cil, hos-pi-tal, un-der-stand.", "Syllabe : kan voyelle hakɛ."),
        t("L'ACCENT TONIQUE : une syllabe est plus forte, plus longue et plus haute. Noms et adjectifs de 2 syllabes : souvent la 1re (TAble, DOCtor, HAPpy). Verbes de 2 syllabes : souvent la 2e (beGIN, reLAX, deCIDE).", "Syllabe fanga : TAble, beGIN."),
        t("Mots en -tion, -sion, -ic, -ity : l'accent est juste avant la terminaison : eduCAtion, teleVIsion, ecoNOMic, uniVERsity.", "-tion, -sion, -ic, -ity : accent ka kɛ a ɲɛ."),
        t("Les syllabes faibles contiennent le son neutre [e] : about [ebaout], teacher [titcher], banana [benane]. Dis-les très vite et très courtes.", "Syllabe fan tɛ : [e]."),
        t("Rythme de la phrase : on accentue les mots importants (noms, verbes, adjectifs) et on dit vite les petits mots (a, the, to, of, and) : « I want to GO to the MARket » [aï wan-te GO te-de MARkit].", "Kuma fanba : accent. Kuma fitinin : teliya."),
        t("Intonation : la voix MONTE ↗ pour une question oui/non (Are you ready?) et DESCEND ↘ pour une phrase normale ou une question en what / where / how (Where do you live?). Dans une liste : ↗ ↗ ↘ (apples, mangoes, and rice).", "Kan bɛ yɛlɛ ɲininkali la, a bɛ jigin kuma la.")
    ),
    listOf(
        t("En français, on accentue la DERNIÈRE syllabe et le rythme est régulier. En anglais l'accent change de place et le rythme est irrégulier. C'est pour cela que beaucoup de francophones sont difficiles à comprendre : ils disent doctOR au lieu de DOCtor.", "Faransikan na accent kɔfɛ ; angilɛkan na a bɛ yɛlɛma."),
        t("Deux mots écrits pareil peuvent avoir un accent différent : REcord (nom) / reCORD (verbe), PREsent (cadeau) / preSENT (présenter), IMport / imPORT.", "Mot kelen : accent yɛlɛma : REcord / reCORD."),
        t("Lettres muettes à connaître : listen [lisn], castle [kasl], Wednesday [wènzdéï], island [aïlend], answer [anser], half [haf], walk [wok], talk [tok], honest [onist], hour [aouer].", "listen, castle, Wednesday, island : lettre tɛ fɔ."),
        t("Utilise le dictionnaire : le signe [ˈ] avant une syllabe montre l'accent : [ˈteibl]. Cherche aussi l'audio d'un mot dans le dictionnaire de ton téléphone.", "Dictionnaire bɛ accent jira.")
    ),
    listOf(
        w("table", "TAble : accent sur la 1re syllabe"), w("doctor", "DOCtor : accent sur la 1re"), w("happy", "HAPpy : accent sur la 1re"), w("begin", "beGIN : accent sur la 2e (verbe)"),
        w("relax", "reLAX : accent sur la 2e (verbe)"), w("decide", "deCIDE : accent sur la 2e (verbe)"), w("banana", "baNAna : accent sur la 2e"), w("education", "eduCAtion : avant -tion"),
        w("television", "TElevision : 1re syllabe forte"), w("economic", "ecoNOMic : avant -ic"), w("university", "uniVERsity : avant -ity"), w("computer", "comPUter : accent sur la 2e"),
        w("hospital", "HOSpital : accent sur la 1re"), w("understand", "underSTAND : accent sur la 3e"), w("tomorrow", "toMORrow : accent sur la 2e"), w("yesterday", "YESterday : accent sur la 1re"),
        w("listen", "[lisn] : t muet"), w("castle", "[kasl] : t muet"), w("Wednesday", "[wènzdéï] : d muet"), w("island", "[aïlend] : s muet"),
        w("answer", "[anser] : w muet"), w("half", "[haf] : l muet"), w("walk", "[wok] : l muet"), w("talk", "[tok] : l muet"),
        w("honest", "[onist] : h muet"), w("hour", "[aouer] : h muet"), w("record", "REcord (nom) / reCORD (verbe)"), w("present", "PREsent (cadeau) / preSENT (présenter)"),
        w("water", "[woter] : 2 syllabes, accent sur la 1re"), w("people", "[pipl] : 2 syllabes")
    ),
    listOf(
        w("I want to go to the market.", "mots importants : want, go, market"), w("Are you ready?", "question oui/non : la voix monte"), w("Where do you live?", "question en where : la voix descend"),
        w("I like apples, mangoes and rice.", "liste : monte, monte, descend"), w("The doctor is in the hospital.", "accent : DOCtor, HOSpital"), w("Please begin and relax.", "accent : beGIN, reLAX"),
        w("I listen to the radio on Wednesday.", "t et d muets"), w("The answer is half right.", "w et l muets"), w("We talk and walk every day.", "l muet"),
        w("It is an honest hour.", "h muet"), w("I have a present for you.", "PREsent = cadeau"), w("We will present the record.", "preSENT, REcord")
    ),
    listOf(
        l(0, "How do you say this word: doctor?", "Comment dis-tu ce mot : doctor ?"), l(1, "DOC-tor. The stress is on the first syllable.", "DOC-tor : accent sur la 1re syllabe."),
        l(0, "Good. And begin?", "Bien. Et begin ?"), l(1, "be-GIN. The stress is on the second syllable.", "be-GIN : accent sur la 2e."),
        l(0, "Now read this: I want to go to the market.", "Lis maintenant : I want to go to the market."), l(1, "I want to GO to the MARket.", "On accentue go et market."),
        l(0, "Perfect! Is this a question? Are you ready?", "Parfait ! C'est une question ? Are you ready ?"), l(1, "Yes. My voice goes up at the end.", "Oui. La voix monte à la fin."),
        l(0, "And where do you live?", "Et where do you live ?"), l(1, "My voice goes down at the end.", "La voix descend à la fin."),
        l(0, "Great reading!", "Belle lecture !"), l(1, "Thank you. I read every day.", "Merci. Je lis chaque jour.")
    ),
    listOf(
        q("Combien de syllabes dans « banana » ?", listOf("2", "3", "4"), 1, "ba-na-na."),
        q("Accent de « doctor » :", listOf("DOCtor", "docTOR", "les deux"), 0, "Nom de 2 syllabes : 1re."),
        q("Accent de « begin » :", listOf("BEgin", "beGIN"), 1, "Verbe : 2e syllabe."),
        q("Dans « listen », la lettre muette est :", listOf("t", "s", "n"), 0, "Listen = [lisn]."),
        q("Pour « Are you ready? » la voix :", listOf("monte", "descend", "reste plate"), 0, "Question oui/non : monte."),
        q("Pour « Where do you live? » la voix :", listOf("monte", "descend", "tremble"), 1, "Question en wh- : descend."),
        q("L'accent des mots en -tion tombe :", listOf("avant -tion", "sur -tion", "au début toujours"), 0, "eduCAtion."),
        q("« Wednesday » se dit :", listOf("[wènzdéï]", "[wèdnèsdéï]", "[vènèsdé]"), 0, "d muet.")
    )
)

private fun ei5() = Chapter(
    "🔟", "Les 65 mots les plus courants à lire par cœur", "Kuma 65 min bɛ ca",
    "Quelques dizaines de mots reviennent dans presque toutes les phrases anglaises : the, of, and, to, in, is, you, that, it… On les appelle les « sight words ». Si tu sais les lire et les reconnaître tout de suite, tu lis beaucoup plus vite. Ce grand chapitre t'apprend 65 de ces mots avec leur prononciation, des homophones à ne pas confondre et des phrases de lecture.",
    "Kuma dɔw bɛ ca angilɛkan na : the, of, and, to, in, is. Ni i b'u lɔn, i bɛ se ka kalan teliya.",
    listOf(
        t("Ces mots sont souvent faibles dans la phrase : the [ðe], a [e], of [ev], to [te], and [end], is [iz]. Ne les prononce pas fort : accentue plutôt les noms et les verbes.", "Kuma fitinin : the, a, of, to."),
        t("Mots à prononciation irrégulière : was [woz], are [ar], one [wan], two [tou], said [sèd], what [wot], who [hou], been [bin], could [koud], would [woud], people [pipl], water [woter].", "was, one, two, said, what, who."),
        t("Homophones (même prononciation, orthographe différente) : there / their / they're · to / too / two · no / know · see / sea · write / right · by / buy · hear / here · one / won · son / sun · be / bee.", "there/their, to/too/two : kan kelen, sɛbɛnni yɛlɛma."),
        t("Pour mieux les retenir : lis chaque jour 10 mots à voix haute, puis cache la traduction et essaie de la retrouver (cartes de mots de l'application).", "Don o don kuma 10 kalan.")
    ),
    listOf(
        t("« there » = là / il y a ; « their » = leur ; « they're » = ils sont. Les trois se disent [dèr] ! Le sens se trouve dans la phrase : « Their house is there. They're happy. »", "there, their, they're : kan kelen."),
        t("« to » (vers), « too » (aussi / trop), « two » (2) se disent [tou]. « I want to go too. »", "to, too, two : [tou]."),
        t("« a » devant un son de voyelle devient « an » : an apple, an hour (h muet), mais a university [iounivœrsiti] (commence par le son [iou]).", "a / an : kan ye fɔlɔ ye.")
    ),
    listOf(
        w("the", "[ðe] le / la / les"), w("of", "[ev] de"), w("and", "[end] et"), w("a / an", "[e] un / une"), w("to", "[te] à / pour / vers"), w("in", "[in] dans / en"),
        w("is", "[iz] est"), w("you", "[iou] tu / vous"), w("that", "[ðat] que / ce"), w("it", "[it] il / elle / ça"), w("he", "[hi] il"), w("she", "[chi] elle"),
        w("we", "[oui] nous"), w("they", "[ðéï] ils / elles"), w("I", "[aï] je"), w("was", "[woz] était"), w("were", "[weur] étaient"), w("are", "[ar] sont"),
        w("be", "[bi] être"), w("been", "[bin] été"), w("have", "[hav] avoir"), w("has", "[haz] a"), w("had", "[had] avait"), w("do", "[dou] faire"),
        w("for", "[for] pour"), w("on", "[on] sur"), w("at", "[at] à"), w("with", "[wið] avec"), w("from", "[from] de (origine)"), w("by", "[baï] par"),
        w("or", "[or] ou"), w("not", "[not] ne … pas"), w("but", "[beut] mais"), w("what", "[wot] quoi"), w("when", "[wèn] quand"), w("where", "[wèr] où"),
        w("who", "[hou] qui"), w("how", "[haou] comment"), w("which", "[witch] lequel"), w("all", "[ol] tout"), w("one", "[wan] un"), w("two", "[tou] deux"),
        w("can", "[kan] pouvoir"), w("will", "[wil] marque du futur"), w("would", "[woud] conditionnel"), w("could", "[koud] pourrait"), w("said", "[sèd] dit"), w("go", "[gô] aller"),
        w("see", "[si] voir"), w("look", "[louk] regarder"), w("make", "[méïk] faire"), w("like", "[laïk] aimer"), w("time", "[taïm] temps"), w("people", "[pipl] gens"),
        w("water", "[woter] eau"), w("my", "[maï] mon / ma / mes"), w("your", "[ior] ton / votre"), w("his", "[hiz] son (à lui)"), w("her", "[heur] son (à elle)"), w("their", "[ðèr] leur"),
        w("there", "[ðèr] là / il y a"), w("this", "[ðis] ce / ceci"), w("these", "[ðiz] ces"), w("first", "[feurst] premier"), w("no", "[nô] non")
    ),
    listOf(
        w("The cat is on the mat.", "phrase de base"), w("I have a book and a pen.", "I, have, a, and"), w("She is in the house with her mother.", "she, is, in, with, her"),
        w("What is your name? My name is Moussa.", "what, is, your, my"), w("Where do you live? I live in Mali.", "where, do, you, live, in"), w("They are at home, and we are at school.", "they, are, at, we"),
        w("Can you see the water? Yes, I can.", "can, see, water"), w("There is a boat, and their house is there.", "there / their"), w("I want to go to the market too.", "to / to / too"),
        w("He said that it was his time.", "said, that, was, his"), w("When will you come? I will come first.", "when, will, first"), w("One or two people could go.", "one, two, people, could")
    ),
    listOf(
        l(0, "Read this: The cat is on the mat.", "Lis : The cat is on the mat."), l(1, "The cat is on the mat. [ðe kat iz on ðe mat].", "lecture lente"),
        l(0, "Good! Now: what is your name?", "Bien ! Maintenant : what is your name ?"), l(1, "What is your name? My name is Moussa.", "lecture"),
        l(0, "How do you say there, their and they're?", "Comment dis-tu there, their, they're ?"), l(1, "They all sound the same: [dèr].", "Elles se disent toutes pareil : [dèr]."),
        l(0, "And to, too and two?", "Et to, too, two ?"), l(1, "[tou] — the same sound.", "[tou] : même son."),
        l(0, "Perfect! What is the past of be?", "Parfait ! Quel est le passé de be ?"), l(1, "Was and were. [woz], [weur].", "was / were"),
        l(0, "You know the most common words!", "Tu connais les mots les plus courants !"), l(1, "Now I read faster!", "Maintenant je lis plus vite !")
    ),
    listOf(
        q("« there », « their » et « they're » se disent :", listOf("de la même façon", "différemment", "[tèr] / [dir] / [teï]"), 0, "[dèr] pour les trois."),
        q("« two » se prononce :", listOf("[tou]", "[tvo]", "[tó]"), 0, "[tou]."),
        q("« was » se prononce :", listOf("[woz]", "[was]", "[vaz]"), 0, "[woz]."),
        q("« one » se prononce :", listOf("[wan]", "[on]", "[oné]"), 0, "[wan]."),
        q("« who » se prononce :", listOf("[hou]", "[wo]", "[ouho]"), 0, "[hou]."),
        q("« a » devant « hour » devient :", listOf("an", "a", "the"), 0, "h muet → an hour."),
        q("« to / too / two » :", listOf("même son", "3 sons"), 0, "[tou]."),
        q("« the » (faible) se dit :", listOf("[ðe]", "[té]", "[zi] toujours"), 0, "[ðe] devant consonne.")
    )
)

private fun ei6() = Chapter(
    "🎯", "Terminaisons, sons difficiles et faux amis", "Laban kanw ani kuma gɛlɛnw",
    "Les terminaisons -ed, -s, -tion, -ing, -ture et les mots difficiles (through, thought, enough, daughter…) font peur aux apprenants. Ce grand chapitre t'apprend à les prononcer correctement. Il te donne aussi les faux amis entre le français et l'anglais, ces mots qui se ressemblent mais ne veulent pas dire la même chose.",
    "Laban kanw bɛ gɛlɛya caman kɛ. Nin chapitre bɛ i dɛmɛ ka u fɔ ɲuman, ani ka faux amis lɔn.",
    listOf(
        t("-ed a 3 prononciations : [t] après un son sans voix (worked [workt], washed, helped) · [d] après un son avec voix (played [pléïd], cleaned, called) · [id] après t / d (wanted [wontid], needed, started).", "-ed : [t], [d] walima [id]."),
        t("-s / -es a 3 prononciations : [s] (books, cats) · [z] (dogs, days, plays) · [iz] après s, z, sh, ch, x (boxes, watches, buses, classes, dishes).", "-s : [s], [z] walima [iz]."),
        t("-tion = [chen] (station), -sion = [jen] (vision) ou [chen] (mission), -ture = [tcher] (picture, future), -ous = [es] (famous), -ing = [ing] avec un n doux (pas « ing-g »).", "-tion = [chen] ; -ture = [tcher] ; -ous = [es]."),
        t("Les groupes -ough et -ight : through [θrou], though [ðô], thought [θot], tough [teuf], cough [kof], enough [inef], bought [bot], daughter [doter] · night [naït], light [laït], right [raït], eight [éït], weigh [wéï].", "-ough, -ight : kan caman."),
        t("Mots avec deux prononciations selon le sens : read [rid] (lire) / read [rèd] (lu) · live [liv] (vivre) / live [laïv] (en direct) · wind [wind] (vent) / wind [waïnd] (enrouler).", "read [rid] / [rèd]."),
        t("Pour apprendre : écoute le mot (touche-le), répète 3 fois, puis dis-le dans une phrase. Les mots difficiles sont les plus utiles à bien dire !", "A lamɛn, a segin 3, a kɛ kuma la.")
    ),
    listOf(
        t("Faux amis : actually = en fait (≠ actuellement = currently) · library = bibliothèque (≠ librairie = bookshop) · sensible = raisonnable (≠ sensible = sensitive) · college = université / lycée (≠ collège) · location = emplacement (≠ location = rental) · journey = voyage (≠ journée = day) · attend = assister à (≠ attendre = wait) · eventually = finalement (≠ éventuellement = possibly) · pain = douleur (≠ pain = bread) · chair = chaise (≠ chair = flesh).", "Faux amis : actually, library, sensible, college."),
        t("Le piège de -ed : beaucoup de gens disent « work-ED » avec le e. Dis [workt], pas [work-èd]. Seulement après t ou d on entend [id] : wanted, needed.", "worked = [workt]."),
        t("Le piège de -ough : ces lettres s'écrivent pareil mais se disent différemment ! Apprends chaque mot séparément : through, though, thought, tough, cough, enough, bought.", "-ough : mot o mot ka kalan.")
    ),
    listOf(
        w("worked", "[workt] a travaillé"), w("played", "[pléïd] a joué"), w("wanted", "[wontid] a voulu"), w("books", "[bouks] livres"), w("dogs", "[dogz] chiens"), w("boxes", "[boksiz] boîtes"),
        w("station", "[stéïchen] gare"), w("vision", "[vijen] vision"), w("picture", "[piktcher] image"), w("famous", "[féïmes] célèbre"), w("through", "[θrou] à travers"), w("though", "[ðô] bien que"),
        w("thought", "[θot] pensée / pensé"), w("tough", "[teuf] dur"), w("cough", "[kof] toux"), w("enough", "[inef] assez"), w("bought", "[bot] a acheté"), w("daughter", "[doter] fille"),
        w("night", "[naït] nuit"), w("eight", "[éït] huit"), w("weigh", "[wéï] peser"), w("read", "[rid] lire / [rèd] lu"), w("live", "[liv] vivre / [laïv] en direct"), w("actually", "en fait (≠ actuellement)"),
        w("library", "bibliothèque (≠ librairie)"), w("sensible", "raisonnable (≠ sensible)"), w("college", "université (≠ collège)"), w("location", "emplacement (≠ location)"), w("journey", "voyage (≠ journée)"), w("attend", "assister à (≠ attendre)"),
        w("eventually", "finalement (≠ éventuellement)"), w("pain", "douleur (≠ pain)")
    ),
    listOf(
        w("I worked and played all day.", "-ed : [t] et [d]"), w("He wanted and needed some water.", "-ed : [id]"), w("The boxes and the watches are on the buses.", "-es : [iz]"),
        w("The dogs and the cats have books.", "-s : [z] et [s]"), w("The station has a famous picture.", "-tion, -ture, -ous"), w("I thought about it through the night.", "thought, through, night"),
        w("It was tough, but I have enough.", "tough, enough"), w("My daughter bought eight books.", "daughter, bought, eight"), w("Actually, I live near the library.", "faux amis"),
        w("I attend college on Monday.", "faux amis"), w("The journey was long, but eventually we arrived.", "faux amis"), w("I read the book yesterday and I read every day.", "read [rèd] / [rid]")
    ),
    listOf(
        l(0, "How do you say worked?", "Comment dis-tu worked ?"), l(1, "[workt], not work-ed.", "[workt], pas work-èd."),
        l(0, "And wanted?", "Et wanted ?"), l(1, "[wontid]. After t or d we hear [id].", "[wontid]. Après t ou d on entend [id]."),
        l(0, "What about boxes?", "Et boxes ?"), l(1, "[boksiz]. After x we say [iz].", "[boksiz]. Après x on dit [iz]."),
        l(0, "Is library a bookshop?", "Library, c'est une librairie ?"), l(1, "No, it is a place with free books: une bibliothèque.", "Non, c'est une bibliothèque."),
        l(0, "And actually?", "Et actually ?"), l(1, "It means en fait, not actuellement.", "Ça veut dire en fait, pas actuellement."),
        l(0, "You know the hard words now!", "Tu connais les mots difficiles maintenant !"), l(1, "Thank you, I will keep practicing.", "Merci, je vais continuer à pratiquer.")
    ),
    listOf(
        q("« worked » se prononce :", listOf("[workt]", "[workèd]", "[workd]"), 0, "[t] après un son sans voix."),
        q("« wanted » se prononce :", listOf("[wontid]", "[wontt]", "[wontd]"), 0, "[id] après t."),
        q("« boxes » se prononce :", listOf("[boksiz]", "[boks]", "[boksz]"), 0, "[iz] après x."),
        q("« library » veut dire :", listOf("bibliothèque", "librairie", "livre"), 0, "Faux ami : library = bibliothèque."),
        q("« actually » veut dire :", listOf("en fait", "actuellement", "activement"), 0, "Actually = en fait."),
        q("« enough » se prononce :", listOf("[inef]", "[inou]", "[inaf]"), 0, "ough = [ef] ici."),
        q("« station » se termine par :", listOf("[stéïchen]", "[stasion]", "[stéïsion]"), 0, "-tion = [chen]."),
        q("« pain » en anglais veut dire :", listOf("douleur", "pain", "peinture"), 0, "Pain = douleur.")
    )
)

// ======================================================================= FRANÇAIS
private fun fi1() = Chapter(
    "🔤", "L'alphabet français : les 26 lettres et comment épeler", "Faransi alfabɛ : sɛbɛnnin 26",
    "L'alphabet français a 26 lettres. Savoir dire chaque lettre te permet d'épeler ton nom, une adresse ou un mot au téléphone. Tu apprends aussi les accents (é, è, ê, à, ù, ç, ï, ë), le code d'épellation (A comme Anatole) et comment dire une adresse e-mail.",
    "Faransi alfabɛ la sɛbɛnnin 26 bɛ yen. Ni i b'u fɔ lɔn, i bɛ se ka i tɔgɔ, i ka adresi walima kuma sɛbɛn lɛtɛrɛ la telefɔni kan.",
    listOf(
        t("26 lettres : 6 voyelles (a, e, i, o, u, y) et 20 consonnes. Majuscules au début des phrases et pour les noms propres (Awa, Bamako, Mali).", "Sɛbɛnnin 26 : voyelle 6, consonne 20."),
        t("Les accents changent le son et le sens : é (accent aigu) [e] été · è (grave) [ɛ] mère · ê (circonflexe) [ɛ] fête · à, ù (grave) où, là · ç (cédille) [s] français · ï, ë (tréma) naïf, Noël. À l'écrit on ne peut pas les oublier.", "é, è, ê, à, ù, ç : accent ka kan."),
        t("Épeler un nom : on dit chaque lettre. Deux lettres identiques : « deux s » ou « double s ». Moussa = M-O-U-deux S-A. Au téléphone on peut ajouter « comme » : A comme Awa, B comme Bamako, M comme Moussa.", "A comme Awa : lettre ni tɔgɔ."),
        t("Code d'épellation traditionnel : Anatole, Berthe, Célestin, Désiré, Eugène, François, Gaston, Henri, Irma, Joseph, Kléber, Louis, Marcel, Nicolas, Oscar, Pierre, Quintal, Raoul, Suzanne, Thérèse, Ursule, Victor, William, Xavier, Yvonne, Zoé.", "Code d'épellation : Anatole, Berthe…"),
        t("Adresse e-mail : @ = « arobase », . = « point », - = « tiret », _ = « tiret du bas ». Exemple : moussa.traore@gmail.com → « moussa point traoré arobase gmail point com ».", "@ = arobase ; . = point.")
    ),
    listOf(
        t("Confusions fréquentes : G [jé] ≠ J [ji] ; E [œ] ≠ É [e] ; I [i] ≠ Y [i grec] ; K [ka] ≠ Q [ku] ; V [vé] ≠ B [bé] ; W [double vé] ; X [iks]. Entraîne-toi à dire G-J, B-V, K-Q lentement.", "G/J, B/V, K/Q ka kan ka ɲɔgɔn ɲɛ."),
        t("« Accents oubliés » : ecole ✗ → école ✓ · tres ✗ → très ✓ · francais ✗ → français ✓. Un accent oublié = une faute d'orthographe.", "Accent tɛ bɔ : ecole ✗ → école."),
        t("Les lettres n'ont pas toutes le même son que leur nom : la lettre C s'appelle [sé] mais « café » se dit avec [k]. On apprend d'abord les noms, puis les sons (chapitre suivant).", "Sɛbɛnnin tɔgɔ ≠ a kan.")
    ),
    listOf(
        w("A", "[a] · arbre"), w("B", "[bé] · banane"), w("C", "[sé] · café"), w("D", "[dé] · doigt"), w("E", "[œ] · école"), w("F", "[èf] · fleur"), w("G", "[jé] · girafe"),
        w("H", "[ach] · hôtel"), w("I", "[i] · île"), w("J", "[ji] · jardin"), w("K", "[ka] · kilo"), w("L", "[èl] · lune"), w("M", "[èm] · maison"), w("N", "[èn] · nuit"),
        w("O", "[o] · orange"), w("P", "[pé] · pain"), w("Q", "[ku] · question"), w("R", "[èr] · riz"), w("S", "[ès] · soleil"), w("T", "[té] · table"), w("U", "[u] · usine"),
        w("V", "[vé] · village"), w("W", "[double vé] · wagon"), w("X", "[iks] · xylophone"), w("Y", "[i grec] · yaourt"), w("Z", "[zèd] · zèbre")
    ),
    listOf(
        w("Comment ça s'écrit ?", "pour demander l'orthographe"), w("Ça s'écrit M-O-U-deux S-A.", "épeler un nom"), w("Pouvez-vous épeler votre nom, s'il vous plaît ?", "demande polie"),
        w("A comme Awa, B comme Bamako.", "code d'épellation"), w("C comme Célestin, D comme Désiré.", "code d'épellation"), w("M comme Marcel, O comme Oscar.", "code d'épellation"),
        w("Mon nom s'écrit avec un accent aigu.", "é"), w("Le mot « français » s'écrit avec un cédille.", "ç"), w("Mon e-mail : moussa point traoré arobase gmail point com.", "e-mail à voix haute"),
        w("Pouvez-vous répéter la lettre ?", "demander de répéter"), w("Majuscule ou minuscule ?", "question sur l'écriture"), w("Il y a deux L dans « belle ».", "double lettre")
    ),
    listOf(
        l(0, "Comment vous appelez-vous ?"), l(1, "Je m'appelle Moussa Traoré."), l(0, "Comment ça s'écrit ?"), l(1, "M-O-U-deux S-A. T-R-A-O-R-É, avec un accent aigu sur le E."),
        l(0, "Pouvez-vous épeler le nom de votre ville ?"), l(1, "B-A-M-A-K-O. B comme Bamako."), l(0, "Et votre adresse e-mail ?"),
        l(1, "Moussa point traoré arobase gmail point com."), l(0, "Merci. Je note : arobase, c'est bien ça ?"), l(1, "Oui, c'est ça. Merci beaucoup."), l(0, "De rien. À bientôt."), l(1, "Au revoir.")
    ),
    listOf(
        q("La lettre G se dit :", listOf("[jé]", "[ji]", "[gué]"), 0, "G = [jé]."),
        q("La lettre J se dit :", listOf("[ji]", "[jé]", "[ja]"), 0, "J = [ji]."),
        q("La lettre W se dit :", listOf("[double vé]", "[vé]", "[ou]"), 0, "W = double vé."),
        q("« @ » se dit :", listOf("arobase", "point", "tiret"), 0, "@ = arobase."),
        q("Pour deux S on dit :", listOf("deux S / double S", "S carré", "S plus S"), 0, "Deux s / double s."),
        q("Quel mot est bien écrit ?", listOf("francais", "français", "françias"), 1, "ç + ais."),
        q("La lettre Y se dit :", listOf("[i grec]", "[i]", "[ouaï]"), 0, "Y = i grec."),
        q("La lettre H se dit :", listOf("[ach]", "[hé]", "[ache]"), 0, "H = [ach].")
    )
)

private fun fi2() = Chapter(
    "🔊", "Les sons du français et comment lire", "Faransikan kanw ani kalan cogo",
    "Pour bien lire en français, il faut connaître les sons (les voyelles, les voyelles nasales, les consonnes), les lettres muettes et savoir couper les mots en syllabes. Ce grand chapitre t'apprend à lire n'importe quel mot français et à bien le prononcer.",
    "Ka faransikan kalan ɲuman, i ka kan ka kan, voyelle nasale, consonne ani lettre tɛ fɔw lɔn.",
    listOf(
        t("Voyelles : a [a] ; é [e] fermé (été) ; è / ê / ai / ei [ɛ] ouvert (mère, fête, maison) ; i [i] ; o [o / ɔ] ; u [y] (lèvres en avant : tu, rue) ; ou [u] (vous, nous) ; eu / œu [ø / œ] (peu, peur) ; au / eau [o] (auto, beau) ; oi [wa] (moi, voiture).", "Voyelle : a, é, è, i, o, u, ou, eu, au, oi."),
        t("Voyelles nasales (le souffle passe par le nez) : an / en [ɑ̃] (dans, enfant) ; on [ɔ̃] (bon, mon) ; in / ain / ein [ɛ̃] (vin, pain, plein) ; un [œ̃] (un, lundi) ; oin [wɛ̃] (loin). Quand la voyelle est suivie d'une autre voyelle ou de nn / mm, elle n'est pas nasale : bonne [bɔn], ami.", "Nasale : an, on, in, un, oin."),
        t("Consonnes : c devant a / o / u = [k] (café) et devant e / i / y = [s] (cinéma) ; ç = [s] ; g devant a / o / u = [g] (gare) et devant e / i / y = [ʒ] (genou) ; gn = [ɲ] (montagne) ; ch = [ʃ] (chat) ; qu = [k] (quatre) ; ph = [f] ; s entre deux voyelles = [z] (rose) ; ss = [s] (poisson).", "c, g : dur walima doux."),
        t("Le « e » muet : à la fin d'un mot ou dans une syllabe faible il est souvent muet : petit [pti], samedi [samdi], il parle [il parl]. Les consonnes finales sont souvent muettes : petit, grand, vous, ils, beaucoup, un fils.", "e muet ; consonne laban muet."),
        t("Le H est toujours muet : l'homme, l'hôtel. Il y a deux sortes de H : H muet (liaison possible : les hommes) et H aspiré (pas de liaison : les héros). Le x se dit [ks] (taxi), [gz] (examen) ou [z] (deuxième) ou est muet (deux).", "h muet."),
        t("Syllabes : on coupe après chaque voyelle : ma-man, ba-na-ne, ca-ma-ra-de, é-co-le. En français, on accentue la dernière syllabe du groupe de mots et le rythme est régulier.", "Syllabe : ma-man, é-co-le.")
    ),
    listOf(
        t("Le U français [y] est difficile pour beaucoup de gens : dis « i » avec les lèvres arrondies comme pour « ou » : tu, rue, lune, plus. Ne dis pas « tou » pour « tu ».", "u [y] : i ni ou fara ɲɔgɔn kan."),
        t("Différences à bien entendre : é [e] ≠ è [ɛ] (cassé / cassait) ; ou [u] ≠ u [y] (vous / vu) ; on [ɔ̃] ≠ an [ɑ̃] (bon / banc) ; in [ɛ̃] ≠ un [œ̃].", "é/è, ou/u, on/an."),
        t("« ent » à la fin d'un verbe ne se prononce pas : ils parlent [il parl]. Mais « -ent » dans un mot comme « lentement » [lɑ̃tmɑ̃] se prononce.", "ils parlent : -ent tɛ fɔ.")
    ),
    listOf(
        w("été", "[ete] é fermé : é ≠ è"), w("mère", "[mɛr] è ouvert"), w("tu", "[ty] u : lèvres en avant"), w("vous", "[vu] ou"), w("peu", "[pø] eu"), w("peur", "[pœr] eu"),
        w("beau", "[bo] eau = o"), w("moi", "[mwa] oi = wa"), w("maison", "[mɛzɔ̃] ai = è ; s entre voyelles = z ; on nasal"), w("enfant", "[ɑ̃fɑ̃] an / en nasal"), w("bon", "[bɔ̃] on nasal"),
        w("pain", "[pɛ̃] ain nasal"), w("un", "[œ̃] un nasal"), w("loin", "[lwɛ̃] oin nasal"), w("bonne", "[bɔn] on non nasal : nn"), w("café", "[kafe] c devant a = k"),
        w("cinéma", "[sinema] c devant i = s"), w("français", "[frɑ̃sɛ] ç = s"), w("gare", "[gar] g devant a = g"), w("genou", "[ʒnu] g devant e = j"), w("montagne", "[mɔ̃taɲ] gn = ɲ"),
        w("chat", "[ʃa] ch = ch"), w("quatre", "[katr] qu = k"), w("rose", "[roz] s entre voyelles = z"), w("poisson", "[pwasɔ̃] ss = s"), w("petit", "[pti] t final muet"),
        w("grand", "[grɑ̃] d final muet"), w("beaucoup", "[boku] p final muet"), w("ils parlent", "[il parl] -ent muet"), w("l'homme", "[lɔm] h muet"), w("samedi", "[samdi] e muet"), w("examen", "[ɛgzamɛ̃] x = gz")
    ),
    listOf(
        w("Le chat mange du poisson.", "ch, ss, on nasal"), w("Mon enfant boit du bon lait.", "on, an nasal, oi"), w("Tu as vu la rue ?", "u [y]"),
        w("Vous avez un beau jardin.", "ou, eau, ardin"), w("Ils parlent français à la maison.", "-ent muet ; ç ; ai"), w("L'homme a une grande montagne.", "h muet ; gn"),
        w("Le café est dans la gare.", "c = k ; g = g"), w("Le cinéma est génial.", "c = s ; g = j"), w("Il a quatre petits livres.", "qu = k ; t muet"),
        w("Je mange beaucoup de riz.", "p muet ; e muet"), w("Samedi, nous avons un examen.", "e muet ; x = gz"), w("Moi, je prends du pain.", "oi = wa ; ain nasal")
    ),
    listOf(
        l(0, "Lis ce mot : maison."), l(1, "Maison. [mɛzɔ̃]. Le s se dit z entre deux voyelles."), l(0, "Très bien. Et ce mot : bonne ?"),
        l(1, "Bonne [bɔn]. Pas nasale à cause du double n."), l(0, "Et ce mot : tu ?"), l(1, "Tu [ty]. Les lèvres en avant, comme pour i et ou."),
        l(0, "Lis cette phrase : ils parlent français."), l(1, "Ils parlent [il parl] français. Le -ent ne se prononce pas."), l(0, "Parfait. Et le mot homme ?"),
        l(1, "L'homme [lɔm]. Le h est muet."), l(0, "Tu lis très bien !"), l(1, "Merci, je m'entraîne chaque jour.")
    ),
    listOf(
        q("« été » : le é se dit :", listOf("[e] fermé", "[ɛ] ouvert", "[œ]"), 0, "é = [e]."),
        q("« mère » : le è se dit :", listOf("[ɛ] ouvert", "[e] fermé"), 0, "è = [ɛ]."),
        q("« maison » : le s se dit :", listOf("[z]", "[s]", "[sh]"), 0, "s entre voyelles = [z]."),
        q("« bon » est :", listOf("nasal", "non nasal"), 0, "on = [ɔ̃]."),
        q("« bonne » est :", listOf("non nasal", "nasal"), 0, "nn : pas nasal."),
        q("« ils parlent » : -ent :", listOf("ne se prononce pas", "se prononce"), 0, "-ent muet."),
        q("« cinéma » : c se dit :", listOf("[s]", "[k]", "[ch]"), 0, "c devant i = [s]."),
        q("« l'homme » : le h :", listOf("est muet", "se souffle", "se dit k"), 0, "H muet.")
    )
)

private fun fi3() = Chapter(
    "🔢", "Lire à voix haute : nombres, dates, heures, abréviations et ponctuation", "Kalan jan na : jate, don, lɛrɛ",
    "Savoir lire à voix haute, c'est aussi savoir dire les nombres, les dates, les heures et les abréviations que tu vois partout. Ce grand chapitre t'apprend à lire les nombres de 0 à 1000, à dire une date, une heure, un numéro de téléphone, un prix, les sigles et la ponctuation.",
    "Ka kalan jan na, i ka kan ka jate, don, lɛrɛ, sigle ani ponctuation lɔn.",
    listOf(
        t("0 zéro, 1 un, 2 deux, 3 trois, 4 quatre, 5 cinq, 6 six, 7 sept, 8 huit, 9 neuf, 10 dix, 11 onze, 12 douze, 13 treize, 14 quatorze, 15 quinze, 16 seize, 17 dix-sept, 18 dix-huit, 19 dix-neuf, 20 vingt.", "Jate 0 ka se 20 ma."),
        t("Dizaines : 30 trente, 40 quarante, 50 cinquante, 60 soixante, 70 soixante-dix, 80 quatre-vingts, 90 quatre-vingt-dix, 100 cent, 1000 mille. 21 = vingt et un, 22 = vingt-deux, 71 = soixante et onze, 81 = quatre-vingt-un, 99 = quatre-vingt-dix-neuf.", "70, 80, 90 : soixante-dix, quatre-vingts, quatre-vingt-dix."),
        t("Dates : « le 5 mai 2026 » se lit « le cinq mai deux mille vingt-six ». Le premier jour du mois : « le premier mai ». Les mois : janvier, février, mars, avril, mai, juin, juillet, août, septembre, octobre, novembre, décembre.", "Don : le cinq mai deux mille vingt-six."),
        t("Heures : 8 h 00 = huit heures ; 8 h 15 = huit heures et quart ; 8 h 30 = huit heures et demie ; 8 h 45 = neuf heures moins le quart ; 12 h = midi ; 0 h = minuit. Le matin / l'après-midi / le soir.", "Lɛrɛ : huit heures et demie."),
        t("Numéro de téléphone : on le lit par deux chiffres : 07 52 13 48 = « zéro sept, cinquante-deux, treize, quarante-huit ». Prix : 1 500 F = « mille cinq cents francs ».", "Telefɔni numɛro : jate fila fila."),
        t("Abréviations et sigles : M. = monsieur · Mme = madame · Dr = docteur · etc. = et cætera · SMS [ès-èm-ès] · ONU [o-èn-u] · RAM [ram]. Ponctuation : . point · , virgule · ? point d'interrogation · ! point d'exclamation · : deux-points · ; point-virgule · « » guillemets · … points de suspension.", "Abréviation : M., Mme, Dr. Ponctuation : . , ? !")
    ),
    listOf(
        t("Pièges des nombres : 70 = « soixante-dix » (en Suisse et Belgique « septante »), 80 = « quatre-vingts » (s au pluriel, pas de s devant un autre nombre : quatre-vingt-un). « Cent » prend un s s'il est multiplié et seul : deux cents, mais deux cent un.", "70, 80, 90 : gɛlɛn."),
        t("En lisant à voix haute, fais une petite pause à la virgule, une pause plus longue au point, et monte la voix à la fin d'une question (Tu viens ?).", "Pause virgule la ; kan yɛlɛ ɲininkali la."),
        t("N'oublie pas la liaison : « les enfants » [lez-ɑ̃fɑ̃], « vingt ans » [vɛ̃t-ɑ̃], mais pas de liaison après « et » : un homme et une femme.", "Liaison : les enfants.")
    ),
    listOf(
        w("zéro", "0", "foyi"), w("un", "1", "kelen"), w("deux", "2", "fila"), w("trois", "3", "saba"), w("quatre", "4", "naani"), w("cinq", "5", "duuru"),
        w("six", "6", "wɔɔrɔ"), w("sept", "7", "wolonwula"), w("huit", "8", "segin"), w("neuf", "9", "kɔnɔntɔn"), w("dix", "10", "tan"), w("onze", "11"),
        w("douze", "12"), w("treize", "13"), w("quatorze", "14"), w("quinze", "15"), w("seize", "16"), w("vingt", "20", "mugan"),
        w("trente", "30"), w("quarante", "40"), w("cinquante", "50"), w("soixante", "60"), w("soixante-dix", "70"), w("quatre-vingts", "80"),
        w("quatre-vingt-dix", "90"), w("cent", "100", "kɛmɛ"), w("mille", "1000", "ba"), w("midi", "12 h"), w("minuit", "0 h"), w("demie", "et demie = 30 minutes")
    ),
    listOf(
        w("Le 5 mai 2026.", "le cinq mai deux mille vingt-six"), w("Il est huit heures et demie.", "8 h 30"), w("Le rendez-vous est à midi.", "12 h"),
        w("Mon numéro est le 07 52 13 48.", "zéro sept, cinquante-deux, treize, quarante-huit"), w("Ça coûte mille cinq cents francs.", "1 500 F"), w("J'ai quatre-vingt-un ans.", "81 ans"),
        w("Il y a soixante-dix élèves.", "70 élèves"), w("Monsieur Traoré est docteur.", "M. Traoré, Dr"), w("Elle a envoyé un SMS.", "sigle : ès-èm-ès"),
        w("Tu viens ? Oui, j'arrive !", "ponctuation : ? et !"), w("Il est neuf heures moins le quart.", "8 h 45"), w("Il y a quatre-vingts personnes.", "80 personnes")
    ),
    listOf(
        l(0, "Quelle heure est-il ?"), l(1, "Il est huit heures et demie."), l(0, "Quelle est la date aujourd'hui ?"), l(1, "C'est le cinq mai deux mille vingt-six."),
        l(0, "Quel est ton numéro de téléphone ?"), l(1, "C'est le zéro sept, cinquante-deux, treize, quarante-huit."), l(0, "Combien coûte ce livre ?"),
        l(1, "Mille cinq cents francs."), l(0, "Et ce cahier ?"), l(1, "Soixante-dix francs seulement."), l(0, "Quel âge as-tu ?"), l(1, "J'ai vingt-cinq ans.")
    ),
    listOf(
        q("« 70 » se lit :", listOf("soixante-dix", "septante-zéro", "sept-dix"), 0, "70 = soixante-dix."),
        q("« 80 » se lit :", listOf("quatre-vingts", "huitante-zéro", "huit-dix"), 0, "80 = quatre-vingts."),
        q("« 8 h 30 » se lit :", listOf("huit heures et demie", "huit heures et quart", "neuf heures moins le quart"), 0, "30 min = et demie."),
        q("« 8 h 45 » se lit :", listOf("neuf heures moins le quart", "huit heures et demie", "huit heures quatre"), 0, "Moins le quart."),
        q("« 12 h » :", listOf("midi", "minuit", "midi trente"), 0, "12 h = midi."),
        q("« M. » veut dire :", listOf("monsieur", "madame", "mademoiselle"), 0, "M. = monsieur."),
        q("« 1 500 F » se lit :", listOf("mille cinq cents francs", "quinze cents francs", "cent cinquante francs"), 0, "Mille cinq cents."),
        q("À la virgule, on fait :", listOf("une petite pause", "une longue pause", "aucune pause"), 0, "Petite pause.")
    )
)

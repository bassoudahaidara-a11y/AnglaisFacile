# Langues Facile (68 chapitres) : anglais + français (gratuit, sans clé d'API)

Deux cours dans une seule app :
- 🇬🇧 Anglais (41 chapitres : alphabet, prononciation, lecture + cours) : explications en français ou en bambara
- 🇫🇷 Français (27 chapitres : alphabet, sons, lecture + cours) : accents, accords, temps, fautes courantes, politesse, parler en public

Modes : chapitres, vocal (jeu de rôle), questions (écoute), écrit (traduction / dictée / correction libre),
animations (scènes de la vie de tous les jours), conjugaison (anglais + français).

Nouveau : 🎮 jeux de mots, 🏁 examen final, 🎥 vidéos (téléchargées dans l'app, visibles sans internet), 🃏 cartes de mots, ✅ progrès sauvegardés.

## Vidéos
- Lien **direct .mp4** : bouton « Télécharger » → la vidéo reste dans l'app.
- Liens YouTube : s'ouvrent sur YouTube (non téléchargeables).
- Ajouter ses liens : dans l'app (« Ajouter un lien ») ou dans `Store.kt` (VIDEO_CATALOG).

## Nouveautés v2.0
- 📦 **Packs** : ajoute des chapitres SANS réinstaller (fichier .json, texte collé, ou mises à jour automatiques). Guide : `packs/LISEZMOI.md`.
- ⚙️ Réglages (langue, taille du texte, vitesse de la voix, 🌙 mode sombre, ⏰ rappel d'étude quotidien), 🔍 recherche, 📊 progrès, 🔥 série d'étude, ▶ « Continuer », 💡 mot du jour.
- 📖 **Lectures** : textes courts à lire et écouter phrase par phrase (anglais et français).
- 4 packs de vocabulaire prêts dans `packs/` (nourriture, animaux, pays, émotions, cuisine, routine, famille, argent, technologie, école, météo).

## Nouveautés v3.0
- 📚 **Livres** : bibliothèque de livres (lecture phrase par phrase, lente, mot par mot). On peut ajouter des livres (texte collé ou fichier pack).
- Mots jamais coupés, fiche d'explication de chaque mot (écouter, lent, épeler, mot par mot, exemples).
- Voix plus lente par défaut + réglage 0.5× à 1.25× ; l'application attend la fin de chaque phrase (animation, jeu de rôle, lecture).
- Clé de signature fixe : les mises à jour s'installent par-dessus l'ancienne version.

## Nouveautés v4.0
- 🎧 **Voix** : choix de l'accent anglais (US / UK / AU / IN), liste des voix installées avec leur qualité (★★★), choix automatique de la meilleure voix, bouton pour installer de meilleures voix.
- Surlignage du mot lu en direct (karaoké) dans les phrases, les livres et l'animation.
- 🎬 **Animation** refaite : décor animé, personnages Awa et Moussa qui s'animent quand ils parlent, pause / reprise, mode « Répète après moi », voix lente.
- ⭐ **Mon carnet** : touche ☆ à côté d'un mot pour le garder, puis révise-le avec les cartes de mots.
- 🎨 Nouveau design : en-têtes dégradés, bandeau d'accueil animé, tuiles, trophée animé, transitions entre les écrans.

## Nouveautés v5.0
- 🧠 **Révision du jour** : répétition espacée (1, 2, 4, 8, 16 jours) pour retenir les mots longtemps.
- 🗣️ **Prononciation** : dis une phrase, les mots bien dits deviennent verts et les autres rouges.
- 💾 **Sauvegarde / restauration** de tes progrès, mots ⭐, réglages et packs (avant de désinstaller ou de changer de téléphone).
- 📅 Calendrier d'activité des 14 derniers jours dans « Mes progrès ».
- Pack 3 : expressions courantes, entretien d'embauche, voyage (anglais et français).

## Nouveautés v6.0 : un apprentissage « comme un jeu »
- 🛤️ **Parcours** : un chemin de niveaux (un par chapitre) avec étoiles ⭐⭐⭐, XP, niveaux et **objectif du jour** (10 / 20 / 50 / 100 XP).
- 🎯 **Exercices courts** générés pour chaque chapitre : choisir le sens, écouter et choisir, traduire en tuiles, écouter et reconstituer, écouter et écrire, associer des paires, quiz.
- ❤️ 5 cœurs par leçon, barre de progression, bonne / mauvaise réponse avec explication, sons et vibrations (réglables).
- 🏆 Écran de fin de leçon avec étoiles et XP ; les niveaux se débloquent un par un (ou débloque-les quand tu veux).

## Nouveautés v7.0
- 📅 **Défis du jour** (gagne 30 XP, termine 2 leçons, révise 10 mots) avec un 🎁 coffre bonus (+20 XP).
- 🎓 **Test de niveau** : questions du plus facile au plus difficile ; débloque directement les niveaux que tu connais déjà.
- 🩹 **Mes erreurs** : les mots ratés dans les exercices sont gardés ; une leçon spéciale les fait retravailler.
- 🎤 **Exercice oral** dans les leçons (dis la phrase ; mots bien dits en vert / ratés en rouge ; tu peux passer).
- ⚡ Graphique des XP des 7 derniers jours dans « Mes progrès ».

## Nouveautés v8.0
- 🔐 **Espace développeur** (Réglages) protégé par mot de passe : éditeur de fichiers, ouverture dans Termux / autres applications (dossier partagé), export des chapitres intégrés en packs modifiables, **mise à niveau de l'application en un clic** depuis GitHub (voir `GUIDE-TERMUX.md`).
- 🎧 **Voix** : moteur Google choisi automatiquement s'il est installé, lecture continue sans coupure entre les phrases, texte nettoyé avant lecture (symboles, abréviations), voix femme / homme pour les personnages, diagnostic de la voix.

## Compiler sur GitHub
1. Crée un dépôt GitHub et envoie tout ce dossier dedans.
2. Onglet **Actions** : « Build APK » se lance tout seul (ou « Run workflow »).
3. Quand c'est vert, ouvre l'exécution et télécharge **AnglaisFacile-apk** (app-debug.apk).
4. Installe l'APK sur le téléphone (autorise les sources inconnues).

## Sur le téléphone
- Voix : Paramètres > Synthèse vocale > installer les voix **English** et **Français**.
- Micro (mode vocal) : utilise la reconnaissance vocale Google (l'app Google doit être installée).
- Bambara : les textes en bambara sont à faire relire par un locuteur ; ils sont dans Data.kt et DataFr.kt.

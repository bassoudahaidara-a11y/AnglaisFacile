# Ajouter des chapitres SANS réinstaller l'application

Un **pack** est un fichier `.json` qui contient un ou plusieurs chapitres. L'application sait :
1. importer un fichier pack (menu **Packs → Choisir un fichier .json**) ;
2. installer un pack dont tu colles le texte ;
3. télécharger automatiquement les nouveaux packs (mises à jour) à partir d'un lien `index.json`.

Les nouveaux chapitres apparaissent à la fin de la liste du cours (anglais ou français) avec les leçons, quiz, cartes de mots, jeux, animations, mode vocal et recherche.

## Format d'un pack
```json
{
  "id": "mon-pack-1",          // lettres, chiffres, - et _ (unique)
  "version": 1,                // augmente ce nombre pour provoquer une mise à jour
  "course": "en",              // "en" = cours d'anglais, "fr" = cours de français
  "title": "Nom du pack",
  "chapters": [
    {
      "emoji": "🍎", "title": "Titre du chapitre", "titleBm": "Titre en bambara",
      "explFr": "Explication en français", "explBm": "Explication en bambara",
      "rules": [ { "fr": "règle", "bm": "règle en bambara" } ],
      "diff":  [ { "fr": "différence / erreur fréquente", "bm": "…" } ],
      "words":   [ { "en": "apple", "fr": "pomme", "bm": "…" } ],
      "phrases": [ { "en": "I like apples.", "fr": "J'aime les pommes." } ],
      "dialogue": [ { "who": 0, "en": "Hello!", "fr": "Bonjour !" }, { "who": 1, "en": "Hi!", "fr": "Salut !" } ],
      "quiz": [ { "q": "Question", "opts": ["a", "b", "c"], "ans": 0, "why": "Explication" } ]
    }
  ]
}
```
- `en` contient le texte à APPRENDRE (anglais dans un cours d'anglais, français dans un cours de français) ; `fr` est l'explication ou la traduction ; `bm` le bambara (optionnel).
- `ans` est la position de la bonne réponse dans `opts` (0 = la première).
- Les champs `bm`, `rules`, `diff`, `quiz`, `dialogue` sont facultatifs. Un chapitre a besoin d'un `title` et d'au moins un mot, une phrase ou une réplique.
- Les fichiers `vocab-fruits-en.json` et `vocab-marche-fr.json` de ce dossier sont des exemples complets.

## Ajouter des LIVRES
Un pack peut aussi contenir des **livres** (clé `books`) : un livre a un titre et des chapitres, chaque chapitre est une liste de phrases à lire / écouter (phrase par phrase, lentement ou mot par mot).
```json
{
  "id": "mon-livre-1", "version": 1, "course": "en", "title": "Mon livre",
  "books": [
    { "title": "Titre du livre", "emoji": "📕", "author": "Nom", "level": "A2",
      "chapters": [
        { "title": "1. Début", "emoji": "📄", "level": "A2",
          "sentences": [ { "en": "Once upon a time…", "fr": "Il était une fois…" } ] }
      ] }
  ]
}
```
Un même pack peut avoir `chapters` ET `books`. Voir `livre-contes-en.json` et `livre-contes-fr.json`.

**Sans fichier :** dans l'application, menu **Livres → Ajouter un livre**, colle simplement un texte (anglais ou français) : il est découpé en phrases automatiquement. Une ligne qui commence par `# ` crée un nouveau chapitre.

## Mises à jour automatiques avec GitHub (gratuit)
1. Mets le dossier `packs/` dans ton dépôt GitHub **public**.
2. Le lien de ton catalogue est : `https://raw.githubusercontent.com/TON-NOM/TON-DEPOT/main/packs/index.json`
3. Dans l'application : **Packs → Mises à jour automatiques**, colle ce lien, appuie sur **Vérifier maintenant**.
4. Pour publier un nouveau pack : ajoute le fichier dans `packs/`, ajoute une ligne dans `index.json` (ou augmente la `version` d'un pack existant), puis envoie sur GitHub. Au prochain démarrage, l'application le télécharge toute seule (si « Vérifier au démarrage » est activé).

Dans `index.json`, `url` peut être un lien complet ou le nom d'un fichier du même dossier.

## Faire créer des packs par Claude
Demande par exemple : « Fais-moi un pack JSON pour le cours d'anglais avec 3 grands chapitres sur la nourriture, au format du guide LISEZMOI.md ». Enregistre le résultat dans un fichier `.json` et importe-le.

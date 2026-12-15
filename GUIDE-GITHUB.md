# Guide pas à pas : compiler l'application avec GitHub (gratuit)

## 1. Envoyer le projet sur GitHub
1. Crée un compte sur github.com (gratuit), puis clique sur **New repository** (nouveau dépôt). Nom : `langues-facile`. Choisis **Public**. Clique sur **Create repository**.
2. Décompresse le fichier `AnglaisFacile.zip` sur ton téléphone ou ton ordinateur.
3. Dans ton dépôt, clique sur **Add file → Upload files** et glisse TOUT le contenu du dossier `AnglaisFacile` (les dossiers `app`, `packs`, `.github`, et les fichiers `build.gradle.kts`, `settings.gradle.kts`, `gradle.properties`, etc.). Attention : le dossier caché `.github` doit être envoyé aussi (c'est lui qui lance la compilation).
4. Clique sur **Commit changes**.

## 2. Compiler
1. Ouvre l'onglet **Actions** de ton dépôt. Le travail **Build APK** se lance tout seul (environ 5 à 10 minutes). Sinon : Build APK → **Run workflow**.
2. Pastille verte ✅ = réussi. Pastille rouge ❌ = erreur (voir plus bas).
3. Clique sur l'exécution terminée, descends jusqu'à **Artifacts** et télécharge **AnglaisFacile-apk**. Décompresse : tu obtiens `app-debug.apk`.

## 3. Installer sur le téléphone
1. Ouvre `app-debug.apk` sur ton téléphone. Autorise « l'installation depuis cette source » si Android le demande.
2. Installe. L'icône verte avec deux bulles (A et F) apparaît.
3. Installe aussi les voix : Paramètres → Gestion globale → Synthèse vocale → voix **English** et **Français**. Pour le micro (mode vocal), l'application **Google** doit être installée.

## Important : mettre à jour une application déjà installée
- Ce projet contient maintenant une **clé de signature fixe** (`app/debug.keystore`). Les prochaines versions s'installeront **par-dessus** l'ancienne, sans rien perdre (progrès et packs gardés).
- **Une seule fois** : si ton application actuelle a été compilée avant cette clé, Android refusera l'installation par-dessus (« application non installée »). Dans ce cas, désinstalle l'ancienne application, puis installe la nouvelle. Tu perds alors tes progrès : tu pourras réimporter tes packs (fichiers .json).
- Garde bien le fichier `app/debug.keystore` dans ton dépôt GitHub.

## 4. Si la compilation échoue (❌)
1. Clique sur l'exécution rouge → sur **build** → sur l'étape rouge (souvent « Run gradle assembleDebug »).
2. Copie les dernières lignes du message, surtout celles qui commencent par `e:` (erreur Kotlin) avec le nom du fichier et le numéro de ligne.
3. Envoie-les à Claude : il corrige le fichier et te renvoie le projet.

## 5. Ajouter des chapitres sans réinstaller
Voir `packs/LISEZMOI.md`. Pour les mises à jour automatiques, le lien du catalogue est :
`https://raw.githubusercontent.com/TON-NOM/langues-facile/main/packs/index.json`
(remplace TON-NOM par ton nom d'utilisateur GitHub).

## 6. Avoir une bonne voix anglaise
La qualité de la voix dépend du téléphone. Pour la meilleure voix :
1. Ouvre l'application → ⚙️ **Réglages** → **Voix et accent** → **Installer / améliorer les voix**.
2. Dans « Synthèse vocale », choisis le moteur **Google** (installe « Services vocaux Google » si besoin), puis **Installer les données vocales** → English (United States) ou (United Kingdom), et télécharge une voix de haute qualité.
3. Reviens dans l'application → **Actualiser la liste des voix** → choisis une voix avec ★★★ (ou laisse « Automatique »).
4. Règle la vitesse : 0.75× (lente) est conseillé pour s'entraîner.

# Modifier l'application avec Termux (et la mettre à niveau sans réinstaller)

## A. Modifier le CONTENU (chapitres, packs, livres) : aucun rebuild
1. Dans l'application : **Réglages → 🛠 Espace développeur** (mot de passe, créé la première fois).
2. **Dossier partagé → Choisir** : crée/choisis un dossier, par ex. `Documents/LanguesFacile`.
3. **Exporter** : tous les packs (`*.json`) et `sauvegarde.json` sont copiés dans ce dossier.
   - Pour modifier aussi les chapitres fournis avec l'app : **Exporter les chapitres intégrés** (un fichier par chapitre : `contenu-en-01.json`…), puis active **Utiliser mes copies**.
4. **Ouvrir Termux** (la commande `termux-setup-storage; cd ~/storage/shared && ls` est copiée : colle-la). Puis :
   ```
   cd ~/storage/shared/Documents/LanguesFacile
   nano contenu-en-01.json        # ou vim, sed, python…
   ```
5. Retour dans l'application : **Importer** → les changements sont chargés tout de suite.
   (Tu peux aussi modifier directement dans l'application : **✏️ Modifier**, ou **📤 Ouvrir avec…** un éditeur de texte.)

## B. Modifier le CODE (écrans, fonctions) : reconstruire puis mettre à niveau en un clic
Le code compilé ne peut pas être modifié dans l'application elle-même (Android l'interdit). Voici le chemin le plus court :
1. Dans Termux, une seule fois :
   ```
   pkg update && pkg install git nano
   git config --global user.name "TonNom"
   git config --global user.email "ton@email"
   git clone https://github.com/TON-NOM/langues-facile
   cd langues-facile
   ```
2. Modifie un fichier, par ex. `nano app/src/main/java/com/bassouda/anglais/Ui.kt`.
3. Envoie sur GitHub (GitHub te demande un « token » comme mot de passe) :
   ```
   git add -A && git commit -m "ma modification" && git push
   ```
4. GitHub reconstruit l'application (onglet **Actions**, 5 à 10 min) et publie l'APK dans **Releases → Dernière version**.
5. Dans l'application : **Espace développeur → Mise à niveau** → écris `TON-NOM/langues-facile` → **Vérifier** → **Installer**. Android demande une confirmation ; tes données sont conservées (même clé de signature `app/debug.keystore`).

Notes : le dépôt doit être **public** ; garde `app/debug.keystore` dans le dépôt ; la première fois, Android demande d'autoriser « Installer des applications inconnues » pour Langues Facile.

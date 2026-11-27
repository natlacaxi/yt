# TalcoWatcher – appli Android

Vraie appli Android (Kotlin) : icône violet/rose, plein écran, vidéos en plein écran, bouton retour.

## Obtenir l'APK (sans Android Studio)
1. Crée un dépôt GitHub et envoie **tout** le contenu de ce dossier (y compris `.github`).
2. Onglet **Actions** → « Build APK » → attends la coche verte (3 à 5 min).
3. Ouvre l'exécution → **Artifacts** → télécharge `TalcoWatcher-apk` (un zip contenant `app-debug.apk`).
4. Sur le téléphone : ouvre l'APK et autorise « Installer des applications inconnues ».

## Ajouter une vidéo
Modifie la liste `VIDEOS` dans `app/src/main/assets/index.html`, puis renvoie sur GitHub : l'APK se reconstruit tout seul.

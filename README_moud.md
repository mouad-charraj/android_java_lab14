# Lab 14 : Stockage Sécurisé - Mouad

## Description
Ce projet implémente différentes méthodes de stockage de données sur Android avec un focus sur la sécurité.
Réalisé par **CHARRAJ Mouad aka ZERO-XR7**.

## Fonctionnalités
- **SharedPreferences** : Stockage de préférences simples (Nom, Langue, Thème).
- **EncryptedSharedPreferences** : Stockage sécurisé d'un jeton API (Token) via `MasterKey` et Keystore.
- **Stockage Interne** : Fichiers texte (UTF-8) et JSON (liste d'étudiants).
- **Cache** : Gestion de fichiers temporaires et purge.
- **Stockage Externe** : Export vers le répertoire spécifique à l'application.

## Sécurité
- Les secrets ne sont jamais affichés en clair (uniquement la longueur).
- Aucune fuite de données sensibles dans Logcat.
- Utilisation de `MODE_PRIVATE`.

## Structure
- `model/` : Modèle de données `Student_moud`.
- `prefs/` : Gestionnaires de préférences (Clair et Chiffré).
- `files/` : Gestionnaires de fichiers internes.
- `cache/` : Gestion du cache.
- `external/` : Gestion du stockage externe.
- `ui/` : Activité principale.

---
*Réalisé par CHARRAJ Mouad aka ZERO-XR7*

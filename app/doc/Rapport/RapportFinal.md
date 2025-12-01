# Rapport Final -- Livrable 4

## 1. Retour d'expérience

### 1.1 Organisation de l'équipe

L'équipe s'est organisée autour d'un fonctionnement collaboratif, avec
répartition claire des responsabilités :

-   **Jaïme D. Tapa** : gestion Git, intégration du rôle Vendeur,
    validation des entrées, amélioration UX.
-   **Luca Ferriss** : interface utilisateur, écrans d'authentification,
    support UI/UX.
-   **Tristan Lauter** : gestion de la base SQLite, structure du modèle
    utilisateur, stabilité de la BD.
-   **Jaffer Nasrallah** : tests, débogage, vérification de la cohérence
    globale du projet.

Le groupe fonctionnait sur GitHub avec des push fréquents, des tests
réguliers et des vérifications en équipe avant l'intégration.

### 1.2 Difficultés rencontrées et solutions

1.  **Conflits Git et corruption Gradle**\
    Solution : restauration d'une version stable, suppression des
    dossiers `.gradle/` et `build/`, puis Sync Project With Gradle
    Files.

2.  **Affichage incorrect des images de recettes**\
    Solution : ajout de `imagePath` dans `RecipeSales`, adaptation du
    JOIN SQL, mise à jour du `SalesSummaryAdapter`.

3.  **Validations manquantes pour email et mot de passe**\
    Solution : ajout de `UserManager.isValidEmail()` et
    `UserManager.isValidPassword()` puis intégration dans toutes les
    activités concernées.

4.  **Mise en page XML déséquilibrée**\
    Solution : ajustement des paddings, gravity, et structure
    ScrollView/LinearLayout.

5.  **Accès au JSON d'OpenFoodFacts**\
    Solution : usage systématique du format :\
    `https://world.openfoodfacts.org/api/v0/product/{barcode}.json`

### 1.3 Leçons tirées pour le futur

**Points positifs :**
- Bonne communication interne
- Répartition claire des modules
- Bonne compréhension SQLite + adaptateurs
- Intégration finale stable

**À améliorer :**
- Gestion des branches Git
- Tests plus fréquents
- Documentation continue

**Recommandations :**
- Branches par fonctionnalité
- Tests après chaque pull
- Séparation claire frontend / backend / BD
- Réunions régulières

------------------------------------------------------------------------

## Synthèse des contributions

| Nom       | Prénom     | Matricule | Contributions |
|-----------|------------|-----------|---------------|
| Tapa      |  Jaïme D.    | 300398470 | - Gestion Git<br>- Architecture du projet (L1 → L4)<br>- Authentification et validation<br>- Gestion des utilisateurs (Admin)<br>- Recettes : création, modification, suppression<br>- OpenFoodFacts + parsing JSON<br>- Calculs nutritionnels<br>- Intégration complète du rôle Vendeur<br>- Add Sale / Sales Summary / UI<br>- Gestion des images et adaptateurs<br>- Base de données SQLite (intégration finale)<br>- Tables et migrations<br>- Requêtes SQL (optimisation et intégration)<br>- Classe Sale (intégration UI et BD)<br>- Modèle utilisateur (améliorations et validations)<br>- Diagrammes UML Livrables 3 et 4<br>- Tests finaux et corrections |
| Ferriss   | Luca       | 300432658 | - Développement UI<br>- Authentication (structure)<br>- Écrans frontend Livrables 1–2<br>- Améliorations XML<br>- Ajustements graphiques<br>- Mise à jour README et organisation du dépôt |
| Lauter    | Tristan    | 300428312 | - Tests Livrable 3<br>- Diagrammes UML Livrables 1 et 2<br>- Aide à la conception du modèle utilisateur en L1<br>- Participation à la mise en place de la BD SQLite en L2<br>- Vérifications des requêtes SQL et cohérence des tables |
| Nasrallah | Jaffer     | 300426959 | - Tests unitaires<br>- Intégrations<br>- Débogages<br>- Ajustements finaux |


## Estimation du temps global par livrable

| Livrable | Temps total estimé |
|----------|--------------------|
| Livrable 1 – Structure initiale | environ 12 heures |
| Livrable 2 – Rôles Admin/Chef et premières fonctionnalités | environ 16 heures |
| Livrable 3 – Recettes, ingrédients, scanning, intégrations BD et tests unitaires | environ 20 heures |
| Livrable 4 – Rôle Vendeur, ventes, résumé, validations | environ 15 heures |
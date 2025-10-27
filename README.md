# Groupe-31-repo

# Projet : uTaste - Livrable 2
Application Android développée dans le cadre du projet de **SEG2505 – Conception et implémentation de “uTaste”** (Automne 2025-2026).  
Ce livrable correspond à la deuxième version fonctionnelle (Livrable 2) du projet.

# Équipe

| Jaïme D. Tapa | Scrum Master / Responsable GitHub | 300398470 |
| Luca Ferriss | Développeur principal (UI / authentification) | 300432658 |
| Tristan Lauter | Développeur (Base de données / modèle utilisateur) | 300428312 |
| Jaffer Nasrallah | Développeur (Tests / intégration) |

# Objectif du livrable 2:

Ce livrable vise à:
-  Ajouter les fonctionnalités du rôle Chef:
- Création, modification et suppression de recettes (nom unique, image locale, description).
- Ajout, modification et suppression d’ingrédients via QR code et saisie de la quantité (%).
- Ajouter les fonctionnalités du rôle Administrateur:
    - Réinitialisation de la base de données (suppression des serveurs, recettes et ventes).
    - Réinitialisation du mot de passe d’un utilisateur à sa valeur par défaut.
    - Modification du profil d’un utilisateur.
- Intégrer SQLite pour le stockage persistant des données (obligatoire).
- Mettre à jour le modèle UML (diagrammes de classes + séquences).



# Structure du dépôt:
app/ → Code source principal (intègre désormais SQLite)
doc/ → Documentation et modèles UML mis à jour (classes + séquences)
uml/ → Diagrammes d’activité et de séquence pour les fonctions Chef/Admin
tests/ → Scripts et jeux de données de validation
demonstrations/ → Vidéo de démonstration du livrable 2
.gitignore → Exclusion des fichiers Android
README.md → Documentation principale (ce fichier)

# Installation et exécution

1. Cloner le dépôt
   ```bash
   git clone https://github.com/uOttawa-2025-2026-seg2505-projet/Groupe-31-repo.git
   
2. Ouvrir le projet dans Android Studio
Fichier → Open → sélectionner le dossier du projet.

3. Exécuter l’application
Lancer un émulateur ou connecter un appareil physique.
Cliquer sur Run app.

# Scénario de validation

1. Connexion Administrateur : `admin / admin-pwd`
- Réinitialiser la base de données.
- Réinitialiser le mot de passe d’un utilisateur existant.
- Modifier le profil d’un utilisateur.

2. Connexion Chef: `chef / chef-pwd`
    - Créer une recette (nom unique, image locale, description).
    - Ajouter un ingrédient à la recette (QR code simulé, quantité en %).
    - Modifier la quantité d’un ingrédient.
    - Supprimer un ingrédient.
    - Supprimer une recette.
    - Vérifier que les données sont enregistrées dans la base SQLite.

3. Validation
    - Champs obligatoires vérifiés.
    - Messages d’erreur affichés en cas de saisie invalide.
    - L’application reste fonctionnelle après redémarrage (persistence SQLite).

# Modèle conceptuel

Les diagrammes UML mis à jour se trouvent dans `doc/uml/`.  
Ils incluent :
- Le diagramme de classes intégrant les entités `Recipe`, `Ingredient`, et `DatabaseHelper`.
- Les diagrammes de séquence pour :
    - la création, modification et suppression d’une recette ;
    - l’ajout, la modification et la suppression d’un ingrédient.
- Les classes `Administrator`,`Chef`, et `Waiter` héritant de `User`.

# Limites actuelles

- Le scan QR code est simulé (non relié à OpenFoodFacts).
- La recherche d’image se fait uniquement dans la base locale (pas Internet).
- Le calcul nutritionnel et les bilans ne sont pas encore intégrés (prévu pour livrable 3).

# Tag du livrable
`deliverable-2`

  
<<<<<<< HEAD
@startuml
title Modèle conceptuel — uTaste — Livrable 4 (Vendeur)

hide circle
skinparam classAttributeIconSize 0
skinparam classMethodFontSize 11
skinparam classAttributeFontSize 11

' ------------ USERS -------------
class User {
- id : int
- firstName : String
- lastName : String
- email : String
- password : String
- role : Role

+ getId() : int
+ getEmail() : String
+ getRole() : Role
  }

enum Role {
ADMINISTRATOR
CHEF
WAITER   ' utilisé comme Vendeur
}

' ------------ RECIPES -------------
class Recipe {
- id : int
- name : String
- description : String
- imagePath : String

+ getId() : int
+ getName() : String
+ getDescription() : String
+ getImagePath() : String

+ setId(int)
+ setName(String)
+ setDescription(String)
+ setImagePath(String)

+ getIngredients() : List<Ingredient>   ' méthode logique pour UML
+ getSales() : List<Sale>               ' méthode logique pour UML
  }

' ------------ INGREDIENTS -------------
class Ingredient {
- id : int
- title : String
- description : String
- qrCode : String
- barcode : String
- quantity : String
- nutritionInfo : String

+ getId() : int
+ getTitle() : String
+ getQuantity() : String
  }

' ------------ SALES (NOUVEAU) -------------
class Sale {
- id : int
- date : String
- rating : int
- comment : String
- quantity : int

+ getId() : int
+ getRating() : int
+ getComment() : String
+ getQuantity() : int
  }

' ------------ RELATIONS -------------
Recipe "1" --> "*" Ingredient : getIngredients()
Recipe "1" --> "*" Sale : getSales()

@enduml
=======
# Groupe-31-repo

# Projet : uTaste - Livrable 3
Application Android développée dans le cadre du projet de **SEG2505 – Conception et implémentation de “uTaste”** (Automne 2025-2026).  
Ce livrable correspond à la troisième version fonctionnelle (Livrable 3) du projet, incluant toutes les fonctionnalités avancées du rôle Chef ainsi que les tests unitaires API.

# Équipe

| Jaïme D. Tapa | Scrum Master / Responsable GitHub | 300398470 |
| Luca Ferriss | Développeur principal (UI / authentification) | 300432658 |
| Tristan Lauter | Développeur (Base de données / modèle utilisateur) | 300428312 |
| Jaffer Nasrallah | Développeur (Tests / intégration) | 300426959 |

# Objectif du livrable 3:

Le livrable 3 ajoute toutes les fonctionnalités avancées du rôle **Chef** ainsi que des tests unitaires complets.

Fonctionnalités ajoutées
------------------------

### Nutrition --- OpenFoodFacts

Le Chef peut maintenant :

-   récupérer automatiquement les **informations nutritionnelles** d'un ingrédient en scannant un **QR code** ou un **code-barres** ;

-   lire au moins **5 nutriments pertinents** (100g ou 100mL selon l'aliment) :

    -   carbohydrates

    -   fat

    -   fibers

    -   proteins

    -   salt

    -   energy-kcal (bonus)

-   afficher les valeurs dans un **dialogue dédié**, propre à chaque ingrédient.

### Bilan nutritionnel total de la recette

Le Chef peut calculer automatiquement le bilan total de :

-   l'énergie (kcal),

-   les glucides (carbs),

-   les protides (proteins),

-   les lipides (fat),

En fonction :

1.  des valeurs nutritionnelles récupérées via OpenFoodFacts,

2.  des quantités déclarées dans chaque ingrédient (% ou g).

Un bouton « **View nutrition info** » apparaît dans les options de chaque recette.

### Tests unitaires (Automatisés / API-Level)

Des tests JUnit ont été ajoutés pour :

-   **Gestion des utilisateurs** (≥10 tests)

-   **Gestion des ingrédients et bilan nutritionnel** (≥10 tests)

Exemples :

-   ajout / suppression d'ingrédients,

-   calcul des nutriments pondérés,

-   validation des champs,

-   format de données.

### Modèle UML mis à jour

Le livrable inclut :

-   diagramme de classes révisé,

-   diagrammes de séquence complétés :

    -   création / modification / suppression d'une recette,

    -   ajout / modification / suppression d'un ingrédient,

    -   scan d'un ingrédient via OpenFoodFacts,

    -   calcul du bilan nutritionnel total.

# Structure du dépôt
app/ → Code Android Studio (Java + XML)\
app/src/test/ → Tests unitaires JUnit (API-level)\
doc/uml/ → Diagrammes UML mis à jour (classes + séquences)\
demonstrations/ → Vidéo de démonstration (<10 minutes)\
README.md → Documentation principale du projet\
.gitignore → Exclusions Android/Gradle

# Installation et exécution

1. Cloner le dépôt
   ```bash
   git clone https://github.com/uOttawa-2025-2026-seg2505-projet/Groupe-31-repo.git
   
2. Ouvrir le projet dans Android Studio
Fichier → Open → sélectionner le dossier du projet.

3. Exécuter l’application
Lancer un émulateur ou connecter un appareil physique.
Cliquer sur Run app.

# Scénario de validation du Livrable 3

-----------------------------------------------
1. Connexion Administrateur (admin / admin-pwd)

-   réinitialiser la base ;
-   réinitialiser un mot de passe ;
-   modifier un utilisateur.

-----------------------------------------------
2. Connexion Chef (chef / chef-pwd)

### Gestion des recettes

-   créer une recette (nom unique)
-   modifier une recette
-   supprimer une recette

### Gestion des ingrédients

-   ajouter un ingrédient via **QR code ou code-barres**
-   récupération automatique OpenFoodFacts
-   affichage des nutriments dans un **dialogue**
-   modification d'un ingrédient
-   suppression d'un ingrédient

### Nutrition

-   voir les nutriments individuels d'un ingrédient
-   afficher le **bilan nutritionnel total de la recette**

------------------
3. Tests unitaires

-   exécuter avec :\
    Run → Run Tests\

Modèle conceptuel (UML)
=======================

Disponible dans `doc/uml/` :

### Diagrammes inclus :

-   Diagramme de classes complet (User, Ingredient, Recipe, Nutrition, DatabaseHelper...)

-   Diagrammes de séquence :

    -   création / modification / suppression de recette
    -   ajout / modification / suppression d'ingrédient
    -   scan code-barres → récupération OpenFoodFacts
    -   affichage des nutriments
    -   calcul du bilan nutritionnel

### Nouveaux éléments (Livrable 3)

-   attribut `nutritionInfo` dans Ingredient
-   méthode `parseNutritionInfo()`
-   méthode de calcul du bilan dans RecipeActivity
-   interactions Chef ↔ Ingredient ↔ OpenFoodFacts

* * * * *

Limitations actuelles
=====================

-   Le bilan nutritionnel assume g ≈ mL pour les liquides (simplification acceptable).
-   Aucune gestion de réseau avancée (offline mode non supporté).

# Tag du livrable
`deliverable-3`

  
>>>>>>> 1d778c15eea8c93ecfee6e5d8b9246c511533ee0

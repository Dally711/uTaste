# Groupe-31-repo
# Projet : uTaste – Livrable 4 (Vendeur / Waiter)

Application Android réalisée dans le cadre du projet SEG2505 – uTaste (Automne 2025-2026).  
Ce livrable correspond à la quatrième version fonctionnelle, complétant toutes les fonctionnalités du rôle Vendeur (Waiter), en plus du travail réalisé pour les rôles Administrateur et Chef.

---

# Équipe

| Nom | Rôle | Matricule |
|----------------------|--------------------------------------------|-------------|
| Jaïme D. Tapa        | Scrum Master / Responsable Git              | 300398470   |
| Luca Ferriss         | Développeur principal (UI / Authentification) | 300432658 |
| Tristan Lauter       | Développeur (Base de données / Modèle utilisateur) | 300428312 |
| Jaffer Nasrallah     | Développeur (Tests / Intégration)          | 300426959   |

---

# Objectif du livrable 4

Le livrable 4 ajoute l’intégralité du rôle Vendeur, incluant :

- Consultation des recettes avec leur bilan nutritionnel complet
- Enregistrement de ventes :
  - sélection d’une recette
  - ajout d’un rating (1–5)
  - ajout d’un commentaire
  - ajout d’une quantité
- Consultation d’un rapport des ventes :
  - nombre total de ventes par recette
  - moyenne des évaluations
  - affichage des commentaires

Ce livrable inclut également :

- Mise à jour des diagrammes UML (classes et séquences)
- Mise à jour de la documentation
- Vidéo de démonstration (<10 minutes)
- Tag GitHub `deliverable-4`

---

# Fonctionnalités du Livrable 4

## 1. Consultation des recettes (Vendeur)

Le Vendeur peut :

- afficher la liste des recettes
- visualiser pour chaque recette :
  - nom
  - description
  - image
  - bilan nutritionnel total (kcal, carbs, proteins, fat)
- consulter la liste des ingrédients

---

## 2. Saisie des ventes (NOUVEAU)

Le Vendeur peut enregistrer une vente en spécifiant :

- la recette vendue
- la quantité
- un rating (1–5)
- un commentaire (optionnel)
- la date (automatique)

Les ventes sont sauvegardées dans la base SQLite.

---

## 3. Rapport des ventes (NOUVEAU)

Le Vendeur peut consulter :

- le nombre total de ventes par recette
- la moyenne d’évaluation
- les commentaires associés aux ventes

---

# Modèle UML mis à jour (Livrable 4)

Le modèle UML comprend :

- `User` (rôle WAITER inclus)
- `Recipe`
- `Ingredient`
- `Sale` (nouvelle classe requise pour Livrable 4)

Relations :

- `Recipe` 1 → * `Ingredient`
- `Recipe` 1 → * `Sale`

Diagrammes de séquence ajoutés :

- enregistrement d’une vente
- consultation du rapport des ventes
- calcul de la moyenne d’évaluation
- affichage d’une recette

Tous les diagrammes sont situés dans :  
`doc/uml/`

---

# Structure du dépôt

app/                  → Code Android Studio (Java + XML)  
app/src/test/         → Tests JUnit (hérités du livrable 3)  
doc/uml/              → Diagrammes UML (classes et séquences)  
doc/Rapport/          → Rapport final en format Markdown (nouveau)
demonstrations/       → Vidéo de démonstration du livrable 4  
README.md             → Documentation principale  
.gitignore            → Exclusions Android/Gradle

### Note importante :

Un fichier Markdown contenant le rapport final complet a été créé et ajouté dans :
Groupe-31-repo/app/doc/Rapport/rapport_final_livrable_4.md

---

# Installation et exécution

## 1. Cloner le dépôt

git clone https://github.com/uOttawa-2025-2026-seg2505-projet/Groupe-31-repo.git

## 2. Ouvrir dans Android Studio

File → Open → sélectionner le dossier du projet.

---

## 3. Lancer l’application

- Lancer un émulateur Android API 30+
- OU connecter un appareil physique
- Appuyer sur Run app

---

# Scénario de validation — Livrable 4

## 1. Administrateur (admin / admin-pwd)

- réinitialiser la base
- réinitialiser un mot de passe
- modifier un utilisateur
- afficher la liste des utilisateurs

---

## 2. Chef (chef / chef-pwd)

### Recettes

- créer une recette
- modifier une recette
- supprimer une recette

### Ingrédients

- scanner un ingrédient (QR ou code-barres)
- récupérer les données nutritionnelles via OpenFoodFacts
- afficher les nutriments
- modifier un ingrédient
- supprimer un ingrédient
- calculer le bilan nutritionnel total

---

## 3. Vendeur (waiter / waiter-pwd)

### Consultation

- afficher la liste des recettes
- voir le bilan nutritionnel
- consulter les ingrédients

### Enregistrement d’une vente

- sélectionner une recette
- entrer la quantité
- entrer un rating
- ajouter un commentaire
- sauvegarder la vente

### Rapport des ventes

- afficher le nombre total de ventes par recette
- afficher la moyenne des évaluations
- consulter les commentaires
- voir la mise à jour après une nouvelle vente

---

# Limitations connues

- Pas de graphiques dans le rapport (optionnel)
- Mode hors-ligne non supporté pour OpenFoodFacts
- Images prises dans une banque locale interne

---

# Tag du livrable

deliverable-4

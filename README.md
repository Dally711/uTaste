# Groupe-31-repo

# Projet : uTaste
Application Android développée dans le cadre du projet de **SEG2505 – Conception et implémentation de “uTaste”** (Automne 2025-2026).  
Ce livrable correspond à la première version fonctionnelle (Livrable 1) du projet.

# Équipe

| Jaime Tapa | Scrum Master / Responsable GitHub | 300398470 |
| Luca Ferriss | Développeur principal (UI / authentification) | 300432658 |
| Tristan Lauter | Développeur (Base de données / modèle utilisateur) | 300428312 |
| Jaffer Nasrallah | Développeur (Tests / intégration) |

# Objectif du livrable 1 :

Ce premier livrable vise à:
- Configurer le dépôt GitHub et assurer une structure de projet propre.
- Implémenter les rôles : **Administrator**, **Chef**, et **Waiter**.
- Réaliser :
    - Une page d’accueil avec le logo uOttawa et le nom du projet.
    - Le système d’authentification par rôle.
    - Le changement de mot de passe après connexion.
    - La gestion des utilisateurs *Waiter* (ajout, modification, suppression) par l’administrateur.
- Les données sont stockées **en mémoire** ; aucune base SQLite n’est requise pour ce livrable.

# Structure du dépôt:
app/ → Code source principal de l’application Android
doc/ → Documentation du projet et diagrammes PlantUML
uml/ → Diagrammes de classes et d’activités
rapport/ → Notes et modèles conceptuels
tests/ → Scripts et données de test
vidéos/ → Vidéo de démonstration (< 10 min)
.gitignore → Fichier d’exclusion Android
README.md → Documentation principale
testCommit.txt → Fichier de test de commit

# Installation et exécution

1. Cloner le dépôt
   ```bash
   git clone https://github.com/uOttawa-2025-2026-seg2505-projet/Groupe-31-repo.git

2. Ouvrir le projet dans Android Studio
Fichier → Open... → sélectionner le dossier du projet.
Vérifier que le SDK Android ≥ 24 est installé.

3. Exécuter l’application
Lancer un émulateur ou connecter un appareil physique.
Cliquer sur Run app.

# Scénario de validation

1. Lancer l’application.
2. S’authentifier avec :
    - admin / admin-pwd
    - chef / chef-pwd
3. Vérifier que chaque utilisateur voit sa propre page.
4. En tant qu’administrateur :
    - Créer, modifier ou supprimer un utilisateur Waiter (mot de passe : waiter-pwd).
5. Vérifier les champs :
    - Aucun champ vide.
    - Message d’erreur en cas d’erreur de saisie.
6. Se déconnecter et tester le nouveau Waiter.

# Modèle conceptuel

Les diagrammes UML se trouve dans `doc/uml/`.  
Ils montres :
- La classe `User` (nom, prénom, courriel, mot de passe).
- Trois sous-classes : `Administrator`, `Chef`, `Waiter`.
- Le processus d’authentification (diagramme d’activité).
- La création d'un compte Waiter (diagramme d’activité).

# Limites actuelles

- Pas encore de base de données (tout est en mémoire).
- Les fonctions du Chef et du Waiter seront ajoutées plus tard.
- Interface simple, sans design avancé.

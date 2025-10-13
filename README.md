# Groupe-31-repo

<<<<<<< Updated upstream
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
=======
uTaste -- Livrable 1
===================

Description du projet
---------------------

uTaste est une application Android destinée à la gestion d'un restaurant gastronomique.\
Elle permet à différents types d'utilisateurs (Administrator, Chef et Waiter) de se connecter et d'accéder à des fonctionnalités adaptées à leur rôle.

Dans ce premier livrable, l'objectif est de mettre en place :

-   Une fenêtre d'accueil avec le logo de l'Université d'Ottawa et une invite d'authentification.

-   La création des rôles **Administrator**, **Chef** et **Waiter**.

-   La création d'utilisateurs par défaut pour les rôles **Administrator** et **Chef**.

-   L'authentification des utilisateurs et l'ouverture de leur fenêtre respective.

-   Une fonction de changement de mot de passe disponible après authentification.

-   Une gestion des utilisateurs Waiter par l'Administrator (ajout, suppression, modification).

* * * * *

Instructions de reconstruction
------------------------------

1.  Cloner le dépôt GitHub :\
    `git clone https://github.com/uOttawa-2025-2026-seg2505-projet/Groupe-31-repo.git`

2.  Ouvrir le projet dans Android Studio.

3.  Lancer l'application sur un émulateur ou un appareil Android physique.

* * * * *

Scénario de validation
----------------------

1.  Lancer l'application : l'écran d'accueil affiche le logo uOttawa, le nom du projet et une invite d'authentification.

2.  Essayer de se connecter avec les identifiants prédéfinis :

    -   Administrateur : email `admin@utaste.com`, mot de passe `admin-pwd`.

    -   Chef : email `chef@utaste.com`, mot de passe `chef-pwd`.

3.  Après authentification, l'utilisateur est dirigé vers une interface correspondant à son rôle :

    -   **Administrator** : accès aux fonctionnalités de gestion des Waiters (ajout, suppression, modification).

    -   **Chef** : affichage d'une page dédiée au rôle de Chef.

    -   **Waiter** : affichage d'une page dédiée au rôle de Waiter.

4.  Tester la fonctionnalité **Change Password** disponible après authentification.

5.  Depuis l'espace Administrator, tester la création d'un Waiter avec une adresse email et un mot de passe.

6.  Vérifier qu'un Waiter peut ensuite se connecter avec les informations créées.

7.  Vérifier que la déconnexion ramène à l'écran d'accueil.

* * * * *

Limites actuelles
-----------------

-   Les données des utilisateurs sont stockées uniquement en mémoire, donc elles ne persistent pas après la fermeture de l'application.

-   Les fonctionnalités accessibles depuis chaque rôle (exemple : gestion de recettes pour le Chef, ventes pour le Waiter) ne sont pas encore implémentées.

-   Le modèle de base de données SQLite n'est pas encore intégré (prévu pour un livrable futur).

* * * * *

Organisation du projet
----------------------

-   Code source Android Studio disponible dans le dossier `app/`.

-   Fichier `.gitignore` configuré pour exclure les fichiers binaires, temporaires et APK.

-   Diagrammes UML présents dans le dossier `doc/`.

-   README au format Markdown (ce document).

-   Vidéo de démonstration de moins de 10 minutes montrant les fonctionnalités du livrable.

* * * * *

Contributions
-------------

Chaque membre de l'équipe contribue via sa propre branche Git.\
Les branches sont fusionnées dans la branche principale (`main`) pour chaque version stable.\
Un tag **deliverable-1** est associé au commit final du livrable.
>>>>>>> Stashed changes

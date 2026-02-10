# Demo Spring Boot MVC – Migration vers MySQL (Console)

## 📌 Description
Ce projet est une application Java organisée selon l’architecture **MVC**.
Initialement basée sur une **Map en mémoire**, l’application a été **migrée vers une base de données MySQL** en utilisant **JDBC**.

L’objectif principal de cette migration est de **remplacer le stockage en mémoire par une persistance réelle**, sans modifier la logique métier ni l’interface des services et contrôleurs.

---

## 🏗 Architecture du projet

L’architecture respecte le principe de séparation des responsabilités :

- **Model**
  - `User` : représente l’entité utilisateur (id, nom, email)

- **Repository**
  - `UserRepository` : interface définissant les opérations CRUD
  - `UserRepositoryImpl` : implémentation utilisant **MySQL via JDBC**

- **Service**
  - `UserService` / `UserServiceImpl` : contient la logique métier
  - Aucun changement lors de la migration (principe d’indépendance)

- **Controller**
  - `UserController` : gère les actions utilisateurs
  - Aucun changement lors de la migration

---

## ⚙ Technologies utilisées

- Java 21
- Spring Boot (structure du projet)
- Maven
- MySQL 8
- JDBC (Driver MySQL)

---

## 🗄 Base de données

### Base
- Nom : `gestion_utilisateur`

### Table
```sql
CREATE TABLE users (
    id BIGINT PRIMARY KEY,
    username VARCHAR(100),
    email VARCHAR(150)
);
🔧 Configuration de la base de données

La connexion MySQL est configurée via JDBC :

Hôte : localhost

Port : 3306

Base : gestion_utilisateur

Utilisateur : root

Mot de passe : défini lors de l’installation MySQL

Exemple d’URL JDBC : jdbc:mysql://localhost:3306/gestion_utilisateur?useSSL=false&serverTimezone=UTC

🔄 Migration Map → MySQL

| Avant migration           | Après migration                       |
| ------------------------- | ------------------------------------- |
| Stockage en mémoire (Map) | Stockage persistant MySQL             |
| Données perdues à l’arrêt | Données conservées                    |
| Pas de SQL                | Requêtes SQL (INSERT, SELECT, DELETE) |
| Repository couplé à Map   | Repository basé sur JDBC              |

🧠 Fonctionnalités

Ajouter un utilisateur (INSERT)

Rechercher un utilisateur par ID (SELECT)

Afficher tous les utilisateurs (SELECT)

Supprimer un utilisateur (DELETE)

▶ Exécution

L’application est lancée depuis la classe : DemoApplication
ou
mvn clean compile exec:java en console

🧪 Vérification des données

Les résultats peuvent être vérifiés directement dans MySQL :
SELECT * FROM users;


📚 Auteur

Maeva Ewolo

# Lost Objects Management System

## 🎓 Cadre Académique
Ce projet a été réalisé dans le cadre du module **Développement JEE** au sein de l'**ENSAM Casablanca**.

**Objectif :** Concevoir et développer une plateforme de gestion d'objets perdus en utilisant l'écosystème Spring.

---

## 📂 Structure du Projet
- **springboot-app/** : Cœur de l'application (Backend Spring Boot + Frontend Thymeleaf).
- **database/** : Scripts SQL d'initialisation (lostobjects.sql) pour MySQL.

---

## 🛠 Technologies Utilisées
- **Framework :** Spring Boot 3
- **Moteur de Template :** Thymeleaf
- **Persistance :** Spring Data JPA (Hibernate)
- **Base de Données :** MySQL
- **Design :** Bootstrap 5

---

## 🚀 Installation & Configuration

### 1. Base de données
- Assurez-vous d'avoir un serveur MySQL installé.
- Importez le fichier situé dans `database/lostobjects.sql`.

### 2. Configuration de l'Application
1. Importez le dossier `springboot-app/` dans votre IDE (IntelliJ IDEA recommandé).
2. Modifiez le fichier `src/main/resources/application.properties` pour correspondre à vos accès locaux :
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/votre_base_de_donnees
   spring.datasource.username=votre_utilisateur
   spring.datasource.password=votre_mot_de_passe

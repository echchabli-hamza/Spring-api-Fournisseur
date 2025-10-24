# Projet Gestion des Fournisseurs

## Description  
Ce projet permet de gérer les fournisseurs d’une entreprise avec les opérations CRUD :  
- Créer un fournisseur  
- Lire (lister) les fournisseurs  
- Mettre à jour un fournisseur  
- Supprimer un fournisseur  

Le backend utilise Spring MVC + JPA / Hibernate, et PostgreSQL comme base de données.

## Technologies  
- Java 17  
- Spring MVC  
- Spring Data JPA / Hibernate  
- PostgreSQL  
- Maven  
- Serveur Tomcat (ou tout conteneur de servlets)

## Structure du projet  
src/
├─ main/java/com/monentreprise/
│ ├─ controller/ # Contrôleurs Spring MVC
│ ├─ service/ # Logique métier
│ ├─ repository/ # Interfaces JPA
│ ├─ model/ # Entités (Fournisseur, etc.)
│ └─ config/ # Configuration (Spring, base de données)
└─ main/resources/
├─ application.properties 
└─ static/ / templates/ 

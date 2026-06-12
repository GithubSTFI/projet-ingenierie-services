# Projet Ingénierie des Services : Gestion des Ressources

Ce projet met en œuvre deux backends (REST et SOAP) connectés à la même base de données PostgreSQL, partageant le dossier d'uploads de fichiers, et utilisant une authentification JWT unifiée et interopérable.

## Structure du projet

- `rest-backend/` : API REST implémentée avec Spring Boot (Port 8080).
- `soap-backend/` : Web Services SOAP implémentés avec Spring Boot et Apache CXF (Port 8081).
- `uploads/` : Dossier généré automatiquement pour stocker les fichiers uplaodés (partagé entre les 2 backends).

## Lancement avec Docker Compose (Recommandé)

Cette méthode est la plus simple car elle lance PostgreSQL, le backend REST et le backend SOAP simultanément.

1. Assurez-vous d'avoir Docker et Docker Compose installés sur votre machine.
2. Ouvrez un terminal à la racine du projet (`Dev-ing-service`).
3. Lancez la commande suivante :
   ```bash
   docker-compose up --build -d
   ```
4. Les services seront disponibles aux adresses suivantes :
   - **REST API** : `http://localhost:8080/api/...`
   - **SOAP WSDL (Auth)** : `http://localhost:8081/ws/auth?wsdl`
   - **SOAP WSDL (Resource)** : `http://localhost:8081/ws/resource?wsdl`
   - **SOAP WSDL (Admin)** : `http://localhost:8081/ws/admin?wsdl`

## Lancement manuel en local (Développement)

Si vous souhaitez exécuter le projet depuis un IDE (comme NetBeans) sans Docker :

1. Démarrez un serveur PostgreSQL sur votre port local `5432`.
2. Créez une base de données nommée `resources_db` (ou le nom spécifié dans votre `application.properties`).
3. Vérifiez vos identifiants PostgreSQL (Par défaut: `postgres` / `0000`).
4. Démarrez `RestBackendApplication.java` depuis `rest-backend` (il s'attachera au port 8080).
5. Démarrez `SoapBackendApplication.java` depuis `soap-backend` (il s'attachera au port 8081).

## Interopérabilité

- Vous pouvez vous inscrire via l'API REST : `POST /api/auth/register`
- Vous pouvez ensuite vous connecter via le SOAP `login` et obtenir un token JWT.
- Ce token JWT peut être passé dans l'en-tête `Authorization: Bearer <token>` de n'importe quelle requête REST ou SOAP pour vous authentifier !

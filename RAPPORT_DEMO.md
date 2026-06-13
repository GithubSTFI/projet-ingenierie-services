# 🚀 Rapport de Démonstration : Projet Ingénierie des Services

Ce rapport contient les étapes pas-à-pas et les requêtes (JSON et XML) pour réaliser une démonstration complète du projet.

> **💡 Convention** : Remplacez `<TOKEN>` par le token JWT obtenu après le login. Remplacez `<ID>` par l'UUID retourné lors de la création d'une ressource ou d'un utilisateur.

---

## 🌐 PARTIE 1 — BACKEND REST (Déployé sur Render)

### 🔐 1.1 — Authentification

#### ✅ Déjà testé — Inscription
`POST https://rest-backend-dob5.onrender.com/api/auth/register`
```json
{
  "username": "professeur",
  "email": "prof@ecole.com",
  "password": "password123"
}
```
*Réponse attendue : 200 OK — "Utilisateur enregistré avec succès."*

---

#### ✅ Déjà testé — Connexion (Login)
`POST https://rest-backend-dob5.onrender.com/api/auth/login`
```json
{
  "username": "professeur",
  "password": "password123"
}
```
*Réponse attendue : 200 OK — Un objet JSON contenant le `token` JWT. **Copiez ce token !***

---

### 📦 1.2 — Gestion des Ressources

> **Header requis pour toutes ces requêtes :**
> - `Authorization` : `Bearer <TOKEN>`
> - `Content-Type` : `application/json`

#### ✅ Déjà testé — Créer une ressource
`POST https://rest-backend-dob5.onrender.com/api/resources`
```json
{
  "title": "Cours Architecture Logicielle",
  "description": "Support de cours pour l'ingénierie des services."
}
```
*Réponse attendue : 201 Created — L'objet ressource avec son `id` UUID.*

---

#### 📋 Lister toutes mes ressources
`GET https://rest-backend-dob5.onrender.com/api/resources`

*(Pas de body. Un ADMIN voit toutes les ressources, un USER ne voit que les siennes.)*

*Réponse attendue : 200 OK — Un tableau JSON de ressources.*

---

#### 🔍 Obtenir une ressource par ID
`GET https://rest-backend-dob5.onrender.com/api/resources/<ID>`

*Remplacez `<ID>` par l'UUID de la ressource.*

*Réponse attendue : 200 OK — L'objet ressource complet.*

---

#### ✏️ Modifier une ressource
`PUT https://rest-backend-dob5.onrender.com/api/resources/<ID>`
```json
{
  "title": "Cours Architecture - Mis à jour",
  "description": "Version 2 du support de cours."
}
```
*Réponse attendue : 200 OK — L'objet ressource mis à jour.*

---

#### 🗑️ Supprimer une ressource
`DELETE https://rest-backend-dob5.onrender.com/api/resources/<ID>`

*(Pas de body.)*

*Réponse attendue : 200 OK — "Ressource supprimée avec succès."*

---

#### 📎 Uploader un fichier sur une ressource
`POST https://rest-backend-dob5.onrender.com/api/resources/<ID>/upload`

> **⚠️ Changement de Content-Type pour cet endpoint !**
> Dans Postman, onglet **Body** → sélectionnez **form-data** :
> - Key : `file` | Type : **File** | Value : *sélectionnez un fichier PDF ou image*

*Réponse attendue : 200 OK — La ressource mise à jour avec une URL `fileUrl`.*

---

#### 📥 Télécharger un fichier (Public — Sans token)
`GET https://rest-backend-dob5.onrender.com/api/files/<nom-du-fichier>`

*Le `nom-du-fichier` se trouve dans le champ `fileUrl` retourné lors de l'upload.*

*Réponse attendue : Le fichier est téléchargé directement.*

---

### 👑 1.3 — Administration (Réservé ADMIN)

> Pour tester ces endpoints, vous devez d'abord **promouvoir un utilisateur en ADMIN** (voir étape 1.3.3 ci-dessous).
>
> **Header requis :**
> - `Authorization` : `Bearer <TOKEN_ADMIN>`

#### 👥 Lister tous les utilisateurs
`GET https://rest-backend-dob5.onrender.com/api/admin/users`

*Réponse attendue : 200 OK — Tableau de tous les utilisateurs inscrits.*

---

#### 👤 Obtenir un utilisateur par ID
`GET https://rest-backend-dob5.onrender.com/api/admin/users/<ID_USER>`

*Réponse attendue : 200 OK — Détails de l'utilisateur.*

---

#### 🔑 Changer le rôle d'un utilisateur (Promouvoir en ADMIN)
`PUT https://rest-backend-dob5.onrender.com/api/admin/users/<ID_USER>/role?role=ROLE_ADMIN`

> Dans Postman, onglet **Params** → Key: `role`, Value: `ROLE_ADMIN`
> *(Pas de body JSON nécessaire.)*

*Réponse attendue : 200 OK — "Rôle mis à jour avec succès."*

> **Astuce démo :** Après cette étape, reconnectez-vous avec cet utilisateur (`/login`). Le nouveau token contiendra le rôle `ROLE_ADMIN` et vous débloquera l'accès aux endpoints Admin !

---

#### ❌ Supprimer un utilisateur
`DELETE https://rest-backend-dob5.onrender.com/api/admin/users/<ID_USER>`

*Réponse attendue : 200 OK — "Utilisateur supprimé."*

---

## 📡 PARTIE 2 — BACKEND SOAP (Port 8081) avec SoapUI

> **🚀 Comment configurer SoapUI :**
> 1. Dans SoapUI, cliquez sur le bouton **SOAP** (en haut à gauche) pour créer un "New SOAP Project".
> 2. Dans la case **Initial WSDL**, collez l'un des liens WSDL ci-dessous (ex: `http://localhost:8081/ws/auth?wsdl`).
> 3. Laissez les options par défaut et cliquez sur **OK**. SoapUI va générer automatiquement le dossier à gauche avec toutes les requêtes XML prêtes à l'emploi !
> 
> **🔐 Comment ajouter le Token JWT dans SoapUI :**
> Pour les requêtes protégées (Ressources et Admin), vous devez fournir le Token récupéré au moment du Login :
> 1. Ouvrez votre requête dans SoapUI (double-clic sur "Request 1").
> 2. Tout en bas de la fenêtre de la requête, cliquez sur le petit onglet **Headers**.
> 3. Cliquez sur le bouton **+** vert pour ajouter un nouveau header.
> 4. **Header** : `Authorization`
> 5. **Value** : `Bearer <VOTRE_TOKEN>`

### 🔍 Les 3 WSDL à importer dans SoapUI
Vous devez créer un projet SOAP (le bouton SOAP) pour chacun de ces 3 contrats :
- **Service Authentification** : `http://localhost:8081/ws/auth?wsdl`
- **Service Ressources** : `http://localhost:8081/ws/resource?wsdl`
- **Service Administration** : `http://localhost:8081/ws/admin?wsdl`

---

### 🔐 2.1 — Authentification SOAP

#### Inscription
`POST http://localhost:8081/ws/auth`
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:soap="http://service.soap.project.cm/">
   <soapenv:Header/>
   <soapenv:Body>
      <soap:register>
         <username>etudiant_soap</username>
         <email>soap@ecole.com</email>
         <password>password123</password>
      </soap:register>
   </soapenv:Body>
</soapenv:Envelope>
```

---

#### Connexion
`POST http://localhost:8081/ws/auth`
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:soap="http://service.soap.project.cm/">
   <soapenv:Header/>
   <soapenv:Body>
      <soap:login>
         <username>professeur</username>
         <password>password123</password>
      </soap:login>
   </soapenv:Body>
</soapenv:Envelope>
```
*⭐ Preuve de l'interopérabilité : l'utilisateur créé en REST peut se connecter en SOAP !*

---

### 📦 2.2 — Ressources SOAP

#### Créer une ressource
`POST http://localhost:8081/ws/resource`
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:soap="http://service.soap.project.cm/">
   <soapenv:Header/>
   <soapenv:Body>
      <soap:createResource>
         <title>Cours SOAP</title>
         <description>Ressource créée via Web Service SOAP.</description>
      </soap:createResource>
   </soapenv:Body>
</soapenv:Envelope>
```

---

#### Lister toutes mes ressources
`POST http://localhost:8081/ws/resource`
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:soap="http://service.soap.project.cm/">
   <soapenv:Header/>
   <soapenv:Body>
      <soap:getAllResources/>
   </soapenv:Body>
</soapenv:Envelope>
```
*⭐ Preuve de la base partagée : la ressource créée en REST apparaît ici !*

---

#### Modifier une ressource
`POST http://localhost:8081/ws/resource`
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:soap="http://service.soap.project.cm/">
   <soapenv:Header/>
   <soapenv:Body>
      <soap:updateResource>
         <id>REMPLACEZ-PAR-L-UUID</id>
         <title>Cours SOAP - Modifié</title>
         <description>Mise à jour via SOAP.</description>
      </soap:updateResource>
   </soapenv:Body>
</soapenv:Envelope>
```

---

#### Supprimer une ressource
`POST http://localhost:8081/ws/resource`
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:soap="http://service.soap.project.cm/">
   <soapenv:Header/>
   <soapenv:Body>
      <soap:deleteResource>
         <id>REMPLACEZ-PAR-L-UUID</id>
      </soap:deleteResource>
   </soapenv:Body>
</soapenv:Envelope>
```

---

### 👑 2.3 — Administration SOAP

#### Lister tous les utilisateurs
`POST http://localhost:8081/ws/admin`
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:soap="http://service.soap.project.cm/">
   <soapenv:Header/>
   <soapenv:Body>
      <soap:getAllUsers/>
   </soapenv:Body>
</soapenv:Envelope>
```

---

#### Changer le rôle d'un utilisateur
`POST http://localhost:8081/ws/admin`
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:soap="http://service.soap.project.cm/">
   <soapenv:Header/>
   <soapenv:Body>
      <soap:updateUserRole>
         <id>REMPLACEZ-PAR-L-UUID-USER</id>
         <role>ROLE_ADMIN</role>
      </soap:updateUserRole>
   </soapenv:Body>
</soapenv:Envelope>
```

---

## 🐳 PARTIE 3 — DÉPLOIEMENT DOCKER

1. Stoppez les applications dans IntelliJ.
2. Dans un terminal à la racine du projet, tapez :
   ```bash
   docker-compose up --build -d
   ```
3. Les services seront disponibles aux mêmes adresses (`localhost:8080` et `localhost:8081`).

---

**Conclusion suggérée pour le jury** : *"Ce projet prouve la maîtrise de deux architectures radicalement différentes (REST et SOAP), unifiées par une base de données commune et sécurisées par des JWT interopérables, le tout packagé et prêt à être déployé dans le cloud via Docker."*

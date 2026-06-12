# d:/Bureau/Dev-ing-service/rest-backend/Dockerfile

# Étape 1 : Construction (Build) avec Maven et Java 17
FROM maven:3.9-eclipse-temurin-17-alpine AS build
WORKDIR /app

# Copier le fichier pom.xml et télécharger les dépendances (optimisation du cache Docker)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copier le code source et compiler l'application
COPY src ./src
RUN mvn clean package -DskipTests

# Étape 2 : Exécution (Runtime) avec un JRE léger
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Création du dossier d'upload de fichiers
RUN mkdir -p /uploads
# Indique à Docker que /uploads est destiné à être monté en volume externe
VOLUME /uploads

# Copie du jar compilé depuis l'étape précédente
COPY --from=build /app/target/rest-backend-0.0.1-SNAPSHOT.jar app.jar

# Exposition du port REST
EXPOSE 8080

# Commande d'exécution du backend REST
CMD ["java", "-jar", "app.jar"]

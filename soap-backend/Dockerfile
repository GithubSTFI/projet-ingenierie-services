# d:/Bureau/Dev-ing-service/soap-backend/Dockerfile

# Étape 1 : Construction avec Maven
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app
# On copie d'abord le pom.xml pour télécharger les dépendances (optimisation du cache Docker)
COPY pom.xml .
RUN mvn dependency:go-offline
# On copie le code source et on compile
COPY src ./src
RUN mvn clean package -DskipTests

# Étape 2 : Image finale allégée avec JRE uniquement
FROM eclipse-temurin:17-jre
WORKDIR /app
# On récupère le fichier .jar généré à l'étape 1
COPY --from=build /app/target/soap-backend-0.0.1-SNAPSHOT.jar app.jar
# Le backend SOAP tourne sur le port 8081
EXPOSE 8081
# Commande de démarrage
ENTRYPOINT ["java", "-jar", "app.jar"]

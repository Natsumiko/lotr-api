# ── Stage 1 : Build ───────────────────────────────────────────────────────────
# On utilise une image Maven + JDK 21 pour compiler
FROM maven:3.9-eclipse-temurin-21-alpine AS builder

WORKDIR /app

# Copie d'abord le pom.xml seul pour profiter du cache Docker :
# si le pom.xml ne change pas, Maven ne retélécharge pas les dépendances
COPY pom.xml .
RUN mvn dependency:go-offline -q

# Copie le code source et compile (sans les tests — ils tournent en CI)
COPY src ./src
RUN mvn package -DskipTests -q

# ── Stage 2 : Runtime ─────────────────────────────────────────────────────────
# Image JRE légère — pas besoin du JDK complet en production
FROM eclipse-temurin:21-jre-alpine

# Sécurité : on ne tourne pas en root
RUN addgroup -S lotr && adduser -S lotr -G lotr
USER lotr

WORKDIR /app

# Copie uniquement le JAR depuis le stage builder
COPY --from=builder /app/target/lotr-api-*.jar app.jar

# Port exposé par Spring Boot
EXPOSE 8080

# Optimisations JVM pour les conteneurs :
# -XX:+UseContainerSupport = respecte les limites mémoire K8s
# -XX:MaxRAMPercentage = utilise 75% de la RAM allouée
ENTRYPOINT ["java", \
    "-XX:+UseContainerSupport", \
    "-XX:MaxRAMPercentage=75.0", \
    "-Djava.security.egd=file:/dev/./urandom", \
    "-jar", "app.jar"]

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
# Utilisateur non-root : un conteneur compromis n'a pas les droits root
RUN addgroup -S app && adduser -S app -G app
COPY --chown=app:app target/*.jar app.jar
USER app
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]

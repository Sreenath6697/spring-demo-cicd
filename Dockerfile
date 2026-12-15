FROM eclipse-temurin:25-jre

WORKDIR /app
COPY target/*.jar app.jar
EXPOSE 8080


LABEL authors="Admin"

ENTRYPOINT ["java", "-jar","app.jar"]
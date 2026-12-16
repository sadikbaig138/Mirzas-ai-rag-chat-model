FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre

WORKDIR /app

RUN groupadd --system spring \
    && useradd --system --gid spring spring

COPY --chown=spring:spring target/mirzas_ai-0.0.1-SNAPSHOT.jar /app/mirzas_ai-0.0.1-SNAPSHOT.jar

USER spring

EXPOSE 8080

ENV JAVA_TOOL_OPTIONS="-XX:InitialRAMPercentage=20.0 -XX:MaxRAMPercentage=65.0"

ENTRYPOINT ["java", "-jar", "/app/mirzas_ai-0.0.1-SNAPSHOT.jar"]
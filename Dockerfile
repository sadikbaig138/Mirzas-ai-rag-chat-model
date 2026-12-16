COPY src ./src

RUN mvn clean package -DskipTests

# Stage 2: Run Spring Boot application
FROM eclipse-temurin:21-jre

WORKDIR /app

RUN groupadd --system spring \
    && useradd --system --gid spring spring

COPY --from=build /app/target/*.jar /app/mirzas_ai-0.0.1-SNAPSHOT.jar.jar

RUN chown spring:spring /app/app.jar

USER spring

EXPOSE 8080

ENV JAVA_TOOL_OPTIONS="-XX:InitialRAMPercentage=20.0 -XX:MaxRAMPercentage=65.0"

ENTRYPOINT ["java", "-jar", "/app/mirzas_ai-0.0.1-SNAPSHOT.jar"]
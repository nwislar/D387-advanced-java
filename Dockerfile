FROM openjdk:21-jdk-slim

ARG JAR_FILE=target/*.jar

COPY target/D387_sample_code-0.0.2-SNAPSHOT.jar app.jar

EXPOSE 8080 4200

ENTRYPOINT [ "java", "-jar", "/app.jar" ]

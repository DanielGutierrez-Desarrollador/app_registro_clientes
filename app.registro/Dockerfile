FROM openjdk:21-jdk-slim
ARG JAR_FILE=target/pruebaTecRegistro-0.0.1.jar
COPY ${JAR_FILE} app_pruebaTecRegistro.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app_pruebaTecRegistro.jar"]
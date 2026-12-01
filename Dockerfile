FROM eclipse-temurin:17-jre

WORKDIR /app
COPY target/secure-orders-demo-1.0.0.jar app.jar

# Configuración deliberadamente insegura para Checkov.
USER root
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]

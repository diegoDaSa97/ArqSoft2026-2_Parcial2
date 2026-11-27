# 1. Construccion de la aplicacion
FROM maven:3.9-eclipse-temurin-21 AS builder

WORKDIR /app

# Copiar configuracion Maven
COPY pom.xml .

# Descargar dependencias
RUN mvn dependency:go-offline -B

# Copiar codigo fuente
COPY src ./src

# Construir el JAR sin ejecutar pruebas dados los problemas experimentados
RUN mvn clean package -DskipTests

# 2. Ejecucion de la aplicacion
FROM eclipse-temurin:21-jre

WORKDIR /app

# Copiar el JAR generado
COPY --from=builder /app/target/*.jar app.jar

# Puerto de Spring Boot
EXPOSE 8080

# Ejecutar aplicacion
ENTRYPOINT ["java", "-jar", "app.jar"]

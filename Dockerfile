# ---- Etapa 1: Build con Maven ----
FROM maven:3.9.6-eclipse-temurin-21 AS builder

WORKDIR /app

# Copiamos el archivo pom y descargamos dependencias (cache)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copiamos el código
COPY src ./src

# Construimos el JAR final
RUN mvn clean package -DskipTests

# ---- Etapa 2: Imagen final para correr la app ----
FROM eclipse-temurin:21-jre

WORKDIR /app

# Copiamos el JAR desde la imagen anterior
COPY --from=builder /app/target/*.jar app.jar

# Exponer el puerto del servidor
EXPOSE 8080

# Ejecutar
ENTRYPOINT ["java", "-jar", "app.jar"]

# Passo 1: Usar uma imagem oficial do Java 21 para rodar o app
FROM eclipse-temurin:21-jdk-jammy

# Passo 2: Definir a pasta de trabalho dentro do container
WORKDIR /app

# Passo 3: Copiar o arquivo .jar da nossa máquina para dentro do container
COPY target/springboot-0.0.1-SNAPSHOT.jar app.jar

# Passo 4: Expor a porta 8080 que a nossa API usa
EXPOSE 8080

# Passo 5: Comando para ligar a API assim que o container iniciar
ENTRYPOINT ["java", "-jar", "app.jar"]
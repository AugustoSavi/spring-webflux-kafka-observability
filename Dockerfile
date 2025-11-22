FROM eclipse-temurin:25-jdk-alpine

# Diretório da aplicação
WORKDIR /app

# Copia o JAR compilado
COPY target/*.jar app.jar

# Variáveis de otimização (opcionais)
#ENV JAVA_TOOL_OPTIONS="-Xms512m -Xmx800m"

# Porta padrão da aplicação
EXPOSE 8080

# Executa o serviço
ENTRYPOINT ["java", "-jar", "app.jar"]

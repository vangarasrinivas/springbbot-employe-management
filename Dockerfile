
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY target/employes-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 10000

ENTRYPOINT ["sh", "-c", "java -Dserver.port=${PORT:-10000} -jar app.jar"]

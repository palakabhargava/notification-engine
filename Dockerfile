FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY target/*.jar notification-engine.jar

EXPOSE 8082

ENTRYPOINT ["java","-jar","notification-engine.jar"]
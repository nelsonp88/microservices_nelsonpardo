FROM maven:3.9.11-amazoncorretto-25-alpine AS build
WORKDIR C:/app

COPY ./pom.xml C:/app/pom.xml
COPY ./src/main/java/com/nelsonpardo/microservices/clientes_service/ClientesServiceApplication.java	C:/app/src/main/java/com/nelsonpardo/microservices/clientes_service/ClientesServiceApplication.java

RUN mvn -f C:/app/pom.xml clean package

COPY . C:/app
RUN mvn -f C:/app/pom.xml clean package

FROM openjdk:25-jdk-slim
EXPOSE 5000
COPY --from=build C:/app/target/*.jar app.jar
ENTRYPOINT [ "sh", "-c", "java -jar /app.jar" ]
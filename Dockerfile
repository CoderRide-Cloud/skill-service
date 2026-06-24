# Build from monorepo root: docker build -f skill-service/Dockerfile -t skill-service .
# syntax=docker/dockerfile:1
FROM eclipse-temurin:21-jdk-alpine AS build
RUN apk add --no-cache maven
WORKDIR /workspace
COPY common-lib ./common-lib
RUN cd common-lib && mvn clean install -DskipTests -q
COPY skill-service/pom.xml ./skill-service/pom.xml
COPY skill-service/src ./skill-service/src
RUN cd skill-service && mvn clean package -DskipTests -q
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /workspace/skill-service/target/*.jar app.jar
EXPOSE 8085
ENTRYPOINT ["java", "-jar", "app.jar"]

# Stage 1: build social network service
FROM maven:3.8.4-openjdk-17-slim AS build
WORKDIR /app
COPY . .
RUN mvn clean install

# Stage 2: run social network service
FROM azul/zulu-openjdk-alpine:17
MAINTAINER social-network.com
WORKDIR /app
COPY --from=build /app/target/social-network-service.jar ./social-network-service.jar
ENTRYPOINT ["java","-jar","social-network-service.jar"]
EXPOSE 8080

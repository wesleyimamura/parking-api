# -------- Build stage --------
FROM gradle:9.4-jdk21 AS build
WORKDIR /build
COPY . .
RUN ./gradlew clean bootJar

# -------- Runtime stage --------
FROM azul/zulu-openjdk-alpine:21
WORKDIR /app

COPY --from=build /build/build/libs/*.jar app.jar

ENV SPRING_PROFILES_ACTIVE=default

EXPOSE 3003

ENTRYPOINT ["java","-jar","app.jar"]

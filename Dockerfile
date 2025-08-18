# 빌드 스테이지
FROM --platform=linux/amd64 openjdk:17-jdk-slim AS build

WORKDIR /app

# Gradle 래퍼와 빌드 파일 복사
COPY gradlew .
COPY gradle gradle
COPY build.gradle .
COPY settings.gradle .

# 소스 코드 복사 및 빌드
COPY src src
RUN ./gradlew bootJar --parallel --build-cache

# 실행 스테이지
FROM --platform=linux/amd64 openjdk:17-jdk-slim
WORKDIR /app
COPY --from=build /app/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]

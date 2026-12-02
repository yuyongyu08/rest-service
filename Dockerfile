# syntax=docker/dockerfile:1

# 阶段 1：编译打包
FROM maven:3.9-eclipse-temurin-17 AS builder
WORKDIR /build
# 注入镜像源，后续所有依赖都走腾讯镜像站
COPY maven-settings.xml /root/.m2/settings.xml
COPY pom.xml .
RUN mvn -B -q -Dmaven.artifact.threads=1 dependency:go-offline
COPY src ./src
RUN mvn -B -q -DskipTests package


# 阶段 2：只保留运行时
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=builder /build/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]

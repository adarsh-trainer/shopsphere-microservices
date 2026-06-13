FROM maven:3.9.5-eclipse-temurin-17-alpine AS builder
WORKDIR /workspace
COPY pom.xml .
COPY api-gateway api-gateway
COPY user-service user-service
COPY product-service product-service
COPY order-service order-service
COPY payment-service payment-service
COPY notification-service notification-service
COPY cart-service cart-service
RUN mvn -pl notification-service -am clean package -DskipTests

FROM eclipse-temurin:17-jre-alpine
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring
WORKDIR /app
COPY --from=builder /workspace/notification-service/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-XX:+UseContainerSupport", "-XX:MaxRAMPercentage=75.0", "-jar", "app.jar"]

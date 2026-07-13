FROM maven:3.9-eclipse-temurin-17-alpine
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn package -DskipTests -q
CMD ["java", "-jar", "target/funcionarios-1.0.jar"]

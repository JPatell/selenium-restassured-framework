FROM maven:3.9.6-eclipse-temurin-17 AS base
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline -B
COPY src ./src
ENV MAVEN_OPTS="-Xmx1024m"
CMD ["mvn", "test", "-Denv=ci", "-Dheadless=true"]

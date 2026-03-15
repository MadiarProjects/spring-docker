#Базовый образ;чтоб запустить: docker build -t spring-docker-image .
FROM amazoncorretto:17-alpine-jdk
COPY target/spring-docker-0.0.1-SNAPSHOT.jar /app.jar
ENTRYPOINT ["java","-jar","app.jar"]
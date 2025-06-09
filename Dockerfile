FROM eclipse-temurin:23-jdk
WORKDIR /app
COPY ./target/QuantumKeys2425-0.6.jar /app
CMD [ "java", "-jar", "/app/QuantumKeys2425-0.6.jar" ]
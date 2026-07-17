FROM maven:3.9.16 AS Builder

WORKDIR /app

COPY . /app

CMD ["mvn", "clean", "install"]

FROM eclipse-temurin:17-alpine

WORKDIR /webApp

COPY --from=Builder /app/target/ /webApp/

EXPOSE 8080

CMD ["java", "-jar", "/webApp/Student-1.0.jar"]
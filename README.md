# Student-WebFlux

Extremely simple REST API to try out **Reactive Programming** with **Spring WebFlux**.

## Endpoints

- GET : /students (Shows all active users)
- POST : /students/new (Requires a valid body. Allows creation of a new student)

## Quick start (recommended): Docker

If you have Docker installed, this is the fastest way to build and run the project.

### 1) Build the Docker image

```bash
docker build -t student-webflux .
```

### 2) Run the container

```bash
docker run --rm -p 8080:8080 --name student-webflux student-webflux
```

The API should now be available at:

- http://localhost:8080

A Swagger OpenAPI is inclued as well with the available endpoints at:

- http://localhost:8080/swagger-ui/index.html

### 3) Stop the container

If running in foreground, press `Ctrl + C`.

If running detached (`-d`), stop with:

```bash
docker stop student-webflux
```

---

## Local build and run (without Docker)

### Prerequisites

- Java 17+ (or the version required by the project)
- Maven 3.8+

### Build

```bash
./mvnw clean package
```

If Maven Wrapper is not available:

```bash
mvn clean package
```

### Run

```bash
./mvnw spring-boot:run
```

or:

```bash
java -jar target/*.jar
```

---

## Notes

- Default Spring Boot port is usually `8080`.
- If the port is already in use, change it with `application.properties` or environment variables.

# Spring Boot Application Monitoring API

A single Spring Boot application that runs on embedded Apache Tomcat and exposes
only two monitoring endpoints through Spring Boot Actuator: health and info.

## Technology stack

- Java 21
- Gradle
- Spring Boot 3.5.3
- Spring Cloud 2025.0.0
- Embedded Apache Tomcat
- Spring Boot Actuator
- SpringDoc OpenAPI / Swagger UI

## Available endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/actuator/health` | Checks application health. `status: UP` indicates the application is running normally. |
| GET | `/actuator/info` | Returns application name, description, version, and purpose. |

User and product demo APIs have been removed. Metrics endpoints are not exposed
or documented.

## Run on Windows

1. Open the project folder in IntelliJ IDEA as a Gradle project.
2. Set the project JDK to Java 21.
3. Open the IntelliJ terminal in the project root.
4. If the Gradle wrapper is not present, run:

   ```powershell
   gradle wrapper
   ```

5. Start the application:

   ```powershell
   .\gradlew.bat bootRun
   ```

## URLs

- Swagger UI: http://localhost:8080/swagger-ui/index.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs
- Health: http://localhost:8080/actuator/health
- Info: http://localhost:8080/actuator/info

## Swagger documentation

The Swagger page contains a project-level description and documents both
Actuator endpoints under the **Application Monitoring** tag. The OpenAPI
configuration documents these routes; Spring Boot Actuator handles the
actual HTTP requests.

## Notes

- No Eureka Server, API Gateway, or separate microservices are configured.
- Health details are shown only when the request is authorized, according to
  `management.endpoint.health.show-details=when_authorized`.
- Actuator is a Spring Boot feature. Spring Cloud core is included in the
  dependencies, but no separate Spring Cloud service is configured.

package com.example.monitoring;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
        info = @Info(
                title = "Spring Boot Application Monitoring API",
                version = "1.0.0",
                description = """
                        ## About this API
                        This is a lightweight application-monitoring API. It runs as one
                        Spring Boot application on embedded Apache Tomcat and uses Spring
                        Boot Actuator to expose basic operational information.

                        ## Available endpoints

                        **GET /actuator/health — Health check**
                        Checks whether the application is running and healthy. A response
                        with `status: UP` means the application is operating normally.
                        Detailed component information is controlled by the application's
                        health-detail access setting.

                        **GET /actuator/info — Application information**
                        Returns metadata configured for this application, including its
                        name, description, version, and purpose.

                        ## Technology
                        Java 21, Gradle, Spring Boot, Spring Cloud core, embedded Tomcat,
                        Spring Boot Actuator, and SpringDoc OpenAPI (Swagger UI).

                        ## Scope
                        This is a single application. It does not use Eureka, a separate
                        API Gateway, user/product demo APIs, or metrics endpoints.
                        """
        )
)
public class MonitoringApplication {

    public static void main(String[] args) {
        SpringApplication.run(MonitoringApplication.class, args);
    }
}

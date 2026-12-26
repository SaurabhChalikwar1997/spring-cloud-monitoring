package com.example.monitoring.config;

import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.oas.models.Paths;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.responses.ApiResponse;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Documents the Actuator health and info routes in the same Swagger page.
 * Spring Boot Actuator handles the actual HTTP requests.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenApiCustomizer actuatorEndpointsInSwagger() {
        return openApi -> {
            Paths paths = openApi.getPaths();
            if (paths == null) {
                paths = new Paths();
                openApi.setPaths(paths);
            }

            paths.addPathItem("/actuator/health", new PathItem().get(
                    actuatorOperation(
                            "Health check",
                            "Checks the application's health. A status of UP means the application is running normally. Detailed component health is controlled by the configured access setting."
                    )));

            paths.addPathItem("/actuator/info", new PathItem().get(
                    actuatorOperation(
                            "Application information",
                            "Returns application metadata configured in application.properties, including the application name, description, version, and purpose."
                    )));
        };
    }

    private Operation actuatorOperation(String summary, String description) {
        return new Operation()
                .summary(summary)
                .description(description)
                .addTagsItem("Application Monitoring")
                .responses(new io.swagger.v3.oas.models.responses.ApiResponses()
                        .addApiResponse("200", new ApiResponse()
                                .description("Successful response")
                                .content(new Content().addMediaType("application/json",
                                        new MediaType().schema(
                                                new Schema<>().type("object"))))));
    }
}

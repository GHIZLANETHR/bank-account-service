
package org.ghizlane.accountservice.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Bank Account Microservice API",
                version = "1.0",
                description = "API REST de gestion des comptes bancaires"
        )
)
public class OpenApiConfig {
}

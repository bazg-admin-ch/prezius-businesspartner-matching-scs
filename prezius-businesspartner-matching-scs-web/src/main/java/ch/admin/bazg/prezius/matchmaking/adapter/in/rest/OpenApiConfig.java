package ch.admin.bazg.prezius.matchmaking.adapter.in.rest;

import ch.admin.bazg.prezius.matchmaking.PreziusMatchmakingApplication;
import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@OpenAPIDefinition(
        info = @Info(
                title = "Business Partner Matching Service API",
                description = "REST API for BusinessPartner Matching Service",
                contact = @Contact(
                        email = "marscha@bazg.admin.ch",
                        name = "Marscha",
                        url = "https://confluence.example.com/x/h66LE"
                )
        ),
        externalDocs = @ExternalDocumentation(url = "https://confluence.example.com/x/JuP6Dw"),
        security = {@SecurityRequirement(name = "OIDC")}
)
@Configuration
class OpenApiConfig {

    @Bean
    GroupedOpenApi testApi() {
        return GroupedOpenApi.builder()
                             .group("Test API")
                             .pathsToMatch("/test-api/**")
                             .packagesToScan(PreziusMatchmakingApplication.class.getPackageName())
                             .build();
    }

    @Bean
    GroupedOpenApi devOpsApi() {
        return GroupedOpenApi.builder()
                             .group("DevOps API")
                             .pathsToMatch("/devops-api/**")
                             .packagesToScan(this.getClass().getPackageName())
                             .build();
    }

    @Bean
    GroupedOpenApi publicApi() {
        return GroupedOpenApi.builder()
                             .group("Public API")
                             .pathsToMatch("/public-api/**")
                             .packagesToScan(PreziusMatchmakingApplication.class.getPackageName())
                             .build();
    }

    @Bean
    GroupedOpenApi uiApi() {
        return GroupedOpenApi.builder()
                             .group("UI API")
                             .pathsToMatch("/ui-api/**")
                             .packagesToScan(PreziusMatchmakingApplication.class.getPackageName())
                             .build();
    }

}

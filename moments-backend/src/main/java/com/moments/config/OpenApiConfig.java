package com.moments.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI momentsOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Moments API")
                        .description("API documentation for Moments travel platform")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Chamika")
                                .email("dmforceeg@gmail.com"))
                )
                .externalDocs(new ExternalDocumentation()
                        .description("Moments Documentation"));
    }
}
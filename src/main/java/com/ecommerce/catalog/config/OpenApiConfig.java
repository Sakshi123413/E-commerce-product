package com.ecommerce.catalog.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI productCatalogOpenAPI() {
        return new OpenAPI()
                .info(new Info().title("E-Commerce Product Catalog API")
                        .description("REST API for simple e-commerce product and category management")
                        .version("v1.0.0")
                        .contact(new Contact().name("Backend Developer").email("developer@example.com"))
                        .license(new License().name("Apache 2.0").url("http://springdoc.org")));
    }
}

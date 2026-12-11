package com.accenture.test.franchise.Infrastructure.Config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI franchiseOpenAPI() {
        return new OpenAPI()
                .info(
                        new Info()
                        .title("Franchise API")
                        .description("API con WebFlux para la gestion de franquicias, sucursales y productos")
                        .version("v1")
                );
    }
}

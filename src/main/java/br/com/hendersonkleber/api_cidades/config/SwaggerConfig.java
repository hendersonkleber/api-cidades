package br.com.hendersonkleber.api_cidades.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    OpenAPI createOpenAPI() {
        var information = new Info()
                .title("API de cidades")
                .version("V1")
                .description("API de cidades e paises")
                .license(new License().name("Apache 2.0"));

        return new OpenAPI().info(information);
    }
}

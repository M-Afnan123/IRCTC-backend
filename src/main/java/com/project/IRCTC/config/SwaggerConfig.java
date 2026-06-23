package com.project.IRCTC.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenApi(){
        return new OpenAPI()
                .info(new Info()
                        .title("IRCTC Train API")
                        .version("1.0")
                        .description("Train Management System API's")
                        .contact(new Contact()
                                .name("Afnan")
                                .email("mohammedafnan557@gmail.com"))
                );

    }
}

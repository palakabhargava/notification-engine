package com.notification.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI notificationAPI() {

        return new OpenAPI()

                .info(new Info()

                        .title("Notification Engine")

                        .version("1.0")

                        .description(
                                "Portable enterprise notification service that can be integrated into any application.")

                        .contact(new Contact()

                                .name("Palaka Bhargava")

                                .email("palakabhargava34@gmail.com"))

                        .license(new License()

                                .name("MIT License")));
    }
}
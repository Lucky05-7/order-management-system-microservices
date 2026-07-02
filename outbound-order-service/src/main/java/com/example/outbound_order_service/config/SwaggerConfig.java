package com.example.outbound_order_service.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI outboundApi() {

        return new OpenAPI()
                .info(new Info()
                        .title("Outbound Order Service API")
                        .description("REST APIs for Outbound Order Management")
                        .version("1.0"));

    }

}
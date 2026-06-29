package com.paves.rms.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI rmsOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("RMS Agentic AI - Resource Management System API")
                        .description("Backend API for Resource Management System. Powers AI agents for resource recommendation, bench optimization, utilization analysis, and demand fulfillment.")
                        .version("1.0.0"));
    }
}

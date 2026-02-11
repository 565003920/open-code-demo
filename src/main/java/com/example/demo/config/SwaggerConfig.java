package com.example.demo.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class SwaggerConfig {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    @Bean
    public OpenAPI customOpenAPI() {
        SecurityScheme securityScheme = new SecurityScheme()
                .name(SECURITY_SCHEME_NAME)
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT")
                .description("Please enter JWT Token. Format: Bearer {token}");

        SecurityRequirement securityRequirement = new SecurityRequirement()
                .addList(SECURITY_SCHEME_NAME);

        String description = "Complete Spring Boot project with MySQL, Redis, MyBatis Plus, Druid integration.\n\n" +
                "## Authentication\n" +
                "This project uses JWT (JSON Web Token) for user authentication.\n\n" +
                "### How to use JWT Token:\n" +
                "1. Login using /api/auth/login to get Token\n" +
                "2. Click the Authorize button (lock icon) at the top right\n" +
                "3. Enter JWT Token with format: Bearer {your_token}\n" +
                "4. Click Authorize to save the Token\n" +
                "5. All API requests will automatically include this Token\n\n" +
                "### Test Accounts:\n" +
                "- admin / admin123 (role: ADMIN)\n" +
                "- user1 / user123 (role: USER)\n" +
                "- user2 / user123 (role: USER)\n" +
                "- test / user123 (role: USER)";

        return new OpenAPI()
                .components(new Components()
                        .addSecuritySchemes(SECURITY_SCHEME_NAME, securityScheme))
                .addSecurityItem(securityRequirement)
                .info(new Info()
                        .title("Spring Boot MySQL & Redis Demo API Documentation")
                        .version("1.0.0")
                        .description(description)
                        .contact(new Contact()
                                .name("Development Team")
                                .url("https://github.com/your-repo")
                                .email("your-email@example.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("http://www.apache.org/licenses/LICENSE-2.0.html"))
                        .termsOfService("http://localhost:8082"))
                .servers(Arrays.asList(
                        new Server()
                                .url("http://localhost:8082")
                                .description("Local Development Environment"),
                        new Server()
                                .url("http://api.example.com")
                                .description("Production Environment")
                ));
    }
}

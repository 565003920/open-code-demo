package com.example.demo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Spring Boot MySQL & Redis Demo API文档")
                        .version("1.0.0")
                        .description("这是一个完整的Spring Boot项目，演示了MySQL、Redis、MyBatis Plus、Druid等技术的集成使用")
                        .contact(new Contact()
                                .name("开发团队")
                                .url("https://github.com/your-repo")
                                .email("your-email@example.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("http://www.apache.org/licenses/LICENSE-2.0.html"))
                        .termsOfService("http://localhost:8082"))
                .servers(java.util.Arrays.asList(
                        new Server()
                                .url("http://localhost:8082")
                                .description("本地开发环境"),
                        new Server()
                                .url("http://api.example.com")
                                .description("生产环境")
                ));
    }
}
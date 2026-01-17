package com.demo.demoservicecore;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EntityScan(basePackages = "com.demo.demoservicecore.command.entity")
@EnableJpaRepositories(basePackages = "com.demo.demoservicecore.command.dao")
@EnableAsync
@OpenAPIDefinition(
        info = @Info(
                title = "Demo Service Open API",

                version = "1.0.0",
                description = "Demo Service APIs"
        ),
        servers = @Server(
                url = "${openapi.server.url}"
        )
)
public class DemoServiceCoreApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoServiceCoreApplication.class, args);
    }

}

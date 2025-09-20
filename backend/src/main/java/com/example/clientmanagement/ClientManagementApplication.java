package com.example.clientmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(title = "Client Management API", version = "1.0", description = "API para gestão de clientes"))
public class ClientManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(ClientManagementApplication.class, args);
    }
}

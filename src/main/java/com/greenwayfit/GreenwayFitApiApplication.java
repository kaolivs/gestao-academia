package com.greenwayfit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(info = @Info(title = "Greenway Fit API", version = "v1", description = "API REST de gestão de academia – Greenway Fit"))
@SpringBootApplication
public class GreenwayFitApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(GreenwayFitApiApplication.class, args);
    }
}

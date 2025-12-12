package com.jobway.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal da aplicação Jobway Backend.
 * Esta aplicação demonstra a conexão com um banco de dados H2
 * usando Spring Boot, JPA/Hibernate e Java 17.
 */
@SpringBootApplication
public class JobwayBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(JobwayBackendApplication.class, args);
    }
}

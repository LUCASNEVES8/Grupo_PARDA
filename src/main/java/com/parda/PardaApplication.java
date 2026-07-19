package com.parda;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PardaApplication {

    public static void main(String[] args) {
        // Carrega o .env e injeta nas propriedades do sistema de forma limpa
        Dotenv dotenv = Dotenv.configure()
                .ignoreIfMissing()
                .load();
                
        dotenv.entries().forEach(entry -> 
            System.setProperty(entry.getKey(), entry.getValue())
        );

        SpringApplication.run(PardaApplication.class, args);
    }
}
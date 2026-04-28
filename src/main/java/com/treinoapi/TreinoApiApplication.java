package com.treinoapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TreinoApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(TreinoApiApplication.class, args);

        System.out.println("\n==========================================");
        System.out.println("  TREINO API - RODANDO COM SUCESSO!");
        System.out.println("==========================================");
        System.out.println("  Acesse: http://localhost:8080/api/treinos");
        System.out.println("==========================================\n");
    }
}

package com.example.client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Application de service client.
 * 
 * @author Halmaoui Abdellah
 */
@SpringBootApplication
public class ServiceClientApplication {
    /**
     * Point d'entrée de l'application Service Client.
     * 
     * @param args arguments de la ligne de commande
     */
    public static void main(String[] args) {
        SpringApplication.run(ServiceClientApplication.class, args);
    }
}

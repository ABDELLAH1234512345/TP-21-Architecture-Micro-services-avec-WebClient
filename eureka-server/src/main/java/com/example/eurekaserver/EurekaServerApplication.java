package com.example.eurekaserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Serveur Eureka pour la découverte de services.
 * 
 * @author Halmaoui Abdellah
 */
@EnableEurekaServer
@SpringBootApplication
public class EurekaServerApplication {
    /**
     * Point d'entrée de l'application Eureka Server.
     * 
     * @param args arguments de la ligne de commande
     */
    public static void main(String[] args) {
        SpringApplication.run(EurekaServerApplication.class, args);
    }
}

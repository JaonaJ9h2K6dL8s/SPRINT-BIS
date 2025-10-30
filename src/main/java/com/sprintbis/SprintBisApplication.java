package com.sprintbis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

/**
 * Classe principale de l'application Sprint BIS
 * Gère les annotations et prévient les erreurs 404
 */
@SpringBootApplication
@EnableAspectJAutoProxy
public class SprintBisApplication {

    public static void main(String[] args) {
        SpringApplication.run(SprintBisApplication.class, args);
        System.out.println("🚀 Sprint BIS Application démarrée avec succès !");
        System.out.println("📋 Fonctionnalités : Gestion des annotations et prévention des erreurs 404");
    }
}
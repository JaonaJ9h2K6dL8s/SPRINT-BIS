package com.sprintbis.controller;

import com.sprintbis.annotation.ValidatedController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

/**
 * Contrôleur d'accueil pour la racine de l'application
 * Fournit des informations sur l'API et les endpoints disponibles
 */
@RestController
@RequestMapping("/api")
@ValidatedController
public class HomeController {

    /**
     * Page d'accueil de l'application Sprint BIS
     * Accessible à http://localhost:8080/api/home
     */
    @GetMapping("/home")
    public ResponseEntity<Map<String, Object>> home() {
        Map<String, Object> response = new HashMap<>();
        
        response.put("application", "Sprint BIS - Système de gestion des annotations");
        response.put("version", "1.0.0");
        response.put("description", "Application Spring Boot avec gestion des annotations de classe et prévention des erreurs 404");
        response.put("status", "✅ Opérationnel");
        
        // Informations sur l'API
        Map<String, Object> apiInfo = new HashMap<>();
        apiInfo.put("baseUrl", "/api");
        apiInfo.put("documentation", "Endpoints disponibles ci-dessous");
        
        // Liste des endpoints disponibles
        Map<String, Object> endpoints = new HashMap<>();
        
        // Endpoints système
        Map<String, String> systemEndpoints = new HashMap<>();
        systemEndpoints.put("GET /api/system/info", "Informations système et fonctionnalités");
        systemEndpoints.put("GET /api/system/controllers", "Liste des contrôleurs validés/invalides");
        systemEndpoints.put("GET /api/system/health", "Vérification de l'état de l'application");
        
        // Endpoints utilisateurs
        Map<String, String> userEndpoints = new HashMap<>();
        userEndpoints.put("GET /api/users", "Liste tous les utilisateurs");
        userEndpoints.put("GET /api/users/{id}", "Récupère un utilisateur par ID");
        userEndpoints.put("POST /api/users", "Crée un nouvel utilisateur");
        userEndpoints.put("PUT /api/users/{id}", "Met à jour un utilisateur");
        userEndpoints.put("DELETE /api/users/{id}", "Supprime un utilisateur");
        
        endpoints.put("système", systemEndpoints);
        endpoints.put("utilisateurs", userEndpoints);
        
        apiInfo.put("endpoints", endpoints);
        response.put("api", apiInfo);
        
        // Fonctionnalités principales
        response.put("fonctionnalités", Arrays.asList(
            "🏷️ Système d'annotations personnalisées (@ValidatedController)",
            "🔍 Validation automatique des contrôleurs via AOP",
            "🚫 Gestion personnalisée des erreurs 404",
            "✅ Validation des données avec annotations Jakarta",
            "📊 Monitoring et inspection des contrôleurs",
            "🧪 Tests unitaires complets"
        ));
        
        // Liens rapides
        Map<String, String> quickLinks = new HashMap<>();
        quickLinks.put("API Info", "http://localhost:8080/api/system/info");
        quickLinks.put("Utilisateurs", "http://localhost:8080/api/users");
        quickLinks.put("Contrôleurs", "http://localhost:8080/api/system/controllers");
        quickLinks.put("Santé", "http://localhost:8080/api/system/health");
        
        response.put("liens_rapides", quickLinks);
        
        response.put("message", "🚀 Bienvenue dans Sprint BIS ! Utilisez les endpoints /api/* pour accéder aux fonctionnalités.");
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Redirection vers la documentation de l'API
     */
    @GetMapping("/docs")
    public ResponseEntity<Map<String, Object>> docs() {
        Map<String, Object> response = new HashMap<>();
        response.put("documentation", "Sprint BIS API Documentation");
        response.put("redirect", "Utilisez /api/system/info pour plus d'informations");
        response.put("endpoints_principaux", Arrays.asList(
            "/api/system/info - Informations système",
            "/api/users - Gestion des utilisateurs",
            "/api/system/controllers - État des contrôleurs"
        ));
        return ResponseEntity.ok(response);
    }
}
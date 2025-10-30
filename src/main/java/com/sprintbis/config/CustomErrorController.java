package com.sprintbis.config;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

/**
 * Contrôleur d'erreur personnalisé pour gérer les erreurs 404 et rediriger vers l'API
 */
@Controller
public class CustomErrorController implements ErrorController {

    /**
     * Gère toutes les erreurs et fournit une réponse appropriée
     */
    @RequestMapping("/error")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> handleError(HttpServletRequest request) {
        Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
        
        Map<String, Object> response = new HashMap<>();
        
        if (status != null) {
            int statusCode = Integer.parseInt(status.toString());
            
            if (statusCode == HttpStatus.NOT_FOUND.value()) {
                // Pour les erreurs 404, fournir des informations sur l'API
                response.put("status", "404 - Ressource non trouvée");
                response.put("message", "🚀 Bienvenue dans Sprint BIS !");
                response.put("description", "La ressource demandée n'existe pas. L'API Sprint BIS est accessible via le contexte /api");
                response.put("api_url", "http://localhost:8080/api/");
                
                Map<String, String> endpoints = new HashMap<>();
                endpoints.put("Page d'accueil API", "http://localhost:8080/api/");
                endpoints.put("Informations système", "http://localhost:8080/api/system/info");
                endpoints.put("Utilisateurs", "http://localhost:8080/api/users");
                endpoints.put("Contrôleurs", "http://localhost:8080/api/system/controllers");
                
                response.put("endpoints_disponibles", endpoints);
                response.put("note", "Utilisez les URLs ci-dessus pour accéder aux fonctionnalités de l'application");
                
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        }
        
        // Pour les autres erreurs
        response.put("status", "Erreur");
        response.put("message", "Une erreur s'est produite");
        response.put("api_url", "http://localhost:8080/api/");
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
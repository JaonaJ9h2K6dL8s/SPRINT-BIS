package com.sprintbis.controller;

import com.sprintbis.annotation.ValidatedController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Contrôleur système pour afficher les informations sur les annotations
 * et l'état du système Sprint BIS
 */
@RestController
@RequestMapping("/api/system")
@ValidatedController(
    description = "Contrôleur système pour la gestion des annotations", 
    version = "2.0",
    active = true
)
public class SystemController {

    @Autowired
    private ApplicationContext applicationContext;

    /**
     * Affiche les informations générales du système Sprint BIS
     */
    @GetMapping("/info")
    public ResponseEntity<Map<String, Object>> getSystemInfo() {
        Map<String, Object> info = new HashMap<>();
        info.put("application", "Sprint BIS Project");
        info.put("version", "2.0");
        info.put("description", "Système de gestion des annotations avec prévention des erreurs 404");
        info.put("features", new String[]{
            "Validation automatique des annotations @ValidatedController",
            "Gestion personnalisée des erreurs 404",
            "Système AOP pour l'interception des contrôleurs",
            "Validation des données avec annotations Bean Validation"
        });
        return ResponseEntity.ok(info);
    }

    /**
     * Liste tous les contrôleurs validés dans l'application
     */
    @GetMapping("/controllers")
    public ResponseEntity<Map<String, Object>> getValidatedControllers() {
        Map<String, Object> result = new HashMap<>();
        
        // Récupérer tous les beans RestController
        Map<String, Object> controllers = applicationContext.getBeansWithAnnotation(RestController.class);
        
        Map<String, Object> validatedControllers = controllers.entrySet().stream()
            .filter(entry -> entry.getValue().getClass().isAnnotationPresent(ValidatedController.class))
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                entry -> {
                    ValidatedController annotation = entry.getValue().getClass()
                        .getAnnotation(ValidatedController.class);
                    Map<String, Object> controllerInfo = new HashMap<>();
                    controllerInfo.put("description", annotation.description());
                    controllerInfo.put("version", annotation.version());
                    controllerInfo.put("active", annotation.active());
                    controllerInfo.put("className", entry.getValue().getClass().getSimpleName());
                    return controllerInfo;
                }
            ));

        Map<String, Object> invalidControllers = controllers.entrySet().stream()
            .filter(entry -> !entry.getValue().getClass().isAnnotationPresent(ValidatedController.class))
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                entry -> {
                    Map<String, Object> controllerInfo = new HashMap<>();
                    controllerInfo.put("status", "INVALID - Pas d'annotation @ValidatedController");
                    controllerInfo.put("className", entry.getValue().getClass().getSimpleName());
                    return controllerInfo;
                }
            ));

        result.put("validatedControllers", validatedControllers);
        result.put("invalidControllers", invalidControllers);
        result.put("totalControllers", controllers.size());
        result.put("validCount", validatedControllers.size());
        result.put("invalidCount", invalidControllers.size());
        
        return ResponseEntity.ok(result);
    }

    /**
     * Endpoint de test pour vérifier le bon fonctionnement
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        Map<String, String> health = new HashMap<>();
        health.put("status", "UP");
        health.put("message", "Sprint BIS système opérationnel");
        health.put("annotationValidation", "ACTIVE");
        return ResponseEntity.ok(health);
    }
}
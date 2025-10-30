package com.sprintbis.controller;

import com.sprintbis.annotation.ValidatedController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * Contrôleur pour gérer la racine du contexte API
 */
@RestController
@RequestMapping("/api")
@ValidatedController(
    description = "Contrôleur racine de l'API Sprint BIS", 
    version = "1.0",
    active = true
)
public class ApiRootController {

    /**
     * Endpoint racine du contexte API
     * Accessible à http://localhost:8080/api/ et http://localhost:8080/api
     */
    @GetMapping({"", "/"})
    public ResponseEntity<Map<String, Object>> apiRoot() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Bienvenue sur l'API Sprint BIS");
        response.put("version", "1.0.0");
        response.put("status", "active");
        response.put("endpoints", Map.of(
            "home", "/api/home",
            "system", "/api/system/info",
            "users", "/api/users",
            "annotations", "/api/annotations"
        ));
        
        return ResponseEntity.ok(response);
    }
}
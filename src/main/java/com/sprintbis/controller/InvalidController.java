package com.sprintbis.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Contrôleur SANS annotation @ValidatedController
 * Ce contrôleur déclenchera une erreur 404 personnalisée
 * car il n'est pas correctement annoté selon les règles du Sprint BIS
 */
@RestController
@RequestMapping("/api/invalid")
// ATTENTION : Pas d'annotation @ValidatedController ici !
public class InvalidController {

    /**
     * Cette méthode ne sera pas accessible car le contrôleur
     * n'a pas l'annotation @ValidatedController requise
     */
    @GetMapping("/test")
    public ResponseEntity<String> testEndpoint() {
        return ResponseEntity.ok("Ce endpoint ne devrait pas être accessible !");
    }
}
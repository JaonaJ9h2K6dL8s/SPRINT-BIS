package com.sprintbis.aspect;

import com.sprintbis.annotation.ValidatedController;
import com.sprintbis.exception.InvalidControllerException;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * Aspect pour valider les annotations des contrôleurs
 * Intercepte les appels et vérifie la présence de @ValidatedController
 */
@Aspect
@Component
@Slf4j
public class ControllerValidationAspect {

    /**
     * Intercepte tous les appels aux méthodes des contrôleurs
     * et vérifie la présence de l'annotation @ValidatedController
     */
    @Around("@within(org.springframework.web.bind.annotation.RestController)")
    public Object validateController(ProceedingJoinPoint joinPoint) throws Throwable {
        
        Class<?> controllerClass = joinPoint.getTarget().getClass();
        String controllerName = controllerClass.getSimpleName();
        
        log.debug("🔍 Validation du contrôleur : {}", controllerName);
        
        // Vérifier si le contrôleur a l'annotation @ValidatedController
        ValidatedController annotation = controllerClass.getAnnotation(ValidatedController.class);
        
        if (annotation == null) {
            log.error("❌ Contrôleur non validé détecté : {}", controllerName);
            throw new InvalidControllerException(
                "Le contrôleur '" + controllerName + "' n'est pas correctement annoté avec @ValidatedController. " +
                "Toutes les classes contrôleur doivent être annotées pour être accessibles."
            );
        }
        
        // Vérifier si le contrôleur est actif
        if (!annotation.active()) {
            log.warn("⚠️ Contrôleur inactif : {}", controllerName);
            throw new InvalidControllerException(
                "Le contrôleur '" + controllerName + "' est marqué comme inactif."
            );
        }
        
        log.info("✅ Contrôleur validé : {} (v{})", controllerName, annotation.version());
        log.debug("📝 Description : {}", annotation.description());
        
        // Continuer l'exécution si tout est valide
        return joinPoint.proceed();
    }
}
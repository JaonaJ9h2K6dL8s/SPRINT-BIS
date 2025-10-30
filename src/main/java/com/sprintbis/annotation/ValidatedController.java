package com.sprintbis.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Annotation personnalisée pour marquer les contrôleurs validés
 * Les classes sans cette annotation génèreront une erreur 404 personnalisée
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidatedController {
    
    /**
     * Description du contrôleur
     */
    String description() default "";
    
    /**
     * Version de l'API
     */
    String version() default "1.0";
    
    /**
     * Indique si le contrôleur est actif
     */
    boolean active() default true;
}
package com.sprintbis.exception;

/**
 * Exception lancée quand un contrôleur n'est pas correctement annoté
 * avec @ValidatedController ou quand il est marqué comme inactif
 */
public class InvalidControllerException extends RuntimeException {

    public InvalidControllerException(String message) {
        super(message);
    }

    public InvalidControllerException(String message, Throwable cause) {
        super(message, cause);
    }
}
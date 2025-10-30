package com.sprintbis.aspect;

import com.sprintbis.annotation.ValidatedController;
import com.sprintbis.exception.InvalidControllerException;
import org.aspectj.lang.ProceedingJoinPoint;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.bind.annotation.RestController;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires pour ControllerValidationAspect
 * Valide le système de validation des annotations
 */
@ExtendWith(MockitoExtension.class)
class ControllerValidationAspectTest {

    @InjectMocks
    private ControllerValidationAspect controllerValidationAspect;

    @Mock
    private ProceedingJoinPoint joinPoint;

    // Classe de test avec annotation ValidatedController
    @RestController
    @ValidatedController(description = "Test Controller", version = "1.0", active = true)
    static class ValidController {
        public String testMethod() {
            return "success";
        }
    }

    // Classe de test sans annotation ValidatedController
    @RestController
    static class InvalidController {
        public String testMethod() {
            return "success";
        }
    }

    // Classe de test avec annotation ValidatedController inactive
    @RestController
    @ValidatedController(description = "Inactive Controller", version = "1.0", active = false)
    static class InactiveController {
        public String testMethod() {
            return "success";
        }
    }

    @BeforeEach
    void setUp() {
        // Configuration commune pour les tests
    }

    @Test
    void validateController_WithValidAnnotation_ShouldProceed() throws Throwable {
        // Given
        ValidController validController = new ValidController();
        when(joinPoint.getTarget()).thenReturn(validController);
        when(joinPoint.proceed()).thenReturn("success");

        // When
        Object result = controllerValidationAspect.validateController(joinPoint);

        // Then
        assertEquals("success", result);
    }

    @Test
    void validateController_WithoutAnnotation_ShouldThrowException() {
        // Given
        InvalidController invalidController = new InvalidController();
        when(joinPoint.getTarget()).thenReturn(invalidController);

        // When & Then
        InvalidControllerException exception = assertThrows(
            InvalidControllerException.class,
            () -> controllerValidationAspect.validateController(joinPoint)
        );

        assertTrue(exception.getMessage().contains("n'est pas correctement annoté"));
        assertTrue(exception.getMessage().contains("InvalidController"));
    }

    @Test
    void validateController_WithInactiveAnnotation_ShouldThrowException() {
        // Given
        InactiveController inactiveController = new InactiveController();
        when(joinPoint.getTarget()).thenReturn(inactiveController);

        // When & Then
        InvalidControllerException exception = assertThrows(
            InvalidControllerException.class,
            () -> controllerValidationAspect.validateController(joinPoint)
        );

        assertTrue(exception.getMessage().contains("est marqué comme inactif"));
        assertTrue(exception.getMessage().contains("InactiveController"));
    }

    @Test
    void validateController_AnnotationProperties_ShouldBeCorrect() {
        // Given
        ValidController validController = new ValidController();
        ValidatedController annotation = validController.getClass().getAnnotation(ValidatedController.class);

        // Then
        assertNotNull(annotation);
        assertEquals("Test Controller", annotation.description());
        assertEquals("1.0", annotation.version());
        assertTrue(annotation.active());
    }
}
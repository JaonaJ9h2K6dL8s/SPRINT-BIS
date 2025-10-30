# 🚀 Sprint BIS Project

## 📋 Description

Le **Sprint BIS Project** est une application Spring Boot qui implémente un système avancé de gestion des annotations avec prévention des erreurs 404. Ce projet démontre l'utilisation des annotations personnalisées, de la programmation orientée aspect (AOP), et de la gestion d'erreurs personnalisées.

## ✨ Fonctionnalités Principales

### 🔧 Système d'Annotations
- **@ValidatedController** : Annotation personnalisée obligatoire pour tous les contrôleurs
- **Validation automatique** : Vérification AOP de la présence des annotations
- **Gestion des contrôleurs inactifs** : Support pour désactiver temporairement des contrôleurs

### 🛡️ Gestion des Erreurs 404
- **Erreurs personnalisées** : Messages d'erreur détaillés pour les contrôleurs non annotés
- **Réponses structurées** : Format JSON standardisé pour toutes les erreurs
- **Logging avancé** : Traçabilité complète des erreurs et validations

### 🎯 API REST Complète
- **CRUD Utilisateurs** : Gestion complète des utilisateurs avec validation
- **Endpoints système** : Informations sur l'état des annotations
- **Validation des données** : Bean Validation avec messages personnalisés

## 🏗️ Architecture

```
src/
├── main/java/com/sprintbis/
│   ├── SprintBisApplication.java          # Classe principale
│   ├── annotation/
│   │   └── ValidatedController.java       # Annotation personnalisée
│   ├── aspect/
│   │   └── ControllerValidationAspect.java # Aspect AOP pour validation
│   ├── controller/
│   │   ├── UserController.java            # Contrôleur validé (exemple)
│   │   ├── InvalidController.java         # Contrôleur non validé (démo)
│   │   └── SystemController.java          # Contrôleur système
│   ├── exception/
│   │   ├── InvalidControllerException.java # Exception personnalisée
│   │   └── GlobalExceptionHandler.java    # Gestionnaire global d'erreurs
│   ├── model/
│   │   └── User.java                      # Modèle avec annotations de validation
│   └── service/
│       └── UserService.java              # Service métier
└── test/java/com/sprintbis/              # Tests unitaires
```

## 🚀 Démarrage Rapide

### Prérequis
- Java 17+
- Maven 3.6+

### Installation et Lancement

1. **Cloner le projet** (si applicable)
2. **Compiler le projet** :
   ```bash
   mvn clean compile
   ```

3. **Lancer l'application** :
   ```bash
   mvn spring-boot:run
   ```

4. **Accéder à l'application** :
   - URL de base : `http://localhost:8080/api`

## 📚 Endpoints Disponibles

### 👥 Gestion des Utilisateurs (Contrôleur Validé)
- `GET /api/users` - Liste tous les utilisateurs
- `GET /api/users/{id}` - Récupère un utilisateur par ID
- `POST /api/users` - Crée un nouvel utilisateur
- `PUT /api/users/{id}` - Met à jour un utilisateur
- `DELETE /api/users/{id}` - Supprime un utilisateur

### 🔧 Système et Monitoring
- `GET /api/system/info` - Informations sur l'application
- `GET /api/system/controllers` - Liste des contrôleurs validés/invalides
- `GET /api/system/health` - État de santé du système

### ❌ Endpoints de Démonstration d'Erreur
- `GET /api/invalid/test` - **Génère une erreur 404** (contrôleur non annoté)

## 🧪 Tests

### Lancer les tests
```bash
mvn test
```

### Couverture des tests
- Tests unitaires pour les contrôleurs
- Tests de validation des aspects AOP
- Tests de gestion d'erreurs

## 🔍 Démonstration du Système d'Annotations

### ✅ Contrôleur Valide
```java
@RestController
@RequestMapping("/users")
@ValidatedController(
    description = "Contrôleur de gestion des utilisateurs", 
    version = "2.0",
    active = true
)
public class UserController {
    // Ce contrôleur fonctionne normalement
}
```

### ❌ Contrôleur Invalide
```java
@RestController
@RequestMapping("/invalid")
// MANQUE : @ValidatedController
public class InvalidController {
    // Ce contrôleur génère une erreur 404 personnalisée
}
```

## 📊 Exemple de Réponse d'Erreur 404

```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "Contrôleur Non Validé",
  "message": "Le contrôleur 'InvalidController' n'est pas correctement annoté avec @ValidatedController. Toutes les classes contrôleur doivent être annotées pour être accessibles.",
  "path": "/api/invalid/test",
  "sprintBis": "Système de validation des annotations actif"
}
```

## 🛠️ Configuration

### application.yml
```yaml
sprintbis:
  annotation:
    validation:
      enabled: true
      strict-mode: true
    error-handling:
      custom-404: true
      detailed-messages: true
```

## 🎯 Objectifs Pédagogiques

Ce projet démontre :
1. **Annotations personnalisées** en Java
2. **Programmation orientée aspect (AOP)** avec Spring
3. **Gestion d'erreurs personnalisées** dans Spring Boot
4. **Validation des données** avec Bean Validation
5. **Tests unitaires** avec JUnit et Mockito
6. **Architecture REST** avec Spring Boot

## 🤝 Contribution

Ce projet est conçu à des fins éducatives dans le cadre du **Sprint BIS**. Les améliorations et suggestions sont les bienvenues !

---

**Sprint BIS Project** - Démonstration avancée des annotations et gestion d'erreurs avec Spring Boot 🌟
package com.sprintbis.service;

import com.sprintbis.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Service pour la gestion des utilisateurs
 * Utilise les annotations Spring pour l'injection de dépendances
 */
@Service
public class UserService {

    private final List<User> users = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public UserService() {
        // Initialisation avec quelques utilisateurs de test
        users.add(new User(1L, "Dupont", "Jean", "jean.dupont@email.com", 30, "0123456789"));
        users.add(new User(2L, "Martin", "Marie", "marie.martin@email.com", 25, "0987654321"));
        idGenerator.set(3);
    }

    /**
     * Récupère tous les utilisateurs
     */
    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }

    /**
     * Récupère un utilisateur par ID
     */
    public User getUserById(Long id) {
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé avec l'ID : " + id));
    }

    /**
     * Crée un nouvel utilisateur
     */
    public User createUser(User user) {
        user.setId(idGenerator.getAndIncrement());
        users.add(user);
        return user;
    }

    /**
     * Met à jour un utilisateur
     */
    public User updateUser(Long id, User userDetails) {
        User user = getUserById(id);
        user.setNom(userDetails.getNom());
        user.setPrenom(userDetails.getPrenom());
        user.setEmail(userDetails.getEmail());
        user.setAge(userDetails.getAge());
        user.setTelephone(userDetails.getTelephone());
        return user;
    }

    /**
     * Supprime un utilisateur
     */
    public void deleteUser(Long id) {
        users.removeIf(user -> user.getId().equals(id));
    }
}
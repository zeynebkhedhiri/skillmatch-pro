package com.skillmatchpro.skillmatchbackend.controller;

import com.skillmatchpro.skillmatchbackend.dto.UserWithEmployeDTO;
import com.skillmatchpro.skillmatchbackend.model.Role;
import com.skillmatchpro.skillmatchbackend.model.User;
import com.skillmatchpro.skillmatchbackend.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*") // à ajuster selon ton domaine frontend
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ✅ Ajouter un utilisateur (RH seulement)
    @PostMapping
    public ResponseEntity<?> addUser(@RequestBody UserWithEmployeDTO dto, HttpServletRequest request) {
        String roleFromToken = (String) request.getAttribute("role");

        if (!"ADMIN".equalsIgnoreCase(roleFromToken)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("❌ Seul un ADMIN peut créer un utilisateur.");
        }

        try {
            User user = new User();
            user.setName(dto.getName());
            user.setEmail(dto.getEmail());
            user.setPassword(dto.getPassword());
            user.setRole(Role.valueOf(dto.getRole().toUpperCase()));

            User savedUser = userService.addUser(user, dto);

            return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    // ✅ Récupérer un utilisateur par matricule
    @GetMapping("/{matricule}")
    public ResponseEntity<?> getUserByMatricule(@PathVariable String matricule) {
        Optional<User> userOpt = userService.getUserByMatricule(matricule);
        return userOpt.<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Utilisateur non trouvé avec matricule : " + matricule));
    }


    // ✅ Connexion
    @PostMapping("/signin")
    public ResponseEntity<?> signIn(@RequestBody UserWithEmployeDTO dto) {
        Optional<User> signedInUser = userService.signIn(dto.getEmail(), dto.getPassword());

        if (signedInUser.isPresent()) {
            User foundUser = signedInUser.get();
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Authentification réussie ✅");
            response.put("user", foundUser);
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Email ou mot de passe incorrect ❌"));
        }
    }

    // Récupérer tous les utilisateurs (accessible uniquement par un ADMIN)
    @GetMapping
    public ResponseEntity<?> getAllUsers(HttpServletRequest request) {
        String roleFromToken = (String) request.getAttribute("role");

        if (!"ADMIN".equalsIgnoreCase(roleFromToken)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("❌ Seul un ADMIN peut consulter tous les utilisateurs.");
        }

        return ResponseEntity.ok(userService.getAllUsers());
    }
    // Supprimer un utilisateur par matricule (réservé aux ADMIN)
    @DeleteMapping("/{matricule}")
    public ResponseEntity<?> deleteUser(@PathVariable String matricule, HttpServletRequest request) {
        String roleFromToken = (String) request.getAttribute("role");

        if (!"ADMIN".equalsIgnoreCase(roleFromToken)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("❌ Seul un ADMIN peut supprimer un utilisateur.");
        }

        boolean deleted = userService.deleteUser(matricule);

        if (deleted) {
            return ResponseEntity.ok("✅ Utilisateur supprimé avec succès.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("❌ Utilisateur non trouvé avec matricule : " + matricule);
        }
    }
    @PutMapping("/{matricule}")
    public ResponseEntity<?> updateUser(
            @PathVariable String matricule,
            @RequestBody UserWithEmployeDTO dto,
            HttpServletRequest request) {

        String roleFromToken = (String) request.getAttribute("role");

        if (!"ADMIN".equalsIgnoreCase(roleFromToken)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("❌ Seul un ADMIN peut modifier un utilisateur.");
        }

        User updatedUser = new User();
        updatedUser.setName(dto.getName());
        updatedUser.setEmail(dto.getEmail());
        updatedUser.setRole(Role.valueOf(dto.getRole().toUpperCase()));

        Optional<User> updated = userService.updateUser(matricule, updatedUser);

        return updated
                .<ResponseEntity<?>>map(user -> ResponseEntity.ok("✅ Utilisateur mis à jour avec succès."))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("❌ Utilisateur non trouvé avec matricule : " + matricule));
    }
    @PutMapping("/{matricule}/password")
    public ResponseEntity<?> updatePassword(
            @PathVariable String matricule,
            @RequestBody Map<String, String> body,
            HttpServletRequest request) {

        String roleFromToken = (String) request.getAttribute("role");

        if (!"ADMIN".equalsIgnoreCase(roleFromToken)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("❌ Seul un ADMIN peut modifier le mot de passe.");
        }

        String newPassword = body.get("password");
        if (newPassword == null || newPassword.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("❌ Le mot de passe ne peut pas être vide.");
        }

        boolean updated = userService.updatePassword(matricule, newPassword);

        if (updated) {
            return ResponseEntity.ok("✅ Mot de passe mis à jour avec succès.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("❌ Utilisateur non trouvé avec matricule : " + matricule);
        }
    }



}

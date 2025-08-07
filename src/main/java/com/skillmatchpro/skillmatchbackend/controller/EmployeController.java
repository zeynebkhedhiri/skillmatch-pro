package com.skillmatchpro.skillmatchbackend.controller;

import com.skillmatchpro.skillmatchbackend.dto.UserWithEmployeDTO;
import com.skillmatchpro.skillmatchbackend.model.Competence;
import com.skillmatchpro.skillmatchbackend.model.Employe;
import com.skillmatchpro.skillmatchbackend.model.Formation;
import com.skillmatchpro.skillmatchbackend.model.Notification;
import com.skillmatchpro.skillmatchbackend.service.EmployeService;
import com.skillmatchpro.skillmatchbackend.service.NotificationService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employes")
public class EmployeController {

    @Autowired
    private EmployeService employeService;

    @Autowired
    private NotificationService notificationService;

    @GetMapping("/me/{matricule}")
    public ResponseEntity<?> getMyProfile(@PathVariable String matricule) {
        return employeService.getByMatricule(matricule)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(404).body("Profil employé non trouvé."));
    }

    //@PostMapping
    public ResponseEntity<?> createEmploye(@RequestBody UserWithEmployeDTO dto,
                                           HttpServletRequest request) {
        String roleFromToken = (String) request.getAttribute("role");

        if (!"ADMIN".equalsIgnoreCase(roleFromToken)) {
            return ResponseEntity.status(403).body("❌ Seul un ADMIN peut créer un employé.");
        }

        Employe employe = new Employe();
        employe.setPosteActuel(dto.getPosteActuel());
        employe.setCompetences(dto.getCompetences());
        employe.setFormations(dto.getFormations());

        Employe savedEmploye = employeService.createEmploye(employe);

        return ResponseEntity.status(201).body(savedEmploye);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmploye(@PathVariable String id,
                                           @RequestParam String role) {
        if (!"ADMIN".equalsIgnoreCase(role)) {
            return ResponseEntity.status(403).body("❌ Seul le RH (ADMIN) peut supprimer un employé.");
        }

        boolean deleted = employeService.delete(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.status(404).body("Employé non trouvé.");
        }
    }

    @PutMapping("/{matricule}/competences")
    public ResponseEntity<?> addCompetenceToEmploye(
            @PathVariable String matricule,
            @RequestBody Competence newCompetence,
            HttpServletRequest request) {

        String roleFromToken = (String) request.getAttribute("role");

        if (!"ADMIN".equalsIgnoreCase(roleFromToken)) {
            return ResponseEntity.status(403)
                    .body("❌ Seul un ADMIN peut ajouter une compétence.");
        }

        Optional<Employe> optionalEmploye = employeService.getByMatricule(matricule);

        if (optionalEmploye.isPresent()) {
            Employe employe = optionalEmploye.get();

            boolean competenceExists = employe.getCompetences().stream()
                    .anyMatch(c -> c.getNom().equalsIgnoreCase(newCompetence.getNom()));

            if (competenceExists) {
                return ResponseEntity.status(409)
                        .body("Cette compétence existe déjà pour cet employé.");
            }

            employe.getCompetences().add(newCompetence);
            employeService.update(employe.getMatricule(), employe);

            return ResponseEntity.ok("✅ Compétence ajoutée avec succès.");
        } else {
            return ResponseEntity.status(404)
                    .body("❌ Employé introuvable avec matricule : " + matricule);
        }
    }

    @PutMapping("/{matricule}/formations")
    public ResponseEntity<?> addFormationToEmploye(
            @PathVariable String matricule,
            @RequestBody Formation newFormation,
            HttpServletRequest request) {

        String roleFromToken = (String) request.getAttribute("role");

        if (!"ADMIN".equalsIgnoreCase(roleFromToken)) {
            return ResponseEntity.status(403)
                    .body("❌ Seul un ADMIN peut ajouter une formation.");
        }

        Optional<Employe> optionalEmploye = employeService.getByMatricule(matricule);

        if (optionalEmploye.isPresent()) {
            Employe employe = optionalEmploye.get();
            employe.getFormations().add(newFormation);
            employeService.update(employe.getMatricule(), employe);

            return ResponseEntity.ok("✅ Formation ajoutée avec succès.");
        } else {
            return ResponseEntity.status(404)
                    .body("❌ Employé introuvable avec matricule : " + matricule);
        }
    }

    @PutMapping("/{matricule}")
    public ResponseEntity<?> updateEmploye(
            @PathVariable String matricule,
            @RequestBody Employe updatedEmploye,
            HttpServletRequest request) {

        String roleFromToken = (String) request.getAttribute("role");

        if (!"ADMIN".equalsIgnoreCase(roleFromToken)) {
            return ResponseEntity.status(403)
                    .body("❌ Seul un ADMIN peut mettre à jour un employé.");
        }

        Optional<Employe> optional = employeService.update(matricule, updatedEmploye);

        if (optional.isPresent()) {
            return ResponseEntity.ok(optional.get());
        } else {
            return ResponseEntity.status(404).body("❌ Employé introuvable avec le matricule : " + matricule);
        }
    }

    // ✅ Nouvelle méthode pour récupérer les notifications de l'utilisateur connecté
    @GetMapping("/notifications")
    public ResponseEntity<List<Notification>> getNotificationsForCurrentUser(HttpServletRequest request) {
        String matricule = (String) request.getAttribute("userId"); // ou "matricule" selon JwtFilter
        List<Notification> notifications = notificationService.getNotificationsForEmploye(matricule);
        return ResponseEntity.ok(notifications);
    }
}

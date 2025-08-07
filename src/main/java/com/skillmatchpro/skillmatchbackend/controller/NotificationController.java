package com.skillmatchpro.skillmatchbackend.controller;

import com.skillmatchpro.skillmatchbackend.model.Notification;
import com.skillmatchpro.skillmatchbackend.service.NotificationService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    // Récupérer toutes les notifications d’un employé (récupérer matricule depuis JWT ou requête)
    @GetMapping("/me")
    public ResponseEntity<List<Notification>> getMyNotifications(HttpServletRequest request) {
        String matricule = (String) request.getAttribute("userId");
        List<Notification> notifications = notificationService.getNotificationsForEmploye(matricule);
        return ResponseEntity.ok(notifications);
    }

    // Marquer notification comme lue
    @PutMapping("/{id}/read")
    public ResponseEntity<?> markNotificationAsRead(@PathVariable String id) {
        notificationService.markAsRead(id);
        return ResponseEntity.ok("Notification marquée comme lue");
    }
}

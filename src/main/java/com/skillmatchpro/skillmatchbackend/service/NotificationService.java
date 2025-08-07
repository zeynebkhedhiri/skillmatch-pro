package com.skillmatchpro.skillmatchbackend.service;

import com.skillmatchpro.skillmatchbackend.model.Notification;
import com.skillmatchpro.skillmatchbackend.model.User;
import com.skillmatchpro.skillmatchbackend.repository.NotificationRepository;
import com.skillmatchpro.skillmatchbackend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private UserRepository userRepository;

    public void notifyAllEmployees(String message) {
        List<User> employees = userRepository.findByRole("EMPLOYE");
        for (User employe : employees) {
            Notification notification = new Notification();
            notification.setMessage(message);
            notification.setDateCreation(new Date());
            notification.setLue(false);
            notification.setMatriculeEmploye(employe.getMatricule());
            notificationRepository.save(notification);
        }
    }

    public List<Notification> getNotificationsForEmploye(String matricule) {
        return notificationRepository.findByMatriculeEmploye(matricule);
    }

    public void markAsRead(String notificationId) {
        notificationRepository.findById(notificationId).ifPresent(n -> {
            n.setLue(true);
            notificationRepository.save(n);
        });
    }


}

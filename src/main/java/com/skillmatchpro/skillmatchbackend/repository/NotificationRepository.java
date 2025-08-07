package com.skillmatchpro.skillmatchbackend.repository;

import com.skillmatchpro.skillmatchbackend.model.Notification;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface NotificationRepository extends MongoRepository<Notification, String> {
    List<Notification> findByMatriculeEmploye(String matricule);
}

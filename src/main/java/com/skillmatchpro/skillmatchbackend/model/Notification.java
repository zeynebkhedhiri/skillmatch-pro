package com.skillmatchpro.skillmatchbackend.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "notifications")
public class Notification {

    @Id
    private String id;

    private String message;

    private Date dateCreation;

    private boolean lue;  // true si l'employé a lu la notification

    private String matriculeEmploye; // à qui est destinée la notification (optionnel si notifications globales)
}

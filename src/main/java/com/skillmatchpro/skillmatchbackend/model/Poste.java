package com.skillmatchpro.skillmatchbackend.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "postes") // nom de la collection Mongo
public class Poste {

    @Id
    private String id;

    private String titre;
    private String description;
    private String departement;
    private List<String> competencesRequises; // pas besoin de @ElementCollection avec MongoDB
    private boolean estDisponible;
}

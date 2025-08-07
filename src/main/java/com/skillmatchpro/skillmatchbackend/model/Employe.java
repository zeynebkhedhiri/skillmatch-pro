package com.skillmatchpro.skillmatchbackend.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.annotation.Id;

import java.util.List;

@Getter
@Setter
@Document(collection = "employees")
public class Employe {

    @Id
    private String matricule;

    private String posteActuel;
    private List<Competence> competences;
    private List<Formation> formations;

    private String userId; // 🔗 Lien vers le User

    // constructeur(s)
    public Employe() {}

}

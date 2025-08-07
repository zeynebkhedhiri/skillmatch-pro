package com.skillmatchpro.skillmatchbackend.dto;



import com.skillmatchpro.skillmatchbackend.model.Competence;
import com.skillmatchpro.skillmatchbackend.model.Formation;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@Data
public class UserWithEmployeDTO {
    private String name;
    private String email;
    private String password;
    private String role;
    private String matricule; // Ajouté pour pouvoir créer un Employe à partir d'un utilisateur existant


    // Champs spécifiques à l'employé
    private String posteActuel;
    private List<Competence> competences;
    private List<Formation> formations;



}

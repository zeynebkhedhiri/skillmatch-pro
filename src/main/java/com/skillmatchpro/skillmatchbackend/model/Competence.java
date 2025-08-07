package com.skillmatchpro.skillmatchbackend.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Competence {
    private String nom;
    private String niveau;

    // Constructeur sans arguments (déjà implicite si tu veux)
    public Competence() {}

    // Constructeur avec nom seulement
    public Competence(String nom) {
        this.nom = nom;
    }
}

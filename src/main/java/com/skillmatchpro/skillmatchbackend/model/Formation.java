package com.skillmatchpro.skillmatchbackend.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Formation {
    private String titre;
    private String fournisseur;
    private String url;

    public Formation() {
    }

    // Constructeur simple avec titre (ou adapte selon ce que tu passes)
    public Formation(String titre) {
        this.titre = titre;
    }
}

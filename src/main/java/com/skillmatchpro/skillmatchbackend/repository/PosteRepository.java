package com.skillmatchpro.skillmatchbackend.repository;

import com.skillmatchpro.skillmatchbackend.model.Poste;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PosteRepository extends MongoRepository<Poste, String> {
    // Vous pouvez ajouter ici des méthodes personnalisées si besoin
}

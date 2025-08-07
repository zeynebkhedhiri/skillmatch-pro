package com.skillmatchpro.skillmatchbackend.service;

import com.skillmatchpro.skillmatchbackend.model.Poste;
import com.skillmatchpro.skillmatchbackend.repository.PosteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PosteService {

    @Autowired
    private PosteRepository posteRepository;

    @Autowired
    private NotificationService notificationService;

    public Poste createPoste(Poste poste) {
        Poste createdPoste = posteRepository.save(poste);

        // Notifier tous les employés à la création d’un poste
        String message = "Nouveau poste disponible : " + poste.getTitre();
        notificationService.notifyAllEmployees(message);

        return createdPoste;
    }

    public List<Poste> getAllPostes() {
        return posteRepository.findAll();
    }


    public Optional<Poste> getPosteById(String id) {
        return posteRepository.findById(id);
    }

    public Optional<Poste> updatePoste(String id, Poste updatedPoste) {
        return posteRepository.findById(id).map(poste -> {
            poste.setTitre(updatedPoste.getTitre());
            poste.setDescription(updatedPoste.getDescription());
            poste.setDepartement(updatedPoste.getDepartement());
            poste.setCompetencesRequises(updatedPoste.getCompetencesRequises());
            poste.setEstDisponible(updatedPoste.isEstDisponible());
            return posteRepository.save(poste);
        });
    }

    public boolean deletePoste(String id) {
        if (posteRepository.existsById(id)) {
            posteRepository.deleteById(id);
            return true;
        }
        return false;
    }
}

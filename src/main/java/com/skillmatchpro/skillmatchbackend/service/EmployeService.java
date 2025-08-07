package com.skillmatchpro.skillmatchbackend.service;

import com.skillmatchpro.skillmatchbackend.model.Employe;
import com.skillmatchpro.skillmatchbackend.repository.EmployeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;


import java.util.Optional;
import java.util.List;

@Service
public class EmployeService {

    @Autowired
    private EmployeRepository employeRepository;

    public String generateUniqueMatricule() {
        String matricule;
        do {
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
            String datePart = now.format(formatter);
            int randomNumber = new Random().nextInt(9000) + 1000;
            matricule = "EMP" + datePart + randomNumber;
        } while (employeRepository.existsByMatricule(matricule));
        return matricule;
    }

    public Employe createEmploye(Employe employe) {
        String matricule = generateUniqueMatricule();
        employe.setMatricule(matricule);
        return employeRepository.save(employe);
    }

    // Surcharge pour créer un employé avec un matricule existant (ex: user)
    public Employe createEmploye(Employe employe, String matricule) {
        employe.setMatricule(matricule);
        return employeRepository.save(employe);
    }

    public Optional<Employe> getByMatricule(String matricule) {
        return employeRepository.findByMatricule(matricule);
    }

    public List<Employe> getAll() {
        return employeRepository.findAll();
    }

    public Optional<Employe> update(String matricule, Employe updated) {
        Optional<Employe> optional = employeRepository.findByMatricule(matricule);
        if (optional.isPresent()) {
            Employe emp = optional.get();
            emp.setPosteActuel(updated.getPosteActuel());
            emp.setCompetences(updated.getCompetences());
            emp.setFormations(updated.getFormations());
            return Optional.of(employeRepository.save(emp));
        }
        return Optional.empty();
    }

    public boolean delete(String matricule) {
        if (employeRepository.existsByMatricule(matricule)) {
            employeRepository.deleteByMatricule(matricule);
            return true;
        }
        return false;
    }
}

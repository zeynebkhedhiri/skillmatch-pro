package com.skillmatchpro.skillmatchbackend.repository;

import com.skillmatchpro.skillmatchbackend.model.Employe;
import com.skillmatchpro.skillmatchbackend.model.Role;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeRepository extends MongoRepository<Employe, String> {
    Optional<Employe> findByMatricule(String matricule);
    boolean existsByMatricule(String matricule);
    void deleteByMatricule(String matricule);

}

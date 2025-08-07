package com.skillmatchpro.skillmatchbackend.repository;

import com.skillmatchpro.skillmatchbackend.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByMatricule(String matricule);
    Optional<User> findByEmail(String email);
    List<User> findByRole(String role);
}

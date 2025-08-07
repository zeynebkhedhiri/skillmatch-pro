package com.skillmatchpro.skillmatchbackend.service;

import com.skillmatchpro.skillmatchbackend.dto.UserWithEmployeDTO;
import com.skillmatchpro.skillmatchbackend.model.Employe;
import com.skillmatchpro.skillmatchbackend.model.Role;
import com.skillmatchpro.skillmatchbackend.model.User;
import com.skillmatchpro.skillmatchbackend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmployeService employeService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Génère un matricule unique de type EMPyyyyMMddXXXX
     */
    public String generateMatricule() {
        String datePart = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        int randomNumber = new Random().nextInt(9000) + 1000;
        return "EMP" + datePart + randomNumber;
    }

    /**
     * Crée un utilisateur. Si c’est un employé, crée aussi son profil employé associé.
     */
    public User addUser(User user, UserWithEmployeDTO dto) {
        // 🔒 1. Vérifier l’unicité de l’email
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new IllegalArgumentException("❌ Un utilisateur avec l'email " + user.getEmail() + " existe déjà.");
        }

        // 🎫 2. Générer un matricule unique
        String matricule;
        do {
            matricule = generateMatricule();
        } while (userRepository.findByMatricule(matricule).isPresent());

        user.setMatricule(matricule);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // 💾 3. Sauvegarder l'utilisateur
        User savedUser = userRepository.save(user);

        // 👷‍♂️ 4. Créer aussi le profil employé si c'est un EMPLOYE
        if (user.getRole() == Role.EMPLOYE) {
            Employe employe = new Employe();
            employe.setMatricule(matricule); // doit être le même que User
            employe.setPosteActuel(Optional.ofNullable(dto.getPosteActuel()).orElse(""));
            employe.setCompetences(Optional.ofNullable(dto.getCompetences()).orElse(new ArrayList<>()));
            employe.setFormations(Optional.ofNullable(dto.getFormations()).orElse(new ArrayList<>()));

            employeService.createEmploye(employe, matricule);

        }

        return savedUser;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> updateUser(String matricule, User updatedUser) {
        return userRepository.findByMatricule(matricule).map(existingUser -> {
            existingUser.setName(updatedUser.getName());
            existingUser.setEmail(updatedUser.getEmail());
            existingUser.setRole(updatedUser.getRole());

            // 🔐 Mise à jour mot de passe si fourni
            if (updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty()) {
                existingUser.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
            }

            return userRepository.save(existingUser);
        });
    }

    public Optional<User> getUserByMatricule(String matricule) {
        return userRepository.findByMatricule(matricule);
    }

    public boolean deleteUser(String matricule) {
        return userRepository.findByMatricule(matricule).map(user -> {
            userRepository.delete(user);
            return true;
        }).orElse(false);
    }



    public Optional<User> signIn(String email, String rawPassword) {
        return userRepository.findByEmail(email)
                .filter(user -> passwordEncoder.matches(rawPassword, user.getPassword()));
    }

    public boolean updatePassword(String matricule, String newPassword) {
        return userRepository.findByMatricule(matricule).map(user -> {
            user.setPassword(passwordEncoder.encode(newPassword));
            userRepository.save(user);
            return true;
        }).orElse(false);
    }
}

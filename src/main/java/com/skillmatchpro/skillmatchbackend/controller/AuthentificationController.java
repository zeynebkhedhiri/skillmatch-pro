package com.skillmatchpro.skillmatchbackend.controller;

import com.skillmatchpro.skillmatchbackend.dto.UserWithEmployeDTO;
import com.skillmatchpro.skillmatchbackend.model.Role;
import com.skillmatchpro.skillmatchbackend.model.User;
import com.skillmatchpro.skillmatchbackend.service.UserService;
import com.skillmatchpro.skillmatchbackend.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/auth")
public class AuthentificationController {




        @Autowired
        private UserService userService;

        @Autowired
        private JwtUtil jwtUtil;

        // Admin login
        @PostMapping("/login")
        public ResponseEntity<?> login(@RequestBody UserWithEmployeDTO dto) {
            Optional<User> userOpt = userService.signIn(dto.getEmail(), dto.getPassword());
            if (userOpt.isPresent()) {
                User user = userOpt.get();
                String token = jwtUtil.generateToken(user.getMatricule(), user.getRole().name());
                return ResponseEntity.ok(Map.of(
                        "message", "Authentification réussie ✅",
                        "token", token,
                        "user", user
                ));
            }
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Email ou mot de passe incorrect ❌"));
        }







}

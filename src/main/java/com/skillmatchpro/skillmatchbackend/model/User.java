package com.skillmatchpro.skillmatchbackend.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Setter
@Getter
@Document(collection = "users")
public class User {

    // ✅ Getter et setter pour id
    @Id
    private String matricule;

    // ✅ Getter et setter pour name
    private String name;
    // ✅ Getter et setter pour email
    private String email;
    // ✅ Getter et setter pour role
    private Role role; // 🔥 Nouveau champ role (enum)
    private String password;
    // Constructors
    public User() {}

    public User(String name, String email, Role role) {
        this.name = name;
        this.email = email;
        this.role = role;
    }

    @Override
    public String toString() {
        return "User{" +
                "matricule='" + matricule + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", role=" + role +
                '}';
    }
}

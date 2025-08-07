package com.skillmatchpro.skillmatchbackend.controller;

import com.skillmatchpro.skillmatchbackend.model.Poste;
import com.skillmatchpro.skillmatchbackend.service.PosteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/admin/postes")
public class PosteController {

    @Autowired
    private PosteService posteService;

    @PostMapping
    public ResponseEntity<?> createPoste(@RequestBody Poste poste) {
        Poste created = posteService.createPoste(poste);
        return ResponseEntity.status(201).body(created);
    }

    @GetMapping
    public ResponseEntity<List<Poste>> getAllPostes() {
        return ResponseEntity.ok(posteService.getAllPostes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Poste> getPosteById(@PathVariable String id) {
        return posteService.getPosteById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @PutMapping("/{id}")
    public ResponseEntity<Poste> updatePoste(@PathVariable String id, @RequestBody Poste updatedPoste) {
        return posteService.updatePoste(id, updatedPoste)
                .map(poste -> ResponseEntity.ok(poste))
                .orElse(ResponseEntity.notFound().build());
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePoste(@PathVariable String id) {
        boolean deleted = posteService.deletePoste(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(404).body("❌ Poste non trouvé pour suppression");
    }
}

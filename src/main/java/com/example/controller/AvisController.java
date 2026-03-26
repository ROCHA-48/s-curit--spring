package com.example.controller;

import com.example.entity.Avis;
import com.example.service.AvisService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/avis")
@RequiredArgsConstructor
public class AvisController {

    private final AvisService avisService;

    // GET /api/avis — liste tous les avis
    @GetMapping
    public ResponseEntity<List<Avis>> getAll() {
        return ResponseEntity.ok(avisService.getAll());
    }

    // GET /api/avis/utilisateur/{id} — avis d'un utilisateur
    @GetMapping("/utilisateur/{utilisateurId}")
    public ResponseEntity<List<Avis>> getByUtilisateur(@PathVariable Long utilisateurId) {
        return ResponseEntity.ok(avisService.getByUtilisateur(utilisateurId));
    }

    // GET /api/avis/{id} — un avis par id
    @GetMapping("/{id}")
    public ResponseEntity<Avis> getById(@PathVariable Long id) {
        return ResponseEntity.ok(avisService.getById(id));
    }

    // POST /api/avis/{utilisateurId} — crée un avis pour un utilisateur
    @PostMapping("/{utilisateurId}")
    public ResponseEntity<Avis> create(@PathVariable Long utilisateurId, @RequestBody Avis avis) {
        return new ResponseEntity<>(avisService.create(utilisateurId, avis), HttpStatus.CREATED);
    }

    // PUT /api/avis/{id} — met à jour un avis
    @PutMapping("/{id}")
    public ResponseEntity<Avis> update(@PathVariable Long id, @RequestBody Avis avis) {
        return ResponseEntity.ok(avisService.update(id, avis));
    }

    // DELETE /api/avis/{id} — supprime un avis
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        avisService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
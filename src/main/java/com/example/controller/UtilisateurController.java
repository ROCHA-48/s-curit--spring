package com.example.controller;

import com.example.entity.Utilisateur;
import com.example.service.UtilisateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/utilisateurs")
@RequiredArgsConstructor
public class UtilisateurController {

    private final UtilisateurService utilisateurService;

    // GET /api/utilisateurs — liste tous les utilisateurs
    @GetMapping
    public ResponseEntity<List<Utilisateur>> getAll() {
        return ResponseEntity.ok(utilisateurService.getAll());
    }

    // GET /api/utilisateurs/{id} — récupère un utilisateur par id
    @GetMapping("/{id}")
    public ResponseEntity<Utilisateur> getById(@PathVariable Long id) {
        return ResponseEntity.ok(utilisateurService.getById(id));
    }

    // POST /api/utilisateurs — crée un utilisateur
    @PostMapping("/register")
    public ResponseEntity<Utilisateur> create(@RequestBody Utilisateur utilisateur) {
        return new ResponseEntity<>(utilisateurService.create(utilisateur), HttpStatus.CREATED);
    }

    // PUT /api/utilisateurs/{id} — met à jour un utilisateur
    @PutMapping("/{id}")
    public ResponseEntity<Utilisateur> update(@PathVariable Long id, @RequestBody Utilisateur utilisateur) {
        return ResponseEntity.ok(utilisateurService.update(id, utilisateur));
    }

    // DELETE /api/utilisateurs/{id} — supprime un utilisateur
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        utilisateurService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
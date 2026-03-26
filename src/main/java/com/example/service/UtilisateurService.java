package com.example.service;

import com.example.entity.Utilisateur;
import java.util.List;

public interface UtilisateurService {

    List<Utilisateur> getAll();

    Utilisateur getById(Long id);

    Utilisateur create(Utilisateur utilisateur);

    Utilisateur update(Long id, Utilisateur utilisateur);

    void delete(Long id);
}
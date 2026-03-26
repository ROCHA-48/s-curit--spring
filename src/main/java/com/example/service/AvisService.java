package com.example.service;

import com.example.entity.Avis;
import java.util.List;

public interface AvisService {

    List<Avis> getAll();

    List<Avis> getByUtilisateur(Long utilisateurId);

    Avis getById(Long id);

    Avis create(Long utilisateurId, Avis avis);

    Avis update(Long id, Avis avis);

    void delete(Long id);
}
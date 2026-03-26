package com.example.service.impl;

import com.example.entity.Avis;
import com.example.entity.Utilisateur;
import com.example.repository.AvisRepository;
import com.example.service.AvisService;
import com.example.service.UtilisateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AvisServiceImpl implements AvisService {

    private final AvisRepository avisRepository;
    private final UtilisateurService utilisateurService;

    @Override
    public List<Avis> getAll() {
        return avisRepository.findAll();
    }

    @Override
    public List<Avis> getByUtilisateur(Long utilisateurId) {
        return avisRepository.findByUtilisateurId(utilisateurId);
    }

    @Override
    public Avis getById(Long id) {
        return avisRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Avis non trouve avec l id : " + id));
    }

    @Override
    public Avis create(Long utilisateurId, Avis avis) {
        Utilisateur utilisateur = utilisateurService.getById(utilisateurId);
        avis.setUtilisateur(utilisateur);
        avis.setDateCreation(LocalDateTime.now());
        return avisRepository.save(avis);
    }

    @Override
    public Avis update(Long id, Avis avis) {
        Avis existant = getById(id);
        existant.setTitre(avis.getTitre());
        existant.setContenu(avis.getContenu());
        existant.setNote(avis.getNote());
        return avisRepository.save(existant);
    }

    @Override
    public void delete(Long id) {
        getById(id);
        avisRepository.deleteById(id);
    }
}
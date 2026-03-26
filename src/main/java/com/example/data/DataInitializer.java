package com.example.data;

import com.example.entity.Utilisateur;
import com.example.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (!utilisateurRepository.existsByEmail("rochafredwilsonj@gmail.com")) {
            Utilisateur admin = new Utilisateur();
            admin.setNom("Rocha");
            admin.setPrenom("Admi");
            admin.setEmail("rochafredwilsonj@gmail.com"); // 👈 CHANGE ICI
            admin.setMotDePasse(passwordEncoder.encode("batch2")); // 👈 CHANGE ICI
            admin.setRole(Utilisateur.Role.ADMIN);
            utilisateurRepository.save(admin);
            System.out.println("==> Compte ADMIN cree avec succes !");
        }
    }
}
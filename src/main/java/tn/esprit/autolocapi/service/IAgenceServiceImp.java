package tn.esprit.autolocapi.service;

import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import tn.esprit.autolocapi.domain.Agence;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.repository.AgenceRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
@RequestMapping("/api/agences")

public class IAgenceServiceImp implements IAgenceService {

    public final AgenceRepository agenceRepository;

    @Override
    public Agence ajouterAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence modifierAgence(Agence agence) {

        return agenceRepository.save(agence);
    }

    @Override
    public Agence getAgenceById(Long id) {
        return agenceRepository.findById(id).orElse(null);
    }

    @Override
    public List<Agence> getAllAgences() {
        return agenceRepository.findAll();
    }

    @Override
    public void supprimerAgenceById(Long id) {
        agenceRepository.deleteById(id);

    }

    @Override
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {
        for (Vehicule v : agence.getVehicules()) {
            v.setAgence(agence);
        }
        return agenceRepository.save(agence);
    }

    @Scheduled(fixedDelay = 120000)
    public void suivreNombreAgences() {
        int nb = agenceRepository.findAll().size();
        System.out.println("Suivi agences (" + LocalDateTime.now() + ") - Total : " + nb);
    }
}

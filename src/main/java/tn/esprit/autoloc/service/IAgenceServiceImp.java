package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.util.List;


@Service
@AllArgsConstructor


public class IAgenceServiceImp implements IAgenceService {
    private final AgenceRepository agenceRepository;
    private final VehiculeRepository vehiculeRepository;

    @Override
    public Agence ajouterAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence modifierAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence afficherAgenceById(Long id) {
        return agenceRepository.findById(id).orElse(null);
    }

    @Override
    public List<Agence> afficherAllAgence() {
        return agenceRepository.findAll();
    }

    @Override
    public void supprimerAgence(Long id) {
        agenceRepository.deleteById(id);

    }

    @Override
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {
        Agence agenceSaved = agenceRepository.save(agence);
        for (Vehicule vehicule : agence.getVehicules()) {
            vehicule.setAgence(agenceSaved);
            vehiculeRepository.save(vehicule);
        }
        return agenceSaved;
    }
    @Override
    public List<Agence> afficherAgencesParVille(String ville) {
        return agenceRepository.findByVille(ville);
    }
    @Override
    public List<Agence> afficherAgencesNomSeTerminePar(String nom) {
        return agenceRepository.findByNomEndingWith(nom);
    }
}


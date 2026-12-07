package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.EquipementRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.math.BigDecimal;
import java.util.List;
@Service
@AllArgsConstructor

public class IVehiculeServiceImp implements IVehiculeService{
    private final VehiculeRepository vehiculeRepository;
    private final EquipementRepository equipementRepository;
    @Override
    public Vehicule ajouterVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule modifierVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule afficherVehiculeById(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public List<Vehicule> recupererAllVehicule() {
        return vehiculeRepository.findAll();
    }

    @Override
    public void supprimerVehicule(Long id) {
        vehiculeRepository.deleteById(id);

    }

    @Override
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        return null;
    }

    @Override
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        return null;
    }

    @Override
    public List<Vehicule> afficherVehiculesParMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }
    @Override
    public List<Vehicule> afficherVehiculesParStatut(StatutVehicule statut) {
        return vehiculeRepository.findByStatut(statut);
    }
    @Override
    public List<Vehicule> afficherVehiculesMarqueContient(String marque) {
        return vehiculeRepository.findByMarqueContaining(marque);
    }
    @Override
    public List<Vehicule> afficherVehiculesModeleCommencePar(String modele) {
        return vehiculeRepository.findByModeleStartingWith(modele);
    }
    @Override
    public List<Vehicule> afficherVehiculesTarifSuperieur(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }
    @Override
    public List<Vehicule> afficherVehiculesTarifInferieur(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierLessThan(tarif);
    }
    @Override
    public List<Vehicule> afficherVehiculesTarifSuperieurOuEgal(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif);
    }
    @Override
    public List<Vehicule> afficherVehiculesParMarqueEtStatut(String marque, StatutVehicule statut) {
        return vehiculeRepository.findByMarqueAndStatut(marque, statut);
    }
    @Override
    public List<Vehicule> afficherVehiculesParDeuxCategories(CategorieVehicule c1, CategorieVehicule c2) {
        return vehiculeRepository.findByCategorieOrCategorie(c1, c2);
    }
    @Override
    public List<Vehicule> afficherVehiculesParMarqueEtTarifInferieur(String marque, BigDecimal tarif) {
        return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, tarif);
    }
    @Override
    public List<Vehicule> afficherVehiculesParStatutTriesTarifAsc(StatutVehicule statut) {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(statut);
    }
    @Override
    public List<Vehicule> afficherVehiculesTriesTarifDesc() {
        return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }
    @Override
    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return vehiculeRepository.getVehiculesByAgence(idAgence);
    }

    @Override
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeRepository.countVehiculesByAgence();
    }
}

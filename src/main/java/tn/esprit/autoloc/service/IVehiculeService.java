package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule vehicule);
    Vehicule modifierVehicule(Vehicule vehicule);
    Vehicule afficherVehiculeById(Long id);
    List<Vehicule> recupererAllVehicule();
    void supprimerVehicule(Long id);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
    List<Vehicule> afficherVehiculesParMarque(String marque);
    List<Vehicule> afficherVehiculesParStatut(StatutVehicule statut);
    List<Vehicule> afficherVehiculesMarqueContient(String marque);
    List<Vehicule> afficherVehiculesModeleCommencePar(String modele);
    List<Vehicule> afficherVehiculesTarifSuperieur(BigDecimal tarif);
    List<Vehicule> afficherVehiculesTarifInferieur(BigDecimal tarif);
    List<Vehicule> afficherVehiculesTarifSuperieurOuEgal(BigDecimal tarif);
    List<Vehicule> afficherVehiculesParMarqueEtStatut(String marque, StatutVehicule statut);
    List<Vehicule> afficherVehiculesParDeuxCategories(CategorieVehicule c1, CategorieVehicule c2);
    List<Vehicule> afficherVehiculesParMarqueEtTarifInferieur(String marque, BigDecimal tarif);
    List<Vehicule> afficherVehiculesParStatutTriesTarifAsc(StatutVehicule statut);
    List<Vehicule> afficherVehiculesTriesTarifDesc();
    List<Vehicule> getVehiculesByAgence(Long idAgence);
    List<Object[]> countVehiculesByAgence();


}

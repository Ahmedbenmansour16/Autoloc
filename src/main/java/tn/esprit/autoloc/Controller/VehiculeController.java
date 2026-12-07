package tn.esprit.autoloc.Controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @PostMapping("/ajouterVehicule")
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @GetMapping("/getVehicule")
    public List<Vehicule> getAllVehicule() {
        return vehiculeService.recupererAllVehicule();
    }

    @PutMapping("/modifierVehicule")
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    @GetMapping("/afficherVehicule/{id}")
    public Vehicule afficherVehicule(@PathVariable Long id) {
        return vehiculeService.afficherVehiculeById(id);
    }

    @DeleteMapping("/supprimerVehicule/{id}")
    public void supprimerVehicule(@PathVariable Long id) {
        vehiculeService.supprimerVehicule(id);
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }
    @GetMapping("/parMarque/{marque}")
    public List<Vehicule> parMarque(@PathVariable String marque) {
        return vehiculeService.afficherVehiculesParMarque(marque);
    }
    @GetMapping("/parStatut/{statut}")
    public List<Vehicule> parStatut(@PathVariable StatutVehicule statut) {
        return vehiculeService.afficherVehiculesParStatut(statut);
    }
    @GetMapping("/marqueContient/{marque}")
    public List<Vehicule> marqueContient(@PathVariable String marque) {
        return vehiculeService.afficherVehiculesMarqueContient(marque);
    }
    @GetMapping("/modeleCommencePar/{modele}")
    public List<Vehicule> modeleCommencePar(@PathVariable String modele) {
        return vehiculeService.afficherVehiculesModeleCommencePar(modele);
    }
    @GetMapping("/tarifSuperieur/{tarif}")
    public List<Vehicule> tarifSuperieur(@PathVariable BigDecimal tarif) {
        return vehiculeService.afficherVehiculesTarifSuperieur(tarif);
    }
    @GetMapping("/tarifInferieur/{tarif}")
    public List<Vehicule> tarifInferieur(@PathVariable BigDecimal tarif) {
        return vehiculeService.afficherVehiculesTarifInferieur(tarif);
    }
    @GetMapping("/tarifSuperieurOuEgal/{tarif}")
    public List<Vehicule> tarifSuperieurOuEgal(@PathVariable BigDecimal tarif) {
        return vehiculeService.afficherVehiculesTarifSuperieurOuEgal(tarif);
    }
    @GetMapping("/parMarqueEtStatut/{marque}/{statut}")
    public List<Vehicule> parMarqueEtStatut(@PathVariable String marque, @PathVariable StatutVehicule statut) {
        return vehiculeService.afficherVehiculesParMarqueEtStatut(marque, statut);
    }
    @GetMapping("/parDeuxCategories/{c1}/{c2}")
    public List<Vehicule> parDeuxCategories(@PathVariable CategorieVehicule c1, @PathVariable CategorieVehicule c2) {
        return vehiculeService.afficherVehiculesParDeuxCategories(c1, c2);
    }
    @GetMapping("/parMarqueEtTarifInferieur/{marque}/{tarif}")
    public List<Vehicule> parMarqueEtTarifInferieur(@PathVariable String marque, @PathVariable BigDecimal tarif) {
        return vehiculeService.afficherVehiculesParMarqueEtTarifInferieur(marque, tarif);
    }
    @GetMapping("/parStatutTriesTarifAsc/{statut}")
    public List<Vehicule> parStatutTriesTarifAsc(@PathVariable StatutVehicule statut) {
        return vehiculeService.afficherVehiculesParStatutTriesTarifAsc(statut);
    }
    @GetMapping("/triesTarifDesc")
    public List<Vehicule> triesTarifDesc() {
        return vehiculeService.afficherVehiculesTriesTarifDesc();
    }
    @GetMapping("/getVehiculesByAgence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }

    @GetMapping("/countVehiculesByAgence")
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence();
    }
}
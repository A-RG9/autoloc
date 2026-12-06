package tn.esprit.autolocapi.web.controller;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.CategorieVehicule;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/vehicules")
public class VehiculeController {
    private final IVehiculeService vehiculeService;
    @PostMapping
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }
    @PutMapping
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }
    @GetMapping("/{id}")
    public Vehicule getVehiculeById(@PathVariable Long id) {
        return vehiculeService.getVehiculeById(id);
        
    }
    @GetMapping
    public List<Vehicule> getAllVehicules() {
        return vehiculeService.getAllVehicules();
    }
    @DeleteMapping("/{id}")
    public void supprimerVehiculeById(@PathVariable Long id) {
        vehiculeService.SupprimerVehiculeById(id);
    }

    @PutMapping("/{idVehicule}/affecterEquipement/{idEquipement}")
    public Vehicule affecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/{idVehicule}/desaffecterEquipement/{idEquipement}")
    public Vehicule desaffecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    @GetMapping("/rechercherparMarque/{marque}")
    public List<Vehicule> getVehiculesByMarque(@PathVariable String marque) {
        return vehiculeService.getVehiculesByMarque(marque);
    }

    @GetMapping("/rechercherparCategorie/{categorie}")
    public List<Vehicule> getVehiculesByCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.getVehiculesByCategorie(categorie);
    }

    @GetMapping("/recherchermarqueparChaine/{chaine}")
    public List<Vehicule> rechercherVehiculesParMarqueContenant(@RequestParam String texte) {
        return vehiculeService.rechercherVehiculesParMarqueContenant(texte);
    }

    @GetMapping("/recherchermodelestartwith/{prefix}")
    public List<Vehicule> rechercherVehiculesParModeleCommencantPar(@RequestParam String prefix) {
        return vehiculeService.rechercherVehiculesParModeleCommencantPar(prefix);
    }

    @GetMapping("/tarifsuperieurA100/{tarif}")
    public List<Vehicule> getVehiculesTarifSuperieurA(
            @RequestParam(defaultValue = "100") BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifSuperieurA(tarif);
    }

    @GetMapping("/tarifineferieurA50/{tarif}")
    public List<Vehicule> getVehiculesTarifInferieurA(
            @RequestParam(defaultValue = "50") BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifInferieurA(tarif);
    }

    @GetMapping("/marqueDispo/{marque}")
    public List<Vehicule> getVehiculesDisponiblesByMarque(@PathVariable String marque) {
        return vehiculeService.getVehiculesDisponiblesByMarque(marque);
    }

    @GetMapping("/recherchervehiculeSUVouBerline/{suv-berline}")
    public List<Vehicule> getVehiculesSuvOuBerline() {
        return vehiculeService.getVehiculesSuvOuBerline();
    }

    @GetMapping("/vehiculesdisponiblestarifscroissant/{ASC}")
    public List<Vehicule> getVehiculesDisponiblesOrderByTarifAsc() {
        return vehiculeService.getVehiculesDisponiblesOrderByTarifAsc();
    }

    @GetMapping("/vehiculestarifsdecroissant/{DESC}")
    public List<Vehicule> getAllVehiculesOrderByTarifDesc() {
        return vehiculeService.getAllVehiculesOrderByTarifDesc();
    }

    @GetMapping("/affichervehiculeagencedonnee/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }

    @GetMapping("/nombrevehiculeparagence")
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence();
    }
}

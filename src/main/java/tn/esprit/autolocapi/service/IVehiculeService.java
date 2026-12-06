package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.CategorieVehicule;
import tn.esprit.autolocapi.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    public Vehicule ajouterVehicule(Vehicule vehicule);

    public Vehicule modifierVehicule(Vehicule vehicule);

    public Vehicule getVehiculeById(Long id);

    public List<Vehicule> getAllVehicules();

    public void SupprimerVehiculeById(Long vehicule);

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    List<Vehicule> getVehiculesByMarque(String marque);

    List<Vehicule> getVehiculesByCategorie(CategorieVehicule categorie);

    List<Vehicule> rechercherVehiculesParMarqueContenant(String texte);

    List<Vehicule> rechercherVehiculesParModeleCommencantPar(String prefix);

    List<Vehicule> getVehiculesTarifSuperieurA(BigDecimal tarif);

    List<Vehicule> getVehiculesTarifInferieurA(BigDecimal tarif);

    List<Vehicule> getVehiculesDisponiblesByMarque(String marque);

    List<Vehicule> getVehiculesSuvOuBerline();

    List<Vehicule> getVehiculesDisponiblesOrderByTarifAsc();

    List<Vehicule> getAllVehiculesOrderByTarifDesc();

    List<Vehicule> getVehiculesByAgence(Long idAgence);

    List<Object[]> countVehiculesByAgence();
}

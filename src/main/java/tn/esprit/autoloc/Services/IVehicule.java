package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.Entities.Vehicule;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

public interface IVehicule {
    Vehicule ajouterVehicule(Vehicule vehicule);
    void supprimerVehicule(Long id);
    Vehicule modifierVehicule(Vehicule vehicule);
    List<Vehicule> recupererVehicules();
    Set<Vehicule> findVehicules();
    Vehicule recupererVehiculeById(Long id);
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
    List<Vehicule> rechercherParMarque(String marque);
    List<Vehicule> rechercherMarqueContient(String chaine);
    List<Vehicule> rechercherTarifSuperieur(BigDecimal tarif);
    List<Vehicule> rechercherMarqueEtDisponible(String marque);
    List<Vehicule> recupererDisponiblesTriesParTarifCroissant();
    List<Vehicule> getVehiculesByAgence(Long idAgence);
    List<Object[]> countVehiculesByAgence();
}
package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.Vehicule;
import tn.esprit.autoloc.Services.IVehicule;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/Vehicule")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehicule iVehicule;

    @PostMapping("/AddVehicule")
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return iVehicule.ajouterVehicule(vehicule);
    }

    @GetMapping("/GetALL")
    public List<Vehicule> getAll() {
        return iVehicule.recupererVehicules();
    }

    @GetMapping("/GetVehicule/{id}")
    public Vehicule getVehicule(@PathVariable Long id) {
        return iVehicule.recupererVehiculeById(id);
    }

    @DeleteMapping("/DeleteVehicule/{id}")
    public void deleteVehicule(@PathVariable Long id) {
        iVehicule.supprimerVehicule(id);
    }

    @PutMapping("/UpdateVehicule")
    public Vehicule updateVehicule(@RequestBody Vehicule vehicule) {
        return iVehicule.modifierVehicule(vehicule);
    }
    @PutMapping("/AffecterVehicule/{idVehicule}/Agence/{idAgence}")
    public Vehicule affecterVehicule(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return iVehicule.affecterVehicule(idVehicule, idAgence);
    }

    @PutMapping("/AffecterEquipement/{idVehicule}/Equipement/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return iVehicule.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/DesaffecterEquipement/{idVehicule}/Equipement/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return iVehicule.desaffecterEquipement(idVehicule, idEquipement);
    }
    // 1
    @GetMapping("/ParMarque/{marque}")
    public List<Vehicule> parMarque(@PathVariable String marque) {
        return iVehicule.rechercherParMarque(marque);
    }

    // 5
    @GetMapping("/MarqueContient/{chaine}")
    public List<Vehicule> marqueContient(@PathVariable String chaine) {
        return iVehicule.rechercherMarqueContient(chaine);
    }

    // 8
    @GetMapping("/TarifSuperieur/{tarif}")
    public List<Vehicule> tarifSuperieur(@PathVariable BigDecimal tarif) {
        return iVehicule.rechercherTarifSuperieur(tarif);
    }

    // 11
    @GetMapping("/MarqueEtDisponible/{marque}")
    public List<Vehicule> marqueEtDisponible(@PathVariable String marque) {
        return iVehicule.rechercherMarqueEtDisponible(marque);
    }

    // 17
    @GetMapping("/DisponiblesTriCroissant")
    public List<Vehicule> disponiblesTriCroissant() {
        return iVehicule.recupererDisponiblesTriesParTarifCroissant();
    }
    @GetMapping("/GetByAgence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return iVehicule.getVehiculesByAgence(idAgence);
    }

    @GetMapping("/CountByAgence")
    public List<Object[]> countVehiculesByAgence() {
        return iVehicule.countVehiculesByAgence();
    }

}
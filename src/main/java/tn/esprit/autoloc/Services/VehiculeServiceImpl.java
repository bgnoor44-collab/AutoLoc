package tn.esprit.autoloc.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Entities.Agence;
import tn.esprit.autoloc.Entities.Equipement;
import tn.esprit.autoloc.Entities.StatutVehicule;
import tn.esprit.autoloc.Entities.Vehicule;
import tn.esprit.autoloc.Repositories.AgenceRepository;
import tn.esprit.autoloc.Repositories.EquipementRepository;
import tn.esprit.autoloc.Repositories.VehiculeRepository;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
@Service

@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehicule {
    private final VehiculeRepository vehiculeRepository;
    private final AgenceRepository agenceRepository;
    private final EquipementRepository equipementRepository;
    @Override
    public Vehicule ajouterVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void supprimerVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    public List<Vehicule> recupererVehicules() {
        return vehiculeRepository.findAll();
    }
    @Override
    public Vehicule modifierVehicule(Vehicule vehicule) {
        if (vehiculeRepository.existsById(vehicule.getIdVehicule())) {
            return vehiculeRepository.save(vehicule);
        }
        throw new RuntimeException("Vehicule introuvable avec l'id : " + vehicule.getIdVehicule());
    }

    @Override
    public Set<Vehicule> findVehicules() {
        return new HashSet<>(vehiculeRepository.findAll());
    }

    @Override
    public Vehicule recupererVehiculeById(Long id) {
        return vehiculeRepository.findById(id).orElseThrow();
    }
    @Override
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Véhicule introuvable avec l'id : " + idVehicule));

        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new RuntimeException("Agence introuvable avec l'id : " + idAgence));

        vehicule.setAgence(agence); // On dit au véhicule : "Tu appartiens à cette agence"
        agence.getVehicules().add(vehicule); // On dit à l'agence : "Voici un nouveau véhicule dans ta liste"

        agenceRepository.save(agence);

        // (On peut aussi faire vehiculeRepository.save(vehicule), les deux marchent)
        return vehicule;
    }
    @Override
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        // 1. On récupère le véhicule
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Véhicule introuvable"));

        // 2. On récupère l'équipement
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Équipement introuvable"));

        // 3. On ajoute l'équipement à la liste
        vehicule.getEquipements().add(equipement);

        // 4. On sauvegarde
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        // 1. On récupère le véhicule
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Véhicule introuvable"));

        // 2. On récupère l'équipement
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Équipement introuvable"));

        // 3. On retire l'équipement de la liste
        vehicule.getEquipements().remove(equipement);

        // 4. On sauvegarde
        return vehiculeRepository.save(vehicule);
    }
    @Override
    public List<Vehicule> rechercherParMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    @Override
    public List<Vehicule> rechercherMarqueContient(String chaine) {
        return vehiculeRepository.findByMarqueContaining(chaine);
    }

    @Override
    public List<Vehicule> rechercherTarifSuperieur(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }

    @Override
    public List<Vehicule> rechercherMarqueEtDisponible(String marque) {
        return vehiculeRepository.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> recupererDisponiblesTriesParTarifCroissant() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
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
package tn.esprit.autoloc.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.Entities.StatutVehicule;
import tn.esprit.autoloc.Entities.Vehicule;

import java.math.BigDecimal;
import java.util.List;

@Repository

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {
    // 1 - véhicules d'une marque précise
    List<Vehicule> findByMarque(String marque);

    // 5 - marque qui contient une chaîne
    List<Vehicule> findByMarqueContaining(String chaine);

    // 8 - tarif supérieur à une valeur
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // 11 - marque ET statut
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // 17 - véhicules d'un statut, triés par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);
    // Véhicules d'une agence donnée
    @Query("SELECT v FROM Vehicule v JOIN FETCH v.agence a WHERE a.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

    // Nombre de véhicules par agence (les agences sans véhicule apparaissent avec 0)
    @Query("SELECT a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v GROUP BY a.idAgence, a.nom")
    List<Object[]> countVehiculesByAgence();
}

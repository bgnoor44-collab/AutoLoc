package tn.esprit.autoloc.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.Entities.Equipement;
import tn.esprit.autoloc.Entities.Reservation;

import java.util.List;

@Repository

public interface EquipementRepository extends JpaRepository<Equipement, Long> {

}

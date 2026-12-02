package tn.esprit.autoloc.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.Entities.Reservation;

import java.time.LocalDate;
import java.util.List;

@Repository

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    @Query("select r from Reservation r join fetch r.client join fetch r.vehicule")
    List<Reservation> findAllWithClientAndVehicule();

    @Query("select r from Reservation r join fetch r.client c join fetch r.vehicule where c.idClient = :idClient")
    List<Reservation> findByClientId(@Param("idClient") Long idClient);
    List<Reservation> findByDateDebutAfter(LocalDate date);

}

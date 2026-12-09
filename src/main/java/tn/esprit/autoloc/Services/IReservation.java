package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.DTO.ReservationResponseDto;
import tn.esprit.autoloc.Entities.Reservation;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface IReservation {
    Reservation ajouterReservation(Reservation reservation);
    void supprimerReservation(Long id);
    Reservation modifierReservation(Reservation reservation);
    List<Reservation> recupererReservations();
    Set<Reservation> findReservations();
    Reservation recupererReservationById(Long id);
    List<ReservationResponseDto> recupererToutesLesReservations();
    List<ReservationResponseDto> recupererReservationsParClient(Long idClient);
    List<ReservationResponseDto> rechercherDateDebutApres(LocalDate date);
    List<Reservation> getReservationsByClient(Long idClient);
    List<Object[]> countReservationsByClient();
}
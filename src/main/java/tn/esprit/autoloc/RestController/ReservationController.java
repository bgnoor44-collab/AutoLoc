package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.DTO.ReservationResponseDto;
import tn.esprit.autoloc.Entities.Reservation;
import tn.esprit.autoloc.Services.IReservation;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final IReservation iReservation;

    // GET /api/reservations
    @GetMapping
    public List<ReservationResponseDto> getAll() {
        return iReservation.recupererToutesLesReservations();
    }

    // GET /api/reservations/client/{idClient}
    @GetMapping("/client/{idClient}")
    public List<ReservationResponseDto> getByClient(@PathVariable Long idClient) {
        return iReservation.recupererReservationsParClient(idClient);
    }

    // ---- endpoints existants (inchangés) ----

    @PostMapping("/AddReservation")
    public Reservation ajouterReservation(@RequestBody Reservation reservation) {
        return iReservation.ajouterReservation(reservation);
    }

    @GetMapping("/GetReservation/{id}")
    public Reservation getReservation(@PathVariable Long id) {
        return iReservation.recupererReservationById(id);
    }

    @DeleteMapping("/DeleteReservation/{id}")
    public void deleteReservation(@PathVariable Long id) {
        iReservation.supprimerReservation(id);
    }

    @PutMapping("/UpdateReservation")
    public Reservation updateReservation(@RequestBody Reservation reservation) {
        return iReservation.modifierReservation(reservation);
    }
    // 14
    @GetMapping("/DateDebutApres/{date}")
    public List<ReservationResponseDto> dateDebutApres(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return iReservation.rechercherDateDebutApres(date);
    }
    @GetMapping("/GetByClient/{idClient}")
    public List<Reservation> getReservationsByClient(@PathVariable Long idClient) {
        return iReservation.getReservationsByClient(idClient);
    }

    @GetMapping("/CountByClient")
    public List<Object[]> countReservationsByClient() {
        return iReservation.countReservationsByClient();
    }
}
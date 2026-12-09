package tn.esprit.autoloc.Services;

import org.springframework.transaction.annotation.Transactional;import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.DTO.ReservationResponseDto;
import tn.esprit.autoloc.Entities.Reservation;
import tn.esprit.autoloc.Mappers.ReservationMapper;
import tn.esprit.autoloc.Repositories.ReservationRepository;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
@Service

@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservation {
    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;
    @Override
    public Reservation ajouterReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public void supprimerReservation(Long id) {
        reservationRepository.deleteById(id);
    }

    @Override
    public List<Reservation> recupererReservations() {
        return reservationRepository.findAll();
    }
    @Override
    public Reservation modifierReservation(Reservation reservation) {
        if (reservationRepository.existsById(reservation.getIdReservation())) {
            return reservationRepository.save(reservation);
        }
        throw new RuntimeException("Reservation introuvable avec l'id : " + reservation.getIdReservation());
    }

    @Override
    public Set<Reservation> findReservations() {
        return new HashSet<>(reservationRepository.findAll());
    }

    @Override
    public Reservation recupererReservationById(Long id) {
        return reservationRepository.findById(id).orElseThrow();
    }
    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDto> recupererToutesLesReservations() {
        return reservationMapper.toResponseDtoList(reservationRepository.findAllWithClientAndVehicule());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDto> recupererReservationsParClient(Long idClient) {
        return reservationMapper.toResponseDtoList(reservationRepository.findByClientId(idClient));
    }
    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDto> rechercherDateDebutApres(LocalDate date) {
        return reservationMapper.toResponseDtoList(reservationRepository.findByDateDebutAfter(date));
    }
    @Override
    public List<Reservation> getReservationsByClient(Long idClient) {
        return reservationRepository.getReservationsByClient(idClient);
    }

    @Override
    public List<Object[]> countReservationsByClient() {
        return reservationRepository.countReservationsByClient();
    }

}
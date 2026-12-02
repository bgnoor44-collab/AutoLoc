package tn.esprit.autoloc.DTO;

import lombok.*;
import tn.esprit.autoloc.Entities.StatutReservation;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationResponseDto {
    private Long id;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;

    private String nomClient;
    private String prenomClient;

    private String marque;
    private String modele;
    private String immatriculation;
}
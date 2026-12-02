package tn.esprit.autoloc.DTO;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientResponseDto {
    private Long id;
    private String nom;
    private String prenom;
    private String telephone;
}
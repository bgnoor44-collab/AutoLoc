package tn.esprit.autoloc.DTO;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ClientRequestDto {
    @NotBlank(message = "Le nom est obligatoire")
    @Size(max = 50)
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    @Size(max = 50)
    private String prenom;

    @Email(message = "Format d'email invalide")
    @Size(max = 100)
    private String email;

    @Size(max = 20)
    private String telephone;
}
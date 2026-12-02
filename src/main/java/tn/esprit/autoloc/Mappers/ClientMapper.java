package tn.esprit.autoloc.Mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.DTO.ClientRequestDto;
import tn.esprit.autoloc.DTO.ClientResponseDto;
import tn.esprit.autoloc.Entities.Client;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    // dateInscription est obligatoire en base (nullable = false) : on la fixe à la date du jour
    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "numPermis", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "dateInscription", expression = "java(java.time.LocalDate.now())")
    Client toEntity(ClientRequestDto dto);

    // l'entité s'appelle idClient, le DTO s'appelle id
    @Mapping(source = "idClient", target = "id")
    ClientResponseDto toResponseDto(Client client);
}
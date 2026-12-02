package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.Entities.Client;
import tn.esprit.autoloc.DTO.ClientRequestDto;
import tn.esprit.autoloc.DTO.ClientResponseDto;
import java.util.List;
import java.util.Set;
public interface IClient {
    Client ajouterClient(Client client);
    void supprimerClient(Long id);
    Client modifierClient(Client client);
    List<Client> recupererClients();
    Set<Client> findClients();
    Client recupererClienByid(Long id);
    ClientResponseDto creerClient(ClientRequestDto dto);
    ClientResponseDto consulterClient(Long id);
}
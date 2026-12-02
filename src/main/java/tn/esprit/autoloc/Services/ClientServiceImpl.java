package tn.esprit.autoloc.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autoloc.DTO.ClientResponseDto;
import tn.esprit.autoloc.Entities.Client;
import tn.esprit.autoloc.Mappers.ClientMapper;
import tn.esprit.autoloc.Repositories.ClientRepository;
import tn.esprit.autoloc.DTO.ClientRequestDto;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClient {
    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public Client ajouterClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public void supprimerClient(Long id) {
        clientRepository.deleteById(id);
    }

    @Override
    public List<Client> recupererClients() {
        return clientRepository.findAll();
    }

    @Override
    public Set<Client> findClients() {
        return new HashSet<>(clientRepository.findAll());
    }

    @Override
    public Client recupererClienByid(Long id) {
        return clientRepository.findById(id).orElseThrow();
    }

    @Override
    public Client modifierClient(Client client) {
        if (clientRepository.existsById(client.getIdClient())) {
            return clientRepository.save(client);
        }
        throw new RuntimeException("Client introuvable avec l'id : " + client.getIdClient());
    }

    @Override
    public ClientResponseDto creerClient(ClientRequestDto dto) {
        Client client = clientMapper.toEntity(dto);
        Client saved = clientRepository.save(client);
        return clientMapper.toResponseDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public ClientResponseDto consulterClient(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Client introuvable avec l'id : " + id));
        return clientMapper.toResponseDto(client);
    }
}
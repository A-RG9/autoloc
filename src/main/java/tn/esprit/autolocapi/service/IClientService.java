package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Client;
import tn.esprit.autolocapi.dto.ClientRequestDto;
import tn.esprit.autolocapi.dto.ClientResponseDto;

import java.util.List;

public interface IClientService {

    public Client ajouterClient(Client client);

    public Client modifierClient(Client client);

    public Client getClientById(Long id);

    public List<Client> getAllClients();

    public void supprimerClientById(Long client);

    ClientResponseDto addClient(ClientRequestDto dto);

    ClientResponseDto getClientById2(Long id);
}

package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.Dto.ClientRequestDto;
import tn.esprit.autoloc.Dto.ClientResponseDto;

import java.util.List;

public interface IClientService {
    ClientResponseDto creerClient(ClientRequestDto dto);
    ClientResponseDto consulterClient(Long id);

    Client ajouterClient(Client client);
    Client modifierClient(Client client);
    Client afficherClientById(Long id);
    List<Client> afficherAllClient();
    void supprimerClient(Long id);
}

package tn.esprit.wesleti_walaeddine_4.services;

import tn.esprit.wesleti_walaeddine_4.domaine.Client;

import java.util.List;

public interface IClientService {

    Client create(Client client);

    Client findById(Long id);

    List<Client> findAll();

    Client update(Long id, Client client);

    void deleteById(Long id);
}

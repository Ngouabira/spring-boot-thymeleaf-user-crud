package com.ecpi.cours_spring_2.service;

import com.ecpi.cours_spring_2.model.Client;
import com.ecpi.cours_spring_2.repository.ClientRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService {

    private ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public List<Client> findAll(){
        return clientRepository.findAll();
    }

    public Client create(Client client){
        return clientRepository.save(client);
    }

    public Client update(Client client){
        return clientRepository.save(client);
    }

    public void delete(Long id){
         clientRepository.deleteById(id);
    }

    public Optional<Client> find(Long id){
        return clientRepository.findById(id);
    }

}

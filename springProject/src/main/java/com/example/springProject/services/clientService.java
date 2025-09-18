package com.example.springProject.services;

import com.example.springProject.entity.client;
import com.example.springProject.repositories.clientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class clientService {
    private final clientRepository ClientRepository;


    public List<client> getAllClient(){
        return  ClientRepository.findAll();
    }

    public client getByIdClient(int id){
        return  ClientRepository.findById(id).get();
    }

    public void addClient(client c){
        ClientRepository.save(c);
    }

    public String deleteClient(int id){
        if(ClientRepository.existsById(id))
        {
            client c=ClientRepository.findById(id).get();
            ClientRepository.deleteById(id);
            return c.getFirst_name()+" deleted";
        }
        return  "the client dont exist";
    }
}

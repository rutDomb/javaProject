package com.example.springProject.controllers;

import com.example.springProject.entity.client;
import com.example.springProject.repositories.clientRepository;
import com.example.springProject.services.clientService;
import lombok.RequiredArgsConstructor;
import org.hibernate.mapping.List;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/clientController")
public class clientController {
    private final clientService ClientService;

    @GetMapping("/getAll")
    public List<client> getAll(){
        return ClientService.getAllClient();
    }


    @GetMapping("/get/{id}")
    public client getByIdClient(@PathVariable int id){
        return ClientService.getByIdClient(id);
    }

    @PostMapping("/addClient")
    public void addClient(@RequestBody client c){
         ClientService.addClient(c);
    }

    @DeleteMapping("/deleteClient/{id}")
    public void deleteClient(@PathVariable int id){
        ClientService.deleteClient(id);
    }


}

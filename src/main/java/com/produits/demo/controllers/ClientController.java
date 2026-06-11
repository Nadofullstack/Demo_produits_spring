package com.produits.demo.controllers;

import com.produits.demo.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("clients")
public class ClientController {

    privae ClientService clientService;
                        
    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }


    @GetMapping("")
    public List<ClientResponseDto> getClient() {
        return clientService.findAll();
    }

    @PostMapping("")
    public ClientResponseDto save(@RequestBody() ClientResponseDto clientResponseDto) {
        return clientService.save(clientResponseDto);
    }


    // @Autowired
    // @Qualifier("impl2")
    // private ClientService clientService;
}
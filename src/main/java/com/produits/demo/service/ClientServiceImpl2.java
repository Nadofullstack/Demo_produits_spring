package com.produits.demo.service;
 import com.produits.demo.dto.ClientRequestDto;
 import com.produits.demo.dto.ClientResponseDto;
 import org.springframework.stereotype.Service;

@Service("impl2")
public class ClientServiceImpl2 implements ClientService {

    @Override
    public ClientResponseDto save(ClientRequestDto clienRequestDto) {
        return null;
    }

    @Override
    public ClientResponseDto findById(Integer id) {
        return null;
    }

    @Override
    public ClientResponseDto findByNom(String nom) {
        return null;
    }

    @Override
    public public void delete (Integer id) {

    }
}
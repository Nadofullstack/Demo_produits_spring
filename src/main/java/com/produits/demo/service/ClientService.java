package com.produits.demo.service;


import com.produits.demo.dto.ClientRequestDto;
import com.produits.demo.dto.ClientResponseDto;

public interface ClientService {

    ClientResponseDto save(ClientRequestDto clientRequestDto);

    ClientResponseDto findById(Integer id);

    ClientResponseDto findByNom(String nom);

   void delete(Integer id);

   ClientResponseDto update(ClientRequestDto clientRequestDto, Integer id );

   List<ClientRequestDto> findAll();
}
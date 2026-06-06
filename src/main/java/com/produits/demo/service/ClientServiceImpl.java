package com.produits.demo.service;

import com.produits.demo.dto.ClientRequestDto;
import com.produits.demo.dto.ClientResponseDto;
import org.springframework.stereotype.Service;
import org.modelMapper.ModelMapper;

@Service()
public class ClientServiceImpl implements ClientService {
    private ClientDoa clientDao;
    private ModelMapper modelMapper;

    public ClientServiceImpl(ClientDao, ModelMapper modelMapper) {
        this.clientDao = clientDao;
        this.modelMapper = modelMapper;
    }

    @Override
    public ClientResponseDto save(ClientRequestDto clientRequestDto) {
        ClientEntity clientEntity = modelMapper.map(clientRequestDto, ClientEntity.class);
        ClientEntity saved = clientDao.save(clientEntity);
        return modelMapper.map(saved, ClientResponseDto.class);
    }

    @Override
    public ClientResponseDto findById(Integer id) {
        ClientEntity clientEntity = clientDao.findById(id).orElseThrow(()->new RuntimeException("Client not found"))
        return modelMapper.map(clientEntity, ClientResponseDto.class)
    }

    @Override
    public ClientResponseDto findByNom(String nom) {
        return null;
    }

    @Override
    public void delete(Integer id) {

    }

    @Override
    public ClientResponseDto update(ClientRequestDto clientRequestDto, Integer id) {
        return null;
    }

}
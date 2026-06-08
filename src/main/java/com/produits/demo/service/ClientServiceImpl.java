package com.produits.demo.service;

import com.produits.demo.dto.ClientRequestDto;
import com.produits.demo.dto.ClientResponseDto;
import org.springframework.stereotype.Service;
import org.modelMapper.ModelMapper;
import java.util.*;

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
        ClientEntity clientEntity = clientDao.findById(id).orElseThrow(()->new RuntimeException("Client not found"));
        return modelMapper.map(clientEntity, ClientResponseDto.class);
    }

    @Override
    public ClientResponseDto findByNom(String nom) {
        ClientEntity clientEntity = clientDao.findByNom(nom); 
        return modelMapper.map(clientEntity, ClientResponseDto.class);
    }

    @Override
    public void delete(Integer id) {
        clientDao.deleteById(id);
        // ClientEntity clientEntity = clientDao.findById(id).get();
        // clientDao.delete(clientEntity);
 
    }

    @Override
    public ClientResponseDto update(ClientRequestDto clientRequestDto, Integer id) {
        Optional<ClientEntity> clientEntity = clientDao.findById(id);
      if(clientEntity.isPresent()) {
        ClientEntity clientEntity = modelMapper.map(clientRequestDto, ClientEntity.class);
        clientEntity.setId(id);
         ClientEntity updated = clientDao.save(clientEntity);
         return modelMapper.map(updated, ClientResponseDto.class);
      }else{
        throw new NotFoundException("Client not found");
      }
    }

    @Override
    public List<ClientRequestDto> findAll() {
        return clientDao.findAll().stream()
                .map(el-> modelMapper.map(el, ClientRequestDto.class))
                .collect(Collectors.toList());
    }

}
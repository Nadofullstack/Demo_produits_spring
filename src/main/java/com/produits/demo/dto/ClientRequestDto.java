package com.produits.demo.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class ClientRequestDto{
    private String nom;
    private String prenom;
    private String telephone;
}
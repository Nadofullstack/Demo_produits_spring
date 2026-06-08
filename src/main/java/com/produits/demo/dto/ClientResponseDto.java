package com.produits.demo.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClientResponseDto {

    private Integer id;
    private String nom;
    private String prenom;
    private String telephone;
}
package com.produits.demo.models;

import java.io.*;

import jakarta.annotation.*;
import lombok.*;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;

import java.io.*;

@Entity 
@Table(name = "clients")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClientEntity implements Serializable{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    @Column(name = "client_telephone")
    private String telephone;

    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    
    private List<FactureEntity> factures;


}

package com.produits.demo.models;

import jakarta.persistence.*;
import lombok.*;
import java.io.*;
import java.sql.Date;
import java.util.List;


@Entity
@Table(name = "factures")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class FactureEntity implements Serializable {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)

    private Integer id;

    @Column(nullable = false)
    private String ref;

    @Column(nullable = false, name = "date_creation_facture")
    private Date date;


    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private ClientEntity client;
     

    @OneToMany(mappedBy = "facture", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<LigneFactureEntity> factureEntities;
}

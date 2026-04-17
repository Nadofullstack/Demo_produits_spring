package com.produits.demo.models;

import java.io.*;
import java.util.*;

import jakarta.annotation.*;
import jakarta.persistence.*;
import lombok.*;

public class LigneFactureKey implements Serializable{
    

    private static final long serialVersionUID = 4722352116317893282L;
     @Column(name = "facture_id")
     private Integer factureId;
     @Column(name = "produit_id")
     private Integer produitId;
    
}
package com.produits.demo.models;

import jakarta.persistence.*;
import java.io.*;
import lombok.*;

 @Entity
 @Table(name = "profiles")
 @AllArgsConstructor
 @NoArgsConstructor
 @Data
public class UserProfile implements Serializable {

   @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer profileId;

   private String avatar;

   private String telephone;

   @OneToOne
   @JoinColumn(name = "user_id")
   private UserEntity user;
 
   
}
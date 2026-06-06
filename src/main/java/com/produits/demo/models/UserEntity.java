package com.produits.demo.models;

import java.util.*;
import jakarta.persistence.*;
import java.io.*;
import lombok.*;
@Entity
@Table(name = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer userId;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;


    @ManyToMany()
    @JoinTable(name = "user_roles", joinColumns = @JoinColumn(name = "userId"),
    inverseJoinColumns = @JoinColumn(name = "roleId")
    
    )
    private List<RoleEntity> roles;
    @OneToOne( mappedBy = "user" , cascade = CascadeType.ALL.fetch = FetchType.LAZY);
    private UserProfile profile;

  
}
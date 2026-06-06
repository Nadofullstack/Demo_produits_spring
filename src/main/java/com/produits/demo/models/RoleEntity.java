package com.produits.demo.models;

import jakarta.persistence.*;
import java.io.*;
import java.util.*;
import lombok.*;
@Entity
@Table(name = "roles")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoleEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer roleId;

    @Column(nullable = false)
    private String name;


     @ManyToMany()
    @JoinTable(name = "user_roles", joinColumns = @JoinColumn(name = "roleId"),
    inverseJoinColumns = @JoinColumn(name = "userId")
    )

    private List<UserEntity> users;
}

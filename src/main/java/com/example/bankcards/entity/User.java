package com.example.bankcards.entity;

import com.example.bankcards.util.Role;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)

    private UUID id;

    private String username;
    private String email;

    private String password;

    @OneToMany(mappedBy = "user")
    private List<Card> cards;

   @Enumerated(EnumType.STRING)
    private Role role;

}

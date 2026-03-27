package com.example.jwtapp.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstname;

    private String lastname;



    @Column(unique = true)
    private String email;

    private String password;

    private Integer age;

    private String role = "USER";

}
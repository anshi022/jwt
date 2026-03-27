package com.example.jwtapp.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String branch;

    private String department;

    private String rollno;

    @OneToOne
    @JoinColumn(name="user_id")
    private User user;

}
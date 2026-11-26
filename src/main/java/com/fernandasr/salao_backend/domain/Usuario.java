package com.fernandasr.salao_backend.domain;

import jakarta.persistence.*;

@Entity
@Table(name="usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String nome;

    @Column(name="login", nullable=false, unique=true)
    String login;

    String senha;

    @Enumerated(EnumType.STRING)
    Papel papel;
}

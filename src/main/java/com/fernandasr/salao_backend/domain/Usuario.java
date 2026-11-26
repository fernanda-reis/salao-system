package com.fernandasr.salao_backend.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name="usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Column(name="login", nullable=false, unique=true)
    private String login;

    private String senha;

    @Enumerated(EnumType.STRING)
    private Papel papel;
}

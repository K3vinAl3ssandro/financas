package com.example.financas.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "transacoes")
public class Transacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descricao;
    private Double valor;
    private String categoria;
    private LocalDate data;
    
    private String tipo; 

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;
}
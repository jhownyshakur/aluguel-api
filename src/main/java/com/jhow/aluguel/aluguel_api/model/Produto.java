package com.jhow.aluguel.aluguel_api.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nome;
    private String descricao;
    private Double precoAluguel;
    private Integer estoque;
    @Column(columnDefinition = "TEXT")
    private String imagemUrl;
}
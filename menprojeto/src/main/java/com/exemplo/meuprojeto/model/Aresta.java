package com.exemplo.meuprojeto.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "aresta")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Aresta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private double comprimento;
    private double largura;
    private double altura;
    private boolean temJanela;
    private double alturaJanela;
    private double comprimentoJanela;
    private boolean temPorta;
    private double alturaPorta;
    private double comprimentoPorta;

    @ManyToOne
    @JoinColumn(name = "vertice_origem_id")
    private Vertice verticeOrigem;

    @ManyToOne
    @JoinColumn(name = "vertice_destino_id")
    private Vertice verticeDestino;
}
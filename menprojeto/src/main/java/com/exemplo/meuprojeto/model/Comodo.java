package com.exemplo.meuprojeto.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;

@Entity
@Table(name = "comodo")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Comodo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private double largura;
    private double comprimento;
    private double altura;

    @ManyToMany
    @JoinTable(
            name = "comodo_aresta",
            joinColumns = @JoinColumn(name = "comodo_id"),
            inverseJoinColumns = @JoinColumn(name = "aresta_id")
    )
    private List<Aresta> paredes;
}
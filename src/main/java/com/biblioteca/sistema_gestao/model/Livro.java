package com.biblioteca.sistema_gestao.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    // Regra de Negócio: Campo para controlar disponibilidade [cite: 31, 32]
    private boolean disponivel = true;

    // Relacionamento 1:N: Muitos livros para um autor [cite: 26]
    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Autor autor;
}

package com.biblioteca.sistema_gestao.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    // Relacionamento 1:N exigido pelo projeto: Um autor para vários livros
    @OneToMany(mappedBy = "autor")
    private List<Livro> livros;
}

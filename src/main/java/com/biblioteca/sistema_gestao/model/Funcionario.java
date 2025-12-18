package com.biblioteca.sistema_gestao.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
public class Funcionario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String cargo;

    // Relacionamento 1:N com Empréstimo 
    @OneToMany(mappedBy = "funcionario")
    private List<Emprestimo> emprestimos;
}

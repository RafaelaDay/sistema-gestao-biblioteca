package com.biblioteca.sistema_gestao.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String cpf;

    // Relacionamento 1:N com Empréstimo 
    @OneToMany(mappedBy = "usuario")
    private List<Emprestimo> emprestimos;
}

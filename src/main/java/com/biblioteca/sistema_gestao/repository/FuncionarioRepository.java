package com.biblioteca.sistema_gestao.repository;

import com.biblioteca.sistema_gestao.model.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> { }

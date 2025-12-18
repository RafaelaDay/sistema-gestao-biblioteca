package com.biblioteca.sistema_gestao.repository;

import com.biblioteca.sistema_gestao.model.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> { }

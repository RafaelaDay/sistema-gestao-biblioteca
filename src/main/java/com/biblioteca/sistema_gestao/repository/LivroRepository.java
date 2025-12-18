package com.biblioteca.sistema_gestao.repository;

import com.biblioteca.sistema_gestao.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> { }

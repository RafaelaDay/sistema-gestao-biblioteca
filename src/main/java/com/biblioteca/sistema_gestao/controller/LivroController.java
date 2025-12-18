package com.biblioteca.sistema_gestao.controller;

import com.biblioteca.sistema_gestao.model.Livro;
import com.biblioteca.sistema_gestao.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/livros")
public class LivroController {
    @Autowired
    private LivroRepository repository;

    @GetMapping
    public List<Livro> listar() { return repository.findAll(); }

    @PostMapping
    public Livro salvar(@RequestBody Livro livro) { return repository.save(livro); }
}

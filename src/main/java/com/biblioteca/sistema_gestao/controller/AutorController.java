package com.biblioteca.sistema_gestao.controller;

import com.biblioteca.sistema_gestao.model.Autor;
import com.biblioteca.sistema_gestao.repository.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/autores")
public class AutorController {
    @Autowired
    private AutorRepository repository;

    @GetMapping
    public List<Autor> listar() { return repository.findAll(); }

    @PostMapping
    public Autor salvar(@RequestBody Autor autor) { return repository.save(autor); }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) { repository.deleteById(id); }
}
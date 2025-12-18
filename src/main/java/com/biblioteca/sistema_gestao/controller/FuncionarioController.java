package com.biblioteca.sistema_gestao.controller;

import com.biblioteca.sistema_gestao.model.Funcionario;
import com.biblioteca.sistema_gestao.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/funcionarios")
public class FuncionarioController {
    @Autowired
    private FuncionarioRepository repository;

    @GetMapping
    public List<Funcionario> listar() { return repository.findAll(); }

    @PostMapping
    public Funcionario salvar(@RequestBody Funcionario funcionario) { return repository.save(funcionario); }
}

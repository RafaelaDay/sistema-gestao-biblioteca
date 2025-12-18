package com.biblioteca.sistema_gestao.controller;

import com.biblioteca.sistema_gestao.model.Usuario;
import com.biblioteca.sistema_gestao.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioRepository repository;

    @GetMapping
    public List<Usuario> listar() { return repository.findAll(); }

    @PostMapping
    public Usuario salvar(@RequestBody Usuario usuario) { return repository.save(usuario); }
}

package com.biblioteca.sistema_gestao.controller;

import com.biblioteca.sistema_gestao.model.Emprestimo;
import com.biblioteca.sistema_gestao.service.EmprestimoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/emprestimos")
public class EmprestimoController {

    @Autowired
    private EmprestimoService emprestimoService;

    @PostMapping
    public Emprestimo criar(@RequestBody Emprestimo emprestimo) {
        return emprestimoService.realizarEmprestimo(emprestimo);
    }

    @PutMapping("/{id}/devolucao")
    public void devolver(@PathVariable Long id) {
        emprestimoService.devolverLivros(id);
    }
}

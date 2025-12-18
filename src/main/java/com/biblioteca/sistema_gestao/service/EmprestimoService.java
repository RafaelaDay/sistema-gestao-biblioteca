package com.biblioteca.sistema_gestao.service;

import com.biblioteca.sistema_gestao.model.Emprestimo;
import com.biblioteca.sistema_gestao.model.Livro;
import com.biblioteca.sistema_gestao.repository.EmprestimoRepository;
import com.biblioteca.sistema_gestao.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmprestimoService {

    @Autowired
    private EmprestimoRepository emprestimoRepository;

    @Autowired
    private LivroRepository livroRepository;

    public Emprestimo realizarEmprestimo(Emprestimo emprestimo) {
        // REGRA 1: Validar se o usuário já tem 3 livros emprestados [cite: 30]
        if (emprestimo.getUsuario().getEmprestimos().size() >= 3) {
            throw new RuntimeException("Usuário já possui o limite de 3 livros emprestados!");
        }

        // REGRA 2: Mudar status do livro para 'false' (indisponível) [cite: 31]
        for (Livro livro : emprestimo.getLivros()) {
            livro.setDisponivel(false);
            livroRepository.save(livro);
        }

        return emprestimoRepository.save(emprestimo);
    }

    public void devolverLivros(Long emprestimoId) {
        Emprestimo emprestimo = emprestimoRepository.findById(emprestimoId)
                .orElseThrow(() -> new RuntimeException("Empréstimo não encontrado"));

        // REGRA 3: Ao devolver, mudar status para 'true' (disponível) [cite: 32]
        for (Livro livro : emprestimo.getLivros()) {
            livro.setDisponivel(true);
            livroRepository.save(livro);
        }
    }
}

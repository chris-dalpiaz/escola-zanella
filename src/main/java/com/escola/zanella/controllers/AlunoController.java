package com.escola.zanella.controllers;

import com.escola.zanella.entities.Aluno;
import com.escola.zanella.repository.AlunoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alunos")
public class AlunoController {
    private final AlunoRepository alunoRepository;

    public AlunoController(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    @GetMapping
    public List<Aluno> listar() {
        return this.alunoRepository.findAll();
    }

    @GetMapping("/{idAluno}")
    public Aluno buscarAluno(@PathVariable Integer idAluno) {
        return this.alunoRepository.findById(idAluno).get();
    }

    @PostMapping
    public Aluno criarAluno(@RequestBody Aluno aluno) {
        this.alunoRepository.save(aluno);
        return aluno;
    }

    @PutMapping("/{idAluno}")
    public Aluno alterarAluno(
            @PathVariable Integer idAluno,
            @RequestBody Aluno aluno
    ) {
        Aluno alterar = this.alunoRepository.findById(idAluno).get();

        alterar.setNome(aluno.getNome());
        alterar.setTurma(aluno.getTurma());

        this.alunoRepository.save(alterar);

        return alterar;
    }

    @DeleteMapping("/{idAluno}")
    public Aluno removerAluno(@PathVariable Integer idAluno) {
        Aluno aluno = this.alunoRepository.findById(idAluno).get();

        this.alunoRepository.deleteById(idAluno);

        return aluno;
    }
}

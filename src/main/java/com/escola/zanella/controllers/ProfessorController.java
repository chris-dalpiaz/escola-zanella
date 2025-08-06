package com.escola.zanella.controllers;

import com.escola.zanella.entities.Professor;
import com.escola.zanella.repository.ProfessorRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/professores")
public class ProfessorController {
    private final ProfessorRepository professorRepository;

    public ProfessorController(ProfessorRepository professorRepository) {
        this.professorRepository = professorRepository;
    }

    @GetMapping
    public List<Professor> listar() {
        return this.professorRepository.findAll();
    }

    @GetMapping("/{idProfessor}")
    public Professor buscarProfessor(@PathVariable Integer idProfessor) {
        return this.professorRepository.findById(idProfessor).get();
    }

    @PostMapping
    public Professor criarProfessor(@RequestBody Professor professor) {
        this.professorRepository.save(professor);
        return professor;
    }

    @PutMapping("/{idProfessor}")
    public Professor alterarProfessor(
            @PathVariable Integer idProfessor,
            @RequestBody Professor professor
    ) {
        Professor alterar = this.professorRepository.findById(idProfessor).get();

        alterar.setNome(professor.getNome());

        this.professorRepository.save(alterar);

        return alterar;
    }

    @DeleteMapping("/{idProfessor}")
    public Professor removerProfessor(@PathVariable Integer idProfessor) {
        Professor professor = this.professorRepository.findById(idProfessor).get();

        this.professorRepository.deleteById(idProfessor);

        return professor;
    }
}

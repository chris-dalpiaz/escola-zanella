package com.escola.zanella.controllers;

import com.escola.zanella.entities.Turma;
import com.escola.zanella.entities.TurmaProfessor;
import com.escola.zanella.repository.ProfessorRepository;
import com.escola.zanella.repository.TurmaProfessorRepository;
import com.escola.zanella.repository.TurmaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/turmas")
public class TurmaController {

    private final TurmaRepository turmaRepository;
    private final TurmaProfessorRepository turmaProfessorRepository;
    private final ProfessorRepository professorRepository;

    public TurmaController(
            TurmaRepository turmaRepository,
            ProfessorRepository professorRepository,
            TurmaProfessorRepository turmaProfessorRepository
    ) {
        this.turmaRepository = turmaRepository;
        this.professorRepository = professorRepository;
        this.turmaProfessorRepository = turmaProfessorRepository;
    }

    // ------------------- CRUD de Turma -------------------

    @GetMapping
    public List<Turma> listar() {
        return turmaRepository.findAll(); // Lista todas as turmas
    }

    @GetMapping("/{idTurma}")
    public Turma buscarTurma(@PathVariable Integer idTurma) {
        return turmaRepository.findById(idTurma).orElse(null); // Busca uma turma pelo ID
    }

    @PostMapping
    public Turma criarTurma(@RequestBody Turma turma) {
        return turmaRepository.save(turma); // Cria uma nova turma
    }

    @PutMapping("/{idTurma}")
    public Turma alterarTurma(@PathVariable Integer idTurma, @RequestBody Turma turma) {
        Turma turmaExistente = turmaRepository.findById(idTurma).orElse(null);
        if (turmaExistente != null) {
            turmaExistente.setNome(turma.getNome());
            return turmaRepository.save(turmaExistente); // Atualiza a turma
        }
        return null;
    }

    @DeleteMapping("/{idTurma}")
    public Turma removerTurma(@PathVariable Integer idTurma) {
        Turma turma = turmaRepository.findById(idTurma).orElse(null);
        if (turma != null) {
            turmaRepository.delete(turma); // Remove a turma
        }
        return turma;
    }

    // ------------------- Relacionamento Turma-Professor -------------------

    @GetMapping("/{idTurma}/professores")
    public List<TurmaProfessor> listarProfessores(@PathVariable Integer idTurma) {
        return turmaProfessorRepository.findByTurmaId(idTurma); // Lista os professores da turma
    }

    @GetMapping("/{idTurma}/professores/{idProfessor}")
    public TurmaProfessor buscarProfessor(@PathVariable Integer idTurma, @PathVariable Integer idProfessor) {
        return turmaProfessorRepository.findByTurmaIdAndProfessorId(idTurma, idProfessor); // Busca o relacionamento
    }

    @PostMapping("/{idTurma}/professores")
    public TurmaProfessor criarTurmaProfessor(@PathVariable Integer idTurma, @RequestBody TurmaProfessor turmaProfessor) {
        Turma turma = turmaRepository.findById(idTurma).orElse(null);
        if (turma != null) {
            turmaProfessor.setTurma(turma);
            return turmaProfessorRepository.save(turmaProfessor); // Cria o relacionamento
        }
        return null;
    }

    @PutMapping("/{idTurma}/professores/{idProfessor}")
    public TurmaProfessor editarTurmaProfessor(
            @PathVariable Integer idTurma,
            @PathVariable Integer idProfessor,
            @RequestBody TurmaProfessor turmaProfessor
    ) {
        TurmaProfessor existente = turmaProfessorRepository.findByTurmaIdAndProfessorId(idTurma, idProfessor);
        if (existente != null) {
            existente.setTurma(turmaProfessor.getTurma());
            existente.setProfessor(turmaProfessor.getProfessor());
            return turmaProfessorRepository.save(existente); // Atualiza o relacionamento
        }
        return null;
    }

    @DeleteMapping("/{idTurma}/professores/{idProfessor}")
    public void removerTurmaProfessor(@PathVariable Integer idTurma, @PathVariable Integer idProfessor) {
        TurmaProfessor turmaProfessor = turmaProfessorRepository.findByTurmaIdAndProfessorId(idTurma, idProfessor);
        if (turmaProfessor != null) {
            turmaProfessorRepository.delete(turmaProfessor); // Remove o relacionamento
        }
    }
}

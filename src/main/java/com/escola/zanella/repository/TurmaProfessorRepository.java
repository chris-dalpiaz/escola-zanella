package com.escola.zanella.repository;

import com.escola.zanella.entities.TurmaProfessor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TurmaProfessorRepository extends JpaRepository<TurmaProfessor,Integer> {

    List<TurmaProfessor> findByTurmaId(Integer turmaId);


    TurmaProfessor findByTurmaIdAndProfessorId(Integer idTurma, Integer idProfessor);
}


package com.escola.zanella.repository;

import com.escola.zanella.entities.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository  extends JpaRepository<Aluno, Integer> {
}

package com.cademia.academiaAPI.repository;

import com.cademia.academiaAPI.entity.Aluno;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlunoRepository extends JpaRepository<Aluno, String> {
    List<Aluno> findByNomeContainingIgnoreCase(String nome);
    boolean existsByCpf(String cpf);

}

package com.cademia.academiaAPI.service;

import com.cademia.academiaAPI.component.validators.CepValidator;
import com.cademia.academiaAPI.component.validators.CpfValidator;
import com.cademia.academiaAPI.component.validators.IdadeValidator;
import com.cademia.academiaAPI.entity.Aluno;
import com.cademia.academiaAPI.repository.AlunoRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class AlunoService {

    private final AlunoRepository repository;
    private final IdadeValidator validarIdade ;
    private final CpfValidator cpfValidator;
    private final CepValidator cepValidator;

    public AlunoService(AlunoRepository repository, IdadeValidator validarIdade, CpfValidator cpfValidator, CepValidator cepValidator) {
        this.repository = repository;
        this.validarIdade = validarIdade;
        this.cpfValidator = cpfValidator;
        this.cepValidator = cepValidator;
    }

    public void salvarAluno(Aluno aluno){
        validarIdade.validadorIdade(aluno.getDataNascimento());
        cpfValidator.validarCpf(aluno.getCpf());
        cepValidator.validarCep(aluno.getCep());
        repository.save(aluno);
    }


    public Aluno buscarAlunoPorId(String id){
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

    }

    public List<Aluno> listAlunos(){
       return repository.findAll();
    }

    public void deletarPorId(String id){
        repository.deleteById(id);
    }

    public void atualizarAluno(Aluno alunoAtualizado, String id){
        alunoAtualizado.setId(id);
        repository.save(alunoAtualizado);
    }

    public List<Aluno> buscarNome(String nome){
        return repository.findByNomeContainingIgnoreCase(nome);
    }
}

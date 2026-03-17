package com.cademia.academiaAPI.component.validators;

import com.cademia.academiaAPI.repository.AlunoRepository;
import com.cademia.academiaAPI.service.CpfService;
import org.springframework.stereotype.Component;

@Component

public class CpfValidator {

    private final AlunoRepository repository;
    private final CpfService cpfService;

    CpfValidator(AlunoRepository repository, CpfService cpfService){
        this.repository = repository;
        this.cpfService = cpfService;
    }

    public void validarCpf(String cpf){
        if (cpf == null || cpf.isEmpty() || !validarQuantidadeDigitios(cpf) || cpf.isBlank()){
            throw new RuntimeException("CPF inválido");
        }

        verificarExisteCpf(cpf);
        cpfService.buscarCpfService(cpf);


    }

    public boolean validarQuantidadeDigitios(String cpfAluno){
       int contador = 0;

       for(Character digito : cpfAluno.toCharArray()){
           contador++;
       }
       if(contador != 11){
           throw new RuntimeException("Quantidade do CPF difrente de 11");
       }

       return true;
    }

    public void verificarExisteCpf(String cpf){
        if(repository.existsByCpf(cpf)){
            throw new RuntimeException("CPF já cadastrado");
        }
    }
}

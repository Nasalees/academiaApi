package com.cademia.academiaAPI.component.validators;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.Period;

@Component
public class IdadeValidator {

    public void validadorIdade(LocalDate dataNascimento) {
        int idade = Period.between(dataNascimento, LocalDate.now()).getYears();
        if(idade < 16){
            throw new IllegalArgumentException("Idade miníma 16 anos");
        }
    }
}

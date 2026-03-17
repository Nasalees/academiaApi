package com.cademia.academiaAPI.component.validators;

import com.cademia.academiaAPI.service.CepService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class CepValidator {

    private final CepService cepService;

    public void validarCep(String cep){
        if(cep == null || cep.isBlank()){
            throw new RuntimeException("CEP não pode ser vazio");
        }
        cepService.buscarCepService(cep);
    }
}

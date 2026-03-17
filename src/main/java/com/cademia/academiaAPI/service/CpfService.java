package com.cademia.academiaAPI.service;

import com.cademia.academiaAPI.component.client.CpfApiClient;
import com.cademia.academiaAPI.dto.CpfResponde;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CpfService {

    private final CpfApiClient cpfApiClient;

    public CpfResponde buscarCpfService(String cpf){

        CpfResponde cpfResponde = cpfApiClient.buscarCpf(cpf);

        if(cpfResponde == null || Boolean.TRUE.equals(cpfResponde.getErro())){
            throw new RuntimeException("CPF inválido");
        }
        return cpfResponde;
    }

}

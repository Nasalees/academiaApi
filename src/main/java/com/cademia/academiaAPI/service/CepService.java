package com.cademia.academiaAPI.service;

import com.cademia.academiaAPI.component.client.CepApiClient;
import com.cademia.academiaAPI.dto.CepResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CepService {

    private final CepApiClient cepApiClient;

    public CepResponse buscarCepService(String cep){

        CepResponse response = cepApiClient.buscarCep(cep);
        if(response == null || Boolean.TRUE.equals(response.getErro())){
            throw new RuntimeException("CEP inválido");
        }
        return response;
    }
}

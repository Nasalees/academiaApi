package com.cademia.academiaAPI.component.client;

import com.cademia.academiaAPI.dto.CepResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@AllArgsConstructor
public class CepApiClient {

//    private final RestTemplate restTemplate;

    public CepResponse buscarCep(String cep){
        String url = "https://viacep.com.br/ws/" + cep + "/json/";

        RestTemplate restTemplate = new RestTemplate();

//      return restTemplate.getForObject(url, CepResponse.class);
        return restTemplate.getForEntity(url, CepResponse.class).getBody();
    }
}

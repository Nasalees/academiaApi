package com.cademia.academiaAPI.component.client;

import com.cademia.academiaAPI.config.EnvConfig;
import com.cademia.academiaAPI.dto.CpfResponde;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class CpfApiClient {
    private final String token = EnvConfig.get("CPF_API_TOKEN");
    
    public CpfResponde buscarCpf(String cpf){

        String url = "https://api.invertexto.com/v1/validator?token=" + token + "&value=" + cpf;
//        "https://api.invertexto.com/v1/validator?token=25043%7C9Goukvvd4cDfspmBKg1zJ7vyLPDvTZNX&value=" + cpf + "&type=cpf";


        RestTemplate restTemplate = new RestTemplate();

        return restTemplate.getForEntity(url, CpfResponde.class).getBody();
    }
}

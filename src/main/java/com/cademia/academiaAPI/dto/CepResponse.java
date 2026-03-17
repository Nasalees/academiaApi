package com.cademia.academiaAPI.dto;

import lombok.Data;
import org.springframework.context.annotation.Scope;
import org.springframework.web.context.WebApplicationContext;

@Data

//Essa classe é a q vai receber a resposta da API;
public class CepResponse {

    private String cep;
    private String logardouro;
    private String complemento;
    private String estado;
    private String bairro;
    private String localidade;
    private String uf;
    private Boolean erro;

}

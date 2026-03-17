package com.cademia.academiaAPI.component.builder;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Scope("prototype")
public class TreinoBuilder {
    //Cada usuário vai ter sua própria lista de treino;
    List<String> listaTreino= new ArrayList<>();



}

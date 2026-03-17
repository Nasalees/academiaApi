package com.cademia.academiaAPI.entity.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum AtivoDesativo {

    ATIVO(true),
    DESATIVADO(false);

    private boolean ativo;


    AtivoDesativo(boolean ativo){
        this.ativo = ativo;
    }
}

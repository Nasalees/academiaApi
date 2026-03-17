package com.cademia.academiaAPI.entity.enums;

public enum Plano {

    BASIC("Basico"),
    PLUS("Plus"),
    PRO("Pro");

    private String tipoPlano;

    Plano (String tipoPlano){
    this.tipoPlano = tipoPlano;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String isAtivo(){
        return this.tipoPlano;
    }
}

package com.cademia.academiaAPI.dto;

import lombok.Data;

@Data
public class CpfResponde {
    private Boolean valid;
    private String formatted;
    private Boolean erro;
}

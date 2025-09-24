package br.com.sistema.api.domain.enums;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum YesNoEnum {

    YES('S'),
    NO('N');

    private Character indicador;

    public Character getIndicador(){
        return indicador;
    }
}

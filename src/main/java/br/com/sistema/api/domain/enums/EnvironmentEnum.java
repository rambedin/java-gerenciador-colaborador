package br.com.sistema.api.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum EnvironmentEnum {

    LOCAL("sandbox"),
    DEV("development"),
    HOMOL("homologation"),
    PROD("production");

    private String environment;
}

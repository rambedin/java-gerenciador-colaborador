package br.com.sistema.api.adapter.out.file;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum FileAdapterOutFileEnum {

    CSV("text/csv; charset=utf-8", ".csv"),
    XLSX("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet; charset=utf-8", ".xlsx"),
    JSON("application/json", ".json");

    private String contentType;
    private String extension;
}
package br.com.sistema.api.domain.models.colaborador.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ColaboradorStatusEnum {
	
	ATIVO("001"), 
	FERIAS("002"), 
	LICENSA("003"), 
	DESLIGADO("004");
	
	private String codigo;
}

package br.com.sistema.api.adapter.in.web.colaborador;

import org.springframework.stereotype.Component;

import br.com.sistema.api.domain.models.cargo.CargoDomain;
import br.com.sistema.api.domain.models.colaborador.ColaboradorDomain;

@Component
public class ColaboradorMapper {

	/*
	 * toDomain
	 */
	public ColaboradorDomain toDomain(ColaboradorRequest request) {
		return ColaboradorDomain.builder()
				.funcional(request.getFuncional())
				.cargo(CargoDomain.builder()
						.codigo(request.getCargo())
						.build())
				.build();
	}
}

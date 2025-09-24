package br.com.sistema.api.application.port.inbound;

import br.com.sistema.api.domain.models.colaborador.ColaboradorDomain;

public interface AdmiteColaboradorUseCase {
	public void admitir(ColaboradorDomain domain);
}
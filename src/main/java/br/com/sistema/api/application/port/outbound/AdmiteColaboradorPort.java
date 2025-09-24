package br.com.sistema.api.application.port.outbound;

import br.com.sistema.api.domain.models.colaborador.ColaboradorDomain;

public interface AdmiteColaboradorPort {
	public void admitir(ColaboradorDomain domain);
}

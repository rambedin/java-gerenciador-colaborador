package br.com.sistema.api.application.port.outbound;

import br.com.sistema.api.application.exception.colaborador.ColaboradorNotFoundException;
import br.com.sistema.api.domain.models.colaborador.ColaboradorDomain;

public interface BuscaColaboradorPort {
	public ColaboradorDomain buscar(String funcional) throws ColaboradorNotFoundException;
}

package br.com.sistema.api.application.port.outbound;

import br.com.sistema.api.domain.models.colaborador.ColaboradorDomain;

public interface EnviarColaboradorLogPort {
    void enviar(ColaboradorDomain colaborador, String authorizationToken) throws Exception;
}

package br.com.sistema.api.application.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.sistema.api.application.exception.colaborador.ColaboradorNotFoundException;
import br.com.sistema.api.application.port.inbound.AdmiteColaboradorUseCase;
import br.com.sistema.api.application.port.outbound.AdmiteColaboradorPort;
import br.com.sistema.api.application.port.outbound.BuscaColaboradorPort;
import br.com.sistema.api.domain.models.colaborador.ColaboradorDomain;
import br.com.sistema.api.domain.models.colaborador.enums.ColaboradorStatusEnum;

@Service
public class AdmitirColaboradorService implements AdmiteColaboradorUseCase {

	@Autowired
	private AdmiteColaboradorPort admiteColaboradorPort;
	
	@Autowired
	private BuscaColaboradorPort buscaColaboradorPort;
	
	@Override
	public void admitir(ColaboradorDomain domain) {

		/*
		 * Realiza toda lógica de negócio aqui!
		 */
		
		try {
			
			/*
			 * Caso existir, por exemplo, desliga o colaborador.
			 */
			
			this.buscaColaboradorPort.buscar(domain.getFuncional());
			
			domain.setStatus(ColaboradorStatusEnum.DESLIGADO.getCodigo());
		}
		catch (ColaboradorNotFoundException cnfe) {
			domain.setStatus(ColaboradorStatusEnum.ATIVO.getCodigo());
		}
				
		/*
		 * Envia para o port para que os adapter possam implementar.
		 */
		this.admiteColaboradorPort.admitir(domain);
	}
}

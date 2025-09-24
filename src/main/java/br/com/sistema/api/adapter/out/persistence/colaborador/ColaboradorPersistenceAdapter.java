package br.com.sistema.api.adapter.out.persistence.colaborador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import br.com.sistema.api.application.exception.colaborador.ColaboradorNotFoundException;
import br.com.sistema.api.application.port.outbound.AdmiteColaboradorPort;
import br.com.sistema.api.application.port.outbound.BuscaColaboradorPort;
import br.com.sistema.api.domain.models.colaborador.ColaboradorDomain;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ColaboradorPersistenceAdapter implements AdmiteColaboradorPort, BuscaColaboradorPort {
	
	@Autowired
	private ColaboradorPersistenceMapper mapper;
	
	@Autowired
	private ColaboradorPersistenceRepository repository;
	
	@Override
	public void admitir(ColaboradorDomain domain) {
		this.repository.save(this.mapper.toEntity(domain));
	}

	@Override
	public ColaboradorDomain buscar(String funcional) throws ColaboradorNotFoundException {
		return this.repository.findById(funcional).map(entity -> this.mapper.toDomain(entity))
				.orElseThrow(() -> new ColaboradorNotFoundException("Não foi encontrado nenhum colaborador com a funcional: " + funcional));
	}
}

package br.com.sistema.api.adapter.out.persistence.colaborador;

import org.springframework.stereotype.Component;

import br.com.sistema.api.domain.models.colaborador.ColaboradorDomain;

@Component
public class ColaboradorPersistenceMapper {
	
	/*
	 * toEntity
	 */
	public ColaboradorPersistenceEntity toEntity(ColaboradorDomain domain) {
		return ColaboradorPersistenceEntity.builder()
				.id(ColaboradorPersistenceEntityPK.builder()
						.funcional(domain.getFuncional()).build())
				.status(domain.getStatus())
				.build();
	}
	
	/*
	 * toDomain
	 */
	public ColaboradorDomain toDomain(ColaboradorPersistenceEntity entity) {
		return ColaboradorDomain.builder()
				.funcional(entity.getId().getFuncional())
				.cargo(null)
				.status(entity.getStatus())
				.build();
	}
}

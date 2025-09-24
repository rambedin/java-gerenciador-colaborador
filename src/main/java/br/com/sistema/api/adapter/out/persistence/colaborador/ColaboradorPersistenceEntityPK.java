package br.com.sistema.api.adapter.out.persistence.colaborador;

import br.com.sistema.api.adapter.out.persistence.colaborador.empresa.EmpresaPersistenceEntity;
import lombok.*;

import javax.persistence.*;
import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Embeddable
public class ColaboradorPersistenceEntityPK implements Serializable {
	
	private static final long serialVersionUID = -8776560711980181909L;

	@EqualsAndHashCode.Include
	@Column(length = 9, unique = true, nullable = false)
	private String funcional;
}

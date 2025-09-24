package br.com.sistema.api.adapter.out.persistence.colaborador.cargo;

import br.com.sistema.api.adapter.out.persistence.colaborador.ColaboradorPersistenceEntityPK;
import br.com.sistema.api.adapter.out.persistence.colaborador.empresa.EmpresaPersistenceEntity;
import br.com.sistema.api.adapter.out.persistence.colaborador.pessoal.ColaboradorDadoPessoalPersistenceEntity;
import lombok.*;

import javax.persistence.*;
import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Entity
@Table(name = "TB_CARGO")
public class CargoPersistenceEntity implements Serializable {
	
	private static final long serialVersionUID = -8776560711980181909L;

	@Id
	@EqualsAndHashCode.Include
	@Column(length = 5, nullable = false)
	private String codigo;

	@Column(length = 30, nullable = false)
	private String nome;
}

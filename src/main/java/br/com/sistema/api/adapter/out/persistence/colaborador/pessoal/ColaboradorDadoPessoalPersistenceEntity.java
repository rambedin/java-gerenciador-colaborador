package br.com.sistema.api.adapter.out.persistence.colaborador.pessoal;

import br.com.sistema.api.adapter.out.persistence.colaborador.ColaboradorPersistenceEntityPK;
import lombok.*;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Entity
@Table(name = "TB_COLABORADOR_DADOPESSOAL")
public class ColaboradorDadoPessoalPersistenceEntity implements Serializable {
	
	private static final long serialVersionUID = -8776560711980181909L;

	@EmbeddedId
	private ColaboradorPersistenceEntityPK id;
	
	@Column(length = 30, nullable = false)
	private String nome;
}

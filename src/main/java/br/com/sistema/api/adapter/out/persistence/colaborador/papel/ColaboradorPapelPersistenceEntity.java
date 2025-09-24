package br.com.sistema.api.adapter.out.persistence.colaborador.papel;

import br.com.sistema.api.adapter.out.persistence.colaborador.ColaboradorPersistenceEntityPK;
import lombok.*;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Entity
@Table(name = "TB_COLABORADOR_PAPEL")
public class ColaboradorPapelPersistenceEntity implements Serializable {
	
	private static final long serialVersionUID = -8776560711980181909L;

	@EmbeddedId
	private ColaboradorPersistenceEntityPK id;

	@Column(length = 30, nullable = false)
	private String nome;

	@Column(length = 20, nullable = true)
	private BigDecimal valorBonus;
}

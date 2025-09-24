package br.com.sistema.api.adapter.out.persistence.colaborador.empresa;

import lombok.*;

import javax.persistence.*;
import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Entity
@Table(name = "TB_EMPRESA")
public class EmpresaPersistenceEntity implements Serializable {
	
	private static final long serialVersionUID = -8776560711980181909L;
	
	@EmbeddedId
	@EqualsAndHashCode.Include
	private EmpresaPersistenceEntityPK id;
	
	@Column(length = 30, nullable = false)
	private String nome;
}

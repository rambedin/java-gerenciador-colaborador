package br.com.sistema.api.adapter.out.persistence.colaborador.empresa;

import lombok.*;

import javax.persistence.*;
import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Embeddable
public class EmpresaPersistenceEntityPK implements Serializable {
	
	private static final long serialVersionUID = -8776560711980181909L;
	
	@EqualsAndHashCode.Include
	@Column(name="codigoEmp", length = 3, nullable = false)
	private String codigo;
	
	@Column(name="codigoEmpTipo", length = 3, nullable = false)
	private String codigoTipo;
}

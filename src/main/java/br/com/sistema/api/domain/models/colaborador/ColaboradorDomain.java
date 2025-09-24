package br.com.sistema.api.domain.models.colaborador;

import java.io.Serializable;
import java.time.LocalDate;

import br.com.sistema.api.domain.models.cargo.CargoDomain;
import br.com.sistema.api.domain.models.departamento.DepartamentoDomain;
import br.com.sistema.api.domain.models.empresa.EmpresaDomain;
import br.com.sistema.api.domain.local.LocalDomain;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
public class ColaboradorDomain implements Serializable {
	
	private static final long serialVersionUID = 7745437404305981539L;
	
	@EqualsAndHashCode.Include
	private String funcional;

	private EmpresaDomain empresa;

	private DepartamentoDomain departamento;
	
	private CargoDomain cargo;

	private LocalDomain local;

	private String status;

	private LocalDate dataAdmissao;

	private LocalDate dataDesligamento;
	private String descricaoMotivoDesligamento;

	@Builder.Default
	private Character indicadorAtivo = 'S';
}

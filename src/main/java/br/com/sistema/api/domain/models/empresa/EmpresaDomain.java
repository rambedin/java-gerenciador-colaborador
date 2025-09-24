package br.com.sistema.api.domain.models.empresa;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmpresaDomain implements Serializable {
	
	private static final long serialVersionUID = 2359873148315146422L;

	@Builder.Default
	@EqualsAndHashCode.Include
	private String codigo = "001";

	private String descricao;
}

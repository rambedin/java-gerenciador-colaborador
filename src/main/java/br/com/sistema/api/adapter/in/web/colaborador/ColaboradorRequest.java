package br.com.sistema.api.adapter.in.web.colaborador;

import java.io.Serializable;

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
public class ColaboradorRequest implements Serializable {

	private static final long serialVersionUID = 6588097099499646925L;
	
	@EqualsAndHashCode.Include
	private String funcional;
	
	private String cargo;
}

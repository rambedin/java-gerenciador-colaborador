package br.com.sistema.api.domain.models.cargo;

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
public class CargoDomain implements Serializable {
	
	private static final long serialVersionUID = 2359873148315146422L;
	
	@EqualsAndHashCode.Include
	private String codigo;
}

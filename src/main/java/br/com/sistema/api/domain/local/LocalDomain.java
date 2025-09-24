package br.com.sistema.api.domain.local;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LocalDomain implements Serializable {
	
	private static final long serialVersionUID = 2359873148315146422L;

	@EqualsAndHashCode.Include
	private String codigo;

	private String nome;
	private String descricao;

	private String CEP;

	private String siglaPais;

	private String siglaUF;
	private String nomeEstado;

	private String nomeCidade;

	private String nomeBairro;

	private String nomeEnderecoCurto;
	private String nomeEnderecoCompleto;
}

package br.com.sistema.api.adapter.out.persistence.colaborador;

import java.io.Serializable;
import java.util.List;

import javax.persistence.*;

import br.com.sistema.api.adapter.out.persistence.colaborador.empresa.EmpresaPersistenceEntity;
import br.com.sistema.api.adapter.out.persistence.colaborador.papel.ColaboradorPapelPersistenceEntity;
import br.com.sistema.api.adapter.out.persistence.colaborador.pessoal.ColaboradorDadoPessoalPersistenceEntity;
import br.com.sistema.api.adapter.out.persistence.colaborador.pessoal.ColaboradorDadoPessoalPersistenceEntity;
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
@Entity
@Table(name = "TB_COLABORADOR")
public class ColaboradorPersistenceEntity implements Serializable {
	
	private static final long serialVersionUID = -8776560711980181909L;

	@EmbeddedId
	private ColaboradorPersistenceEntityPK id;

	@JoinColumns({
			@JoinColumn(name = "codigoEmpTipo", referencedColumnName = "codigoEmpTipo", insertable = false, updatable = false),
			@JoinColumn(name = "codigoEmp", referencedColumnName = "codigoEmp", insertable = false, updatable = false)
	})
	@ManyToOne(fetch = FetchType.LAZY)
	private EmpresaPersistenceEntity empresa;


	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "funcional", referencedColumnName = "funcional", insertable = false, updatable = false)
	private ColaboradorDadoPessoalPersistenceEntity dadoPessoal;

	@OneToMany(fetch = FetchType.LAZY, targetEntity = ColaboradorPapelPersistenceEntity.class, cascade = CascadeType.ALL)
	@JoinColumn(name = "funcional", referencedColumnName = "funcional", insertable = false, updatable = false)
	private List<ColaboradorPapelPersistenceEntity> papeis;
	
	@Column(length = 3, nullable = false)
	private String status;
}

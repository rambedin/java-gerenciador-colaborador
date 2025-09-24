package br.com.sistema.api.adapter.out.persistence.colaborador;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ColaboradorPersistenceRepository extends JpaRepository<ColaboradorPersistenceEntity, String> {

}

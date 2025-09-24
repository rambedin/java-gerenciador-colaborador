package br.com.sistema.api.adapter.out.persistence;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(basePackages = {"br.com.sistema.api.adapter.out.persistence"})
public class PersistenceConfig {
}

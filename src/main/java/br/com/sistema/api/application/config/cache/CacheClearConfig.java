package br.com.sistema.api.application.config.cache;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.joda.time.LocalDate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.CacheManager;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;

import java.util.Objects;

@Log4j2
@Configuration
@EnableAsync
@RequiredArgsConstructor
public class CacheClearConfig {

    @Value("${cache.name}")
    private String NAME_CACHE;

    private final CacheManager cacheManager;

    public void limpaCache(){
        Objects.requireNonNull(cacheManager.getCache(NAME_CACHE)).clear();
        log.info("Limpando o cache: {0}", new LocalDate());
    }
}

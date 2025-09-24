package br.com.sistema.api.application.config.cache;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableCaching
public class CacheConfig {

    @Value("${cache.name}")
    private String NAME_CACHE;

    @Bean
    public CacheManager cacheManager(){
        return new ConcurrentMapCacheManager(NAME_CACHE);
    }
}

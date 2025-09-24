package br.com.sistema.api.adapter.out.api;

import br.com.sistema.api.application.port.outbound.EnviarColaboradorLogPort;
import br.com.sistema.api.domain.models.colaborador.ColaboradorDomain;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.awt.font.TextHitInfo;

@Log4j2
@Service
public class ColaboradorPostLog implements EnviarColaboradorLogPort {

    @Value("${url.api.log}")
    private String urlApiLog;

    @Override
    public void enviar(ColaboradorDomain colaborador, String authorizationToken) throws Exception {

        if(authorizationToken == null || authorizationToken.isEmpty())
            throw new Exception("Authorization Token não informado para solicitação em outra api.");

        String uri = this.urlApiLog + "/log";

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.set("Authorization", "Bearer " + authorizationToken);

        HttpEntity<String> httpEntity = new HttpEntity<>(httpHeaders);

        log.info(httpEntity);

        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.POST, httpEntity, String.class);

        if(!response.getStatusCode().equals(HttpStatus.CREATED))
            throw new Exception("Erro ao enviar solicitação para outra api: " + uri);
    }
}

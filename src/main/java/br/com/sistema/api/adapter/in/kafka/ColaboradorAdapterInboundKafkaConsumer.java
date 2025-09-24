package br.com.sistema.api.adapter.in.kafka;

import br.com.sistema.colaborador_info.ColaboradorInfo;
import com.google.gson.Gson;
import lombok.extern.log4j.Log4j2;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.DependsOn;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.text.ParseException;

@Log4j2
@Component
//@DependsOn("enable-kaas-cert-client")
@ConditionalOnProperty(value = "kafka.enabled", havingValue = "true", matchIfMissing = false)
public class ColaboradorAdapterInboundKafkaConsumer implements ITopicoAdapterInboundKafkaConsumer<ColaboradorInfo> { // Substituir pelo objeto avro.

    private void geraJSONLocal(Object message){
        Gson gson = new Gson();
        String jsonStr = gson.toJson(message);
        OutputStream outputStream = null;
        try{
            FileWriter fileWriter = new FileWriter("ARQUIVO_LOCAL.json", true);
            fileWriter.write(jsonStr);
            fileWriter.close();
        }
        catch (Exception e){
            throw new RuntimeException();
        }
    }

    @Override
    @KafkaListener(
            groupId = "${spring.kafka.consumer.group-id}",
            topics = "${topic.colaborador}",
            containerFactory = "corporativoKafkaContainer",
            concurrency = "2")
    @Transactional("transactionManager")
    public void processar(ColaboradorInfo message, String topic, String groupId, Acknowledgment ack) throws IOException, ParseException {
        if(message == null)
            return;

        try{
            log.info("evento recebido: {0}", message);
            ack.acknowledge();
        }
        catch (Exception e){
            throw new RuntimeException();
        }
    }
}

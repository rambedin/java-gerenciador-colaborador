package br.com.sistema.api.adapter.in.kafka.deserializer;

import io.confluent.kafka.serializers.KafkaAvroDeserializer;
import lombok.extern.log4j.Log4j2;
import org.apache.avro.Schema;

@Log4j2
public class CustomDeserializer extends KafkaAvroDeserializer {

    @Override
    public Object deserialize(String topic, byte[] bytes, Schema readerSchema) {
        try {
            return super.deserialize(topic, bytes, readerSchema);
        }
        catch (Exception e){
            log.info("Erro ao deserializar evento: {0}", e.getMessage());
            return null;
        }
    }
}

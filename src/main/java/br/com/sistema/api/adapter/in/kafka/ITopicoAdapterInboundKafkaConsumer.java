package br.com.sistema.api.adapter.in.kafka;

import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;

import java.io.IOException;
import java.text.ParseException;

public interface ITopicoAdapterInboundKafkaConsumer<T>{

    void processar(
            @Payload T message,
            @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
            @Header(KafkaHeaders.GROUP_ID) String groupId,
            Acknowledgment ack
    ) throws IOException, ParseException;
}

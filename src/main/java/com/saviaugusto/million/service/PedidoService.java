package com.saviaugusto.million.service;

import com.saviaugusto.million.config.KafkaProperties;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    private final KafkaTemplate<String, String> kafkaTemplateOrder;
    private final KafkaProperties kafkaProperties;

    public PedidoService(KafkaTemplate<String, String> kafkaTemplateOrder, KafkaProperties kafkaProperties) {
        this.kafkaTemplateOrder = kafkaTemplateOrder;
        this.kafkaProperties = kafkaProperties;
    }

    public void sendMessageOrder(String order) {
        System.out.println("Sending Order: " + order);
        kafkaTemplateOrder.send(kafkaProperties.getTopic(), order);
    }
}

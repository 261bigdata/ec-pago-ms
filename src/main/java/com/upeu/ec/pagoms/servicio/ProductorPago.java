package com.upeu.ec.pagoms.servicio;

import com.upeu.ec.pagoms.evento.EventoPago;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductorPago {

    private final KafkaTemplate<String, EventoPago> kafkaTemplate;
    @Value("${app.kafka.topic.pagos}")
    private String topicPagos;

    public void enviarEventoPago(EventoPago eventoPago) {
        kafkaTemplate.send(topicPagos, String.valueOf(eventoPago.getOrdenId()), eventoPago);
    }
}

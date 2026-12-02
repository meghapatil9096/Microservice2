package com.example.ecom_order_service.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

    private static final String TOPIC = "order-placed";

    private final KafkaTemplate<String, OrderPlacedEvent> kafkaTemplate;

    public OrderProducer(
            KafkaTemplate<String, OrderPlacedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrderEvent(OrderPlacedEvent event) {

        kafkaTemplate.send(TOPIC, event.getOrderId(), event)
                .whenComplete((result, exception) -> {

                    if (exception != null) {
                        System.err.println("Kafka message failed: "
                                + exception.getMessage());
                    } else {
                        System.out.println("Kafka message sent successfully");
                    }
                });
    }
}

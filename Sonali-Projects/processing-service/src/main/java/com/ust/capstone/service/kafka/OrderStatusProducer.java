package com.ust.capstone.service.kafka;

@Service
public class OrderStatusProducer {
    private static final String TOPIC = "order-status-events";
    private final KafkaTemplate<String, OrderStatusEvent> kafkaTemplate;

    public OrderStatusProducer(KafkaTemplate<String, OrderStatusEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(OrderStatusEvent event) {
        kafkaTemplate.send(TOPIC, String.valueOf(event.orderId()), event);
    }
}

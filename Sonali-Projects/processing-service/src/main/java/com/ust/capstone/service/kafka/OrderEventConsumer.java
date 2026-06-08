package com.ust.capstone.service.kafka;

@Service
public class OrderEventConsumer {
    private final OrderProcessingService processingService;

    public OrderEventConsumer(OrderProcessingService processingService) {
        this.processingService = processingService;
    }

    @RetryableTopic(attempts = "3")
    @KafkaListener(topics = "order-events", groupId = "processing-group")
    public void consume(OrderEvent event, Acknowledgment acknowledgment) {
        processingService.process(event);
        acknowledgment.acknowledge();
    }

    @DltHandler
    public void handleDeadLetter(OrderEvent event) {
        System.out.println("Dead Letter Topic handling for order " + event.orderId());
    }
}
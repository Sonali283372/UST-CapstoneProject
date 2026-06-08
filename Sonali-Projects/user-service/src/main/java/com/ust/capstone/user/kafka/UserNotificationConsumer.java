package com.ust.capstone.user.kafka;

@Service
public class UserNotificationConsumer {
    private final UserService userService;

    public UserNotificationConsumer(UserService userService) {
        this.userService = userService;
    }

    @KafkaListener(topics = "order-status-events", groupId = "user-notification-group")
    public void consume(OrderStatusEvent event, Acknowledgment acknowledgment) {
        userService.saveNotification(event);
        System.out.println("Order " + event.orderId() + " " + event.status());
        acknowledgment.acknowledge();
    }
}
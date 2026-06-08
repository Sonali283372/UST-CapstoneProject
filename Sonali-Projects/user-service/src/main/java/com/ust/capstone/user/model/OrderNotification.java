package com.ust.capstone.user.model;

@Entity
public class OrderNotification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Long orderId;
    private String status;
    private String message;
    private LocalDateTime createdAt;

    public OrderNotification() {
    }

    public OrderNotification(Long userId, Long orderId, String status, String message) {
        this.userId = userId;
        this.orderId = orderId;
        this.status = status;
        this.message = message;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public Long getOrderId() { return orderId; }
    public String getStatus() { return status; }
    public String getMessage() { return message; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}

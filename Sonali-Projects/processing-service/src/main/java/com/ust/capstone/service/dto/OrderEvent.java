package com.ust.capstone.service.dto;

public record OrderEvent(Long orderId, Long userId, String productName, Integer quantity, String status) {
}

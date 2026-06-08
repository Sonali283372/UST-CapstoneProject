package com.ust.capstone.service.dto;

public record OrderStatusEvent(Long orderId, Long userId, String status, String message) {
}

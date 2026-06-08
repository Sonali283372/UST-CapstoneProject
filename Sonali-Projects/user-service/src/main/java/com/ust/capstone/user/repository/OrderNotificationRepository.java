package com.ust.capstone.user.repository;

public interface OrderNotificationRepository extends JpaRepository<OrderNotification, Long> {
    List<OrderNotification> findByUserIdOrderByCreatedAtDesc(Long userId);
}

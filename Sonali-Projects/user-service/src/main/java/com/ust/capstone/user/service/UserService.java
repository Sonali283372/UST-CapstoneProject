package com.ust.capstone.user.service;


@Service
public class UserService {
    private final UserRepository userRepository;
    private final OrderNotificationRepository notificationRepository;

    public UserService(UserRepository userRepository, OrderNotificationRepository notificationRepository) {
        this.userRepository = userRepository;
        this.notificationRepository = notificationRepository;
    }

    public User createUser(CreateUserRequest request) {
        return userRepository.save(new User(request.name(), request.email()));
    }

    public Optional<User> getUser(Long id) {
        return userRepository.findById(id);
    }

    public void saveNotification(OrderStatusEvent event) {
        notificationRepository.save(new OrderNotification(
                event.userId(),
                event.orderId(),
                event.status(),
                event.message()
        ));
    }

    public List<OrderNotification> getNotifications(Long userId) {
        return notificationRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

}

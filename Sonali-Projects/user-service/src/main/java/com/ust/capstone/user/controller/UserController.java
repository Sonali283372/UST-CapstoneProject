package com.ust.capstone.user.controller;


@RestController
@RequestMapping("/users")
@Tag(name = "User Service", description = "User management and order status notification APIs")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @Operation(summary = "Create user", description = "Creates a user with name and email.")
    public ResponseEntity<User> createUser(@RequestBody CreateUserRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get user by ID", description = "Fetches a user by ID.")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        return userService.getUser(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/notifications")
    @Operation(summary = "Get user order notifications", description = "Lists order status notifications received from Kafka for a user.")
    public List<OrderNotification> getNotifications(@PathVariable Long id) {
        return userService.getNotifications(id);
    }
}
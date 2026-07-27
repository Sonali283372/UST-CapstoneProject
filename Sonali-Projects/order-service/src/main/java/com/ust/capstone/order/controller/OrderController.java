package com.ust.capstone.order.controller;


import com.ust.capstone.order.dto.CreateOrderRequest;
import com.ust.capstone.order.dto.OrderResponse;
import com.ust.capstone.order.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.catalina.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@Tag(name="Order Service", description = "Order creation , lookup and kaf related events")
public class OrderController {

private final OrderService orderService;

public OrderController(OrderService orderService){
    this.orderService= orderService;
}
    @PostMapping
    @Operation(summary = " ---create order----")
    public ResponseEntity<OrderResponse> createOrder(@RequestBody CreateOrderRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(orderService.createOrder(request));
    }


    @GetMapping
    @Operation(summary="GetAll Orders")
    public List<OrderResponse> getOrders(){
    return orderService.getOrders();
    }

    @GetMapping("/{id}")
    @Operation(summary="Get User by  Id")
    public ResponseEntity<OrderResponse> getOrder(@PathVariable Long id) {
        return orderService.getOrder(id).map(ResponseEntity::OK).orElse("not found");
    }

}

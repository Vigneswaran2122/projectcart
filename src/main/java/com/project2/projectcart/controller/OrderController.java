package com.project2.projectcart.controller;

import com.project2.projectcart.dto.CreateOrderRequest;
import com.project2.projectcart.entity.Order;
import com.project2.projectcart.entity.OrderItem;
import com.project2.projectcart.repository.OrderRepository;
import com.project2.projectcart.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.Repository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")

public class OrderController {
    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderRepository orderRepo;

    @GetMapping("/orders")
    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }
    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody CreateOrderRequest orderRequest){
       Order order = orderService.createOrder(orderRequest);
       return  ResponseEntity.ok().body(order);

    }

}

interface OrderItemRepository extends Repository<OrderItem, Long> {

}
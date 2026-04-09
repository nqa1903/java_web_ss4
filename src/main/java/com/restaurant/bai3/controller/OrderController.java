package com.restaurant.bai3.controller;

import com.restaurant.bai3.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bai3")
public class OrderController {

    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Lấy toàn bộ đơn hàng
    @GetMapping("/orders")
    public String getAllOrders() {
        return orderService.getAllOrders();
    }

    // CÁCH A: ID nằm trong PATH → dùng @PathVariable
    // URL: /bai3/orders/5
    @GetMapping("/orders/{id}")
    public String getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    // Để so sánh — CÁCH B: ID nằm trong Query String → dùng @RequestParam
    // URL: /bai3/orders/search?id=5
    @GetMapping("/orders/search")
    public String getOrderByIdQueryString(
            @RequestParam(name = "id") Long id
    ) {
        return orderService.getOrderById(id);
    }
}
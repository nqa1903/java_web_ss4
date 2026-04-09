package com.restaurant.bai2.controller;

import com.restaurant.bai2.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bai2")
public class MenuController {

    private final OrderService orderService;

    @Autowired
    public MenuController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Đã xử lý bẫy: không truyền category vẫn hoạt động bình thường
    @GetMapping("/menu")
    public String getMenu(
            @RequestParam(name = "category", required = false, defaultValue = "chay")
            String category
    ) {
        return "Thuc don loai: " + category;
    }

    @GetMapping("/orders")
    public String getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/orders/{id}")
    public String getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }
}
package com.restaurant.bai1.controller;

import com.restaurant.bai1.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController  // = @Controller + @ResponseBody (gộp lại cho gọn)
@RequestMapping("/bai1")  // Prefix chung cho toàn controller
public class LegacyController {

    private final OrderService orderService;

    @Autowired  // Constructor Injection — Spring tiêm OrderService vào đây
    public LegacyController(OrderService orderService) {
        this.orderService = orderService;
        // KHÔNG còn "new OrderService()" nữa!
    }

    @GetMapping("/orders")          // Thay cho @RequestMapping(method = RequestMethod.GET)
    public String getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/orders/{id}")     // Thay cho @RequestMapping(method = RequestMethod.GET)
    public String getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }
}
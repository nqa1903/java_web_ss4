package com.restaurant.bai4.controller;

import com.restaurant.bai4.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;

@Controller                  // KHÔNG dùng @RestController vì cần trả về View
@RequestMapping("/bai4")
public class ProductController {

    private final OrderService orderService;

    @Autowired
    public ProductController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Endpoint chính của bài 4
    @GetMapping("/products")
    public String getProducts(
            @RequestParam(name = "category", required = false, defaultValue = "tat-ca")
            String category,

            @RequestParam(name = "limit", required = false, defaultValue = "10")
            int limit,                  // int: bẫy ép kiểu sẽ xảy ra ở đây

            ModelMap model              // Spring tự inject, không cần @Autowired
    ) {
        // 1 dòng duy nhất, dùng chaining method của ModelMap
        model.addAttribute("category", category)
                .addAttribute("limit", limit)
                .addAttribute("message", "Tim kiem thanh cong");

        return "productList";       // Tên file JSP (không có .jsp)
    }

    // Giữ lại các endpoint từ bài 3
    @GetMapping("/orders")
    @ResponseBody
    public String getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/orders/{id}")
    @ResponseBody
    public String getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }
}
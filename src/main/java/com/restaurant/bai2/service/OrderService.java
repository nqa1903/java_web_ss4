package com.restaurant.bai2.service;

import com.restaurant.bai2.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service  // Đánh dấu đây là lớp nghiệp vụ, Spring sẽ quản lý
public class OrderService {

    private final OrderRepository orderRepository;

    @Autowired  // Spring tự tìm OrderRepository và tiêm vào đây (Constructor Injection)
    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
        // KHÔNG còn "new OrderRepository()" nữa!
    }

    public String getAllOrders() {
        return orderRepository.getAllOrders();
    }

    public String getOrderById(Long id) {
        return orderRepository.getOrderById(id);
    }
}
package com.restaurant.bai4.repository;

import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {

    public String getAllOrders() {
        return "Danh sach toan bo don hang";
    }

    public String getOrderById(Long id) {
        return "Chi tiet don hang so " + id;  // Sửa message cho khớp yêu cầu
    }
}
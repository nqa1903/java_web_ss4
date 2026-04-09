package com.restaurant.bai2.repository;

import org.springframework.stereotype.Repository;

@Repository  // Đánh dấu để Spring quản lý lớp này
public class OrderRepository {

    public String getAllOrders() {
        return "Danh sach toan bo don hang";
    }

    public String getOrderById(Long id) {
        return "Thong tin don hang voi ID: " + id;
    }
}
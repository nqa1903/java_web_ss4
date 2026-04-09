package com.restaurant.btth.service;

import com.restaurant.btth.model.RestaurantTable;
import com.restaurant.btth.repository.TableRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TableService {

    private final TableRepository tableRepository;

    @Autowired
    public TableService(TableRepository tableRepository) {
        this.tableRepository = tableRepository;
    }

    // Lấy tất cả hoặc lọc theo sức chứa
    public List<RestaurantTable> getTables(Integer capacity) {
        // Bẫy 1: Số âm → trả về toàn bộ danh sách, không lọc
        if (capacity == null || capacity <= 0) {
            return tableRepository.findAll();
        }
        return tableRepository.findByCapacity(capacity);
    }

    // Lấy chi tiết 1 bàn
    public Optional<RestaurantTable> getTableById(Long id) {
        return tableRepository.findById(id);
    }

    // Cập nhật trạng thái
    public boolean updateStatus(Long id, String status) {
        return tableRepository.updateStatus(id, status);
    }

    // Xóa bàn — có kiểm tra nghiệp vụ
    public String deleteTable(Long id) {
        Optional<RestaurantTable> opt = tableRepository.findById(id);

        if (opt.isEmpty()) {
            return "Không tìm thấy bàn với ID: " + id;
        }

        // Nghiệp vụ: Bàn đang có khách → không được xóa
        if ("Đang dùng".equals(opt.get().getStatus())) {
            return "Không thể xóa! Bàn " + opt.get().getName() + " đang có khách.";
        }

        tableRepository.deleteById(id);
        return null; // null = thành công, không có lỗi
    }
}
package com.restaurant.btth.repository;

import com.restaurant.btth.model.RestaurantTable;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class TableRepository {

    // Mock Data — List tĩnh thay cho Database
    private static final List<RestaurantTable> tables = new ArrayList<>();

    static {
        tables.add(new RestaurantTable(1L, "Ban 01", 2, "Trống"));
        tables.add(new RestaurantTable(2L, "Ban 02", 4, "Đang dùng"));
        tables.add(new RestaurantTable(3L, "Ban 03", 4, "Trống"));
        tables.add(new RestaurantTable(4L, "Ban 04", 6, "Trống"));
        tables.add(new RestaurantTable(5L, "Ban 05", 8, "Đang dùng"));
    }

    // Lấy toàn bộ danh sách
    public List<RestaurantTable> findAll() {
        return new ArrayList<>(tables);
    }

    // Lọc theo sức chứa
    public List<RestaurantTable> findByCapacity(int capacity) {
        List<RestaurantTable> result = new ArrayList<>();
        for (RestaurantTable t : tables) {
            if (t.getCapacity() >= capacity) {
                result.add(t);
            }
        }
        return result;
    }

    // Tìm theo ID
    public Optional<RestaurantTable> findById(Long id) {
        return tables.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst();
    }

    // Cập nhật trạng thái
    public boolean updateStatus(Long id, String status) {
        Optional<RestaurantTable> opt = findById(id);
        if (opt.isPresent()) {
            opt.get().setStatus(status);
            return true;
        }
        return false;
    }

    // Xóa theo ID
    public boolean deleteById(Long id) {
        return tables.removeIf(t -> t.getId().equals(id));
    }
}
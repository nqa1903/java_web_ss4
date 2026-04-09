package com.restaurant.btth.model;

public class RestaurantTable {
    private Long id;
    private String name;       // Ví dụ: "Bàn 01"
    private int capacity;      // Sức chứa (số người)
    private String status;     // "Trống" hoặc "Đang dùng"

    public RestaurantTable() {}

    public RestaurantTable(Long id, String name, int capacity, String status) {
        this.id       = id;
        this.name     = name;
        this.capacity = capacity;
        this.status   = status;
    }

    // Getters & Setters
    public Long getId()              { return id; }
    public void setId(Long id)       { this.id = id; }

    public String getName()              { return name; }
    public void setName(String name)     { this.name = name; }

    public int getCapacity()                 { return capacity; }
    public void setCapacity(int capacity)    { this.capacity = capacity; }

    public String getStatus()                { return status; }
    public void setStatus(String status)     { this.status = status; }
}
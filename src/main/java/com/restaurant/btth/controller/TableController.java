package com.restaurant.btth.controller;

import com.restaurant.btth.model.RestaurantTable;
import com.restaurant.btth.service.TableService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin/tables")
public class TableController {

    private final TableService tableService;

    @Autowired
    public TableController(TableService tableService) {
        this.tableService = tableService;
    }

    // ════════════════════════════════════════
    // 1. DANH SÁCH — ModelMap + @RequestParam
    // GET /admin/tables/list?cap=4
    // ════════════════════════════════════════
    @GetMapping("/list")
    public String getTableList(
            @RequestParam(name = "cap", required = false) Integer cap,
            ModelMap model
    ) {
        // Bẫy số âm xử lý trong Service
        List<RestaurantTable> tables = tableService.getTables(cap);

        model.addAttribute("tables", tables)
                .addAttribute("cap", cap)
                .addAttribute("errorCap",
                        (cap != null && cap < 0)
                                ? "Sức chứa không được là số âm! Hiển thị toàn bộ danh sách."
                                : null
                );

        return "bai5/tableList"; // → /WEB-INF/views/bai5/tableList.jsp
    }

    // ════════════════════════════════════════
    // 2. CHI TIẾT — ModelAndView + @PathVariable
    // GET /admin/tables/view/3
    // ════════════════════════════════════════
    @GetMapping("/view/{id}")
    public ModelAndView getTableDetail(@PathVariable Long id) {
        ModelAndView mav = new ModelAndView("bai5/tableDetail");

        Optional<RestaurantTable> table = tableService.getTableById(id);

        if (table.isPresent()) {
            mav.addObject("table", table.get());
        } else {
            mav.addObject("errorMsg", "Không tìm thấy bàn với ID: " + id);
        }

        return mav;
    }

    // ════════════════════════════════════════
    // 3. CẬP NHẬT TRẠNG THÁI — @PostMapping
    // POST /admin/tables/update-status
    // ════════════════════════════════════════
    @PostMapping("/update-status")
    public String updateStatus(
            @RequestParam("id") Long id,
            @RequestParam("status") String status
    ) {
        tableService.updateStatus(id, status);
        return "redirect:/admin/tables/list"; // Quay về danh sách
    }

    // ════════════════════════════════════════
    // 4. GIẢ LẬP XÓA — @PostMapping thay DELETE
    // POST /admin/tables/delete/3
    // ════════════════════════════════════════
    @PostMapping("/delete/{id}")
    public String deleteTable(@PathVariable Long id, ModelMap model) {
        String error = tableService.deleteTable(id);

        if (error != null) {
            // Có lỗi nghiệp vụ → quay lại danh sách kèm thông báo lỗi
            List<RestaurantTable> tables = tableService.getTables(null);
            model.addAttribute("tables", tables)
                    .addAttribute("errorMsg", error);
            return "bai5/tableList";
        }

        return "redirect:/admin/tables/list";
    }
}
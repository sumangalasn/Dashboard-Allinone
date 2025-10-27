
package com.example.admin.controller;

import com.example.admin.dto.AdminDashboardDto;
import com.example.admin.service.AdminDashboardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/dashboard")
public class AdminDashboardController {

    private final AdminDashboardService service;

    public AdminDashboardController(AdminDashboardService service) { this.service = service; }

    @GetMapping("/{adminId}")
    public ResponseEntity<AdminDashboardDto> getDashboard(@PathVariable Long adminId) {
        return ResponseEntity.ok(service.getDashboardForAdmin(adminId));
    }
}

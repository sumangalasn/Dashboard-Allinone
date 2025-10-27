
package com.example.admin.service;

import com.example.admin.dto.AdminDashboardDto;

public interface AdminDashboardService {
    AdminDashboardDto getDashboardForAdmin(Long adminId);
}

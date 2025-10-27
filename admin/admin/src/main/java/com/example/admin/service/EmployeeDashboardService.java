
package com.example.admin.service;

import com.example.admin.dto.EmployeeDashboardDto;

public interface EmployeeDashboardService {
    EmployeeDashboardDto getDashboardForEmployee(Long employeeId);
}

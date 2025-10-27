
package com.example.employee.service;

import com.example.employee.dto.EmployeeDashboardDto;

public interface EmployeeDashboardService {
    EmployeeDashboardDto getDashboardForEmployee(Long employeeId);
}

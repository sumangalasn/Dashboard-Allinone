
package com.example.employee.service;

import com.example.employee.dto.ClientDashboardDto;

public interface ClientDashboardService {
    ClientDashboardDto getDashboardForClient(Long clientId);
}


package com.example.admin.service;

import com.example.admin.dto.ClientDashboardDto;

public interface ClientDashboardService {
    ClientDashboardDto getDashboardForClient(Long clientId);
}

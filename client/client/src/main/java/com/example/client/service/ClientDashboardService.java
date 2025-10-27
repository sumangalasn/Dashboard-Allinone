
package com.example.client.service;

import com.example.client.dto.ClientDashboardDto;

public interface ClientDashboardService {
    ClientDashboardDto getDashboardForClient(Long clientId);
}

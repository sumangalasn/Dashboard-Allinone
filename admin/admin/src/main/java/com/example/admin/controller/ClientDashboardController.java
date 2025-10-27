
package com.example.admin.controller;

import com.example.admin.dto.ClientDashboardDto;
import com.example.admin.service.ClientDashboardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/client/dashboard")
public class ClientDashboardController {

    private final ClientDashboardService dashboardService;

    public ClientDashboardController(ClientDashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/{clientId}")
    public ResponseEntity<ClientDashboardDto> getClientDashboard(@PathVariable Long clientId) {
        return ResponseEntity.ok(dashboardService.getDashboardForClient(clientId));
    }
}

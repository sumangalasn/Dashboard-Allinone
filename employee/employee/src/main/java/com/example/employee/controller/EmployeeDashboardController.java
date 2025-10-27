
package com.example.employee.controller;

import com.example.employee.dto.EmployeeDashboardDto;
import com.example.employee.service.EmployeeDashboardService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee/dashboard")
public class EmployeeDashboardController {

    private final EmployeeDashboardService service;

    public EmployeeDashboardController(EmployeeDashboardService service) { this.service = service; }

    @GetMapping("/{employeeId}")
    public ResponseEntity<EmployeeDashboardDto> getDashboard(@PathVariable Long employeeId, HttpServletRequest request) {
        // check JWT claims set by JwtAuthFilter
        Object principal = request.getUserPrincipal();
        // we set Authentication principal as subject (employee id string)
        Object authPrincipal = request.getUserPrincipal();
        // Alternatively, check the claims attribute
        Object claims = request.getAttribute("claims");
        if (claims != null) {
            // simple enforcement: if role is ROLE_EMPLOYEE ensure ids match
            io.jsonwebtoken.Claims c = (io.jsonwebtoken.Claims) claims;
            String role = c.get("role", String.class);
            if ("ROLE_EMPLOYEE".equals(role)) {
                String subject = c.getSubject();
                if (!String.valueOf(employeeId).equals(subject)) {
                    return ResponseEntity.status(403).build();
                }
            }
        }
        return ResponseEntity.ok(service.getDashboardForEmployee(employeeId));
    }
}

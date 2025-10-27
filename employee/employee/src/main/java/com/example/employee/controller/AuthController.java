
package com.example.employee.controller;

import com.example.employee.config.JwtUtil;
import com.example.employee.entity.Employee;
import com.example.employee.repository.EmployeeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final EmployeeRepository employeeRepository;
    private final JwtUtil jwtUtil;

    public AuthController(EmployeeRepository employeeRepository, JwtUtil jwtUtil) {
        this.employeeRepository = employeeRepository;
        this.jwtUtil = jwtUtil;
    }

    // simple login by username (no password) for demo only
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        Employee emp = employeeRepository.findByUsername(username).orElse(null);
        if (emp == null) return ResponseEntity.status(401).body("Invalid username");
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", emp.getRole());
        String token = jwtUtil.generateToken(emp.getId(), claims, 24*60*60*1000);
        return ResponseEntity.ok(Map.of("token", token));
    }
}

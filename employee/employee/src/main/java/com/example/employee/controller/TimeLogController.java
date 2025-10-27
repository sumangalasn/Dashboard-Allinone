
package com.example.employee.controller;

import com.example.employee.dto.TimeLogDto;
import com.example.employee.service.TimeLogService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/time-logs")
public class TimeLogController {

    private final TimeLogService service;
    public TimeLogController(TimeLogService service) { this.service = service; }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<TimeLogDto>> getByEmployee(@PathVariable Long employeeId) {
        return ResponseEntity.ok(service.getByEmployee(employeeId));
    }

    @PostMapping
    public ResponseEntity<TimeLogDto> create(@RequestBody TimeLogDto dto) {
        return ResponseEntity.ok(service.create(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

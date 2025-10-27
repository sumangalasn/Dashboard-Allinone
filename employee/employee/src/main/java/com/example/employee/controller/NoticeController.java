
package com.example.employee.controller;

import com.example.employee.dto.NoticeDto;
import com.example.employee.service.NoticeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notices")
public class NoticeController {

    private final NoticeService service;
    public NoticeController(NoticeService service) { this.service = service; }

    @GetMapping
    public ResponseEntity<List<NoticeDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<NoticeDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }
}


package com.example.employee.controller;

import com.example.employee.dto.MessageDto;
import com.example.employee.service.MessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final MessageService service;
    public MessageController(MessageService service) { this.service = service; }

    @GetMapping("/inbox/{userId}")
    public ResponseEntity<List<MessageDto>> inbox(@PathVariable Long userId) {
        return ResponseEntity.ok(service.getInbox(userId));
    }

    @PostMapping
    public ResponseEntity<MessageDto> send(@RequestBody MessageDto dto) {
        return ResponseEntity.ok(service.send(dto));
    }
}

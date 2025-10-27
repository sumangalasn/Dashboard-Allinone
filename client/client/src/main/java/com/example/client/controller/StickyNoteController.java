
package com.example.client.controller;

import com.example.client.dto.StickyNoteDto;
import com.example.client.service.StickyNoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sticky-notes")
public class StickyNoteController {

    private final StickyNoteService stickyNoteService;
    public StickyNoteController(StickyNoteService stickyNoteService) { this.stickyNoteService = stickyNoteService; }

    @GetMapping
    public ResponseEntity<List<StickyNoteDto>> getAll() {
        return ResponseEntity.ok(stickyNoteService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StickyNoteDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(stickyNoteService.getById(id));
    }

    @PostMapping
    public ResponseEntity<StickyNoteDto> create(@RequestBody StickyNoteDto dto) {
        return ResponseEntity.ok(stickyNoteService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StickyNoteDto> update(@PathVariable Long id, @RequestBody StickyNoteDto dto) {
        return ResponseEntity.ok(stickyNoteService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        stickyNoteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}


package com.example.employee.service;

import com.example.employee.dto.StickyNoteDto;
import java.util.List;

public interface StickyNoteService {
    List<StickyNoteDto> getAll();
    StickyNoteDto getById(Long id);
    StickyNoteDto create(StickyNoteDto dto);
    StickyNoteDto update(Long id, StickyNoteDto dto);
    void delete(Long id);
}

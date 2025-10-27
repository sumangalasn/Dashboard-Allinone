
package com.example.employee.service;

import com.example.employee.dto.StickyNoteDto;
import com.example.employee.entity.StickyNote;
import com.example.employee.exception.ResourceNotFoundException;
import com.example.employee.repository.StickyNoteRepository;
import com.example.employee.util.MapperUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StickyNoteServiceImpl implements StickyNoteService {

    private final StickyNoteRepository repo;

    public StickyNoteServiceImpl(StickyNoteRepository repo) { this.repo = repo; }

    @Override
    public List<StickyNoteDto> getAll() {
        return repo.findAll().stream().map(MapperUtil::toStickyNoteDto).collect(Collectors.toList());
    }

    @Override
    public StickyNoteDto getById(Long id) {
        return repo.findById(id).map(MapperUtil::toStickyNoteDto)
                .orElseThrow(() -> new ResourceNotFoundException("StickyNote not found: " + id));
    }

    @Override
    public StickyNoteDto create(StickyNoteDto dto) {
        StickyNote s = MapperUtil.toStickyNote(dto);
        s.setCreatedAt(LocalDateTime.now());
        s = repo.save(s);
        return MapperUtil.toStickyNoteDto(s);
    }

    @Override
    public StickyNoteDto update(Long id, StickyNoteDto dto) {
        StickyNote existing = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("StickyNote not found: " + id));
        existing.setContent(dto.getContent());
        existing = repo.save(existing);
        return MapperUtil.toStickyNoteDto(existing);
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("StickyNote not found: " + id);
        repo.deleteById(id);
    }
}

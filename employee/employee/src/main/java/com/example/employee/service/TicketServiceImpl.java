
package com.example.employee.service;

import com.example.employee.dto.TicketDto;
import com.example.employee.entity.Ticket;
import com.example.employee.exception.ResourceNotFoundException;
import com.example.employee.repository.TicketRepository;
import com.example.employee.util.MapperUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository repo;

    public TicketServiceImpl(TicketRepository repo) { this.repo = repo; }

    @Override
    public List<TicketDto> getAll() {
        return repo.findAll().stream().map(MapperUtil::toTicketDto).collect(Collectors.toList());
    }

    @Override
    public TicketDto getById(Long id) {
        return repo.findById(id).map(MapperUtil::toTicketDto)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found: " + id));
    }

    @Override
    public TicketDto create(TicketDto dto) {
        Ticket t = MapperUtil.toTicket(dto);
        t.setCreatedAt(LocalDateTime.now());
        t = repo.save(t);
        return MapperUtil.toTicketDto(t);
    }

    @Override
    public TicketDto update(Long id, TicketDto dto) {
        Ticket existing = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Ticket not found: " + id));
        existing.setSubject(dto.getSubject());
        existing.setStatus(dto.getStatus());
        existing = repo.save(existing);
        return MapperUtil.toTicketDto(existing);
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("Ticket not found: " + id);
        repo.deleteById(id);
    }
}

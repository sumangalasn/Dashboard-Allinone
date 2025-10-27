
package com.example.client.service;

import com.example.client.dto.TicketDto;
import com.example.client.entity.Ticket;
import com.example.client.exception.ResourceNotFoundException;
import com.example.client.repository.TicketRepository;
import com.example.client.util.MapperUtil;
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

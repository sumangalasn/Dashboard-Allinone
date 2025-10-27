
package com.example.client.service;

import com.example.client.dto.TicketDto;
import java.util.List;

public interface TicketService {
    List<TicketDto> getAll();
    TicketDto getById(Long id);
    TicketDto create(TicketDto dto);
    TicketDto update(Long id, TicketDto dto);
    void delete(Long id);
}

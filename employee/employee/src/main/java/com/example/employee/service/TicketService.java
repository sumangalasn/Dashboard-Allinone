
package com.example.employee.service;

import com.example.employee.dto.TicketDto;
import java.util.List;

public interface TicketService {
    List<TicketDto> getAll();
    TicketDto getById(Long id);
    TicketDto create(TicketDto dto);
    TicketDto update(Long id, TicketDto dto);
    void delete(Long id);
}

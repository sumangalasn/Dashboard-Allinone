
package com.example.employee.service;

import com.example.employee.dto.InvoiceDto;
import java.util.List;

public interface InvoiceService {
    List<InvoiceDto> getAll();
    InvoiceDto getById(Long id);
    InvoiceDto create(InvoiceDto dto);
    InvoiceDto update(Long id, InvoiceDto dto);
    void delete(Long id);
}

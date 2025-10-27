
package com.example.admin.service;

import com.example.admin.dto.InvoiceDto;
import java.util.List;

public interface InvoiceService {
    List<InvoiceDto> getAll();
    InvoiceDto getById(Long id);
    InvoiceDto create(InvoiceDto dto);
    InvoiceDto update(Long id, InvoiceDto dto);
    void delete(Long id);
}

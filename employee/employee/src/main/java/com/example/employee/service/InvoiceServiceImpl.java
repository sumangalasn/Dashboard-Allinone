
package com.example.employee.service;

import com.example.employee.dto.InvoiceDto;
import com.example.employee.entity.Invoice;
import com.example.employee.exception.ResourceNotFoundException;
import com.example.employee.repository.InvoiceRepository;
import com.example.employee.util.MapperUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository repo;

    public InvoiceServiceImpl(InvoiceRepository repo) { this.repo = repo; }

    @Override
    public List<InvoiceDto> getAll() {
        return repo.findAll().stream().map(MapperUtil::toInvoiceDto).collect(Collectors.toList());
    }

    @Override
    public InvoiceDto getById(Long id) {
        return repo.findById(id).map(MapperUtil::toInvoiceDto)
                .orElseThrow(() -> new ResourceNotFoundException("Invoice not found: " + id));
    }

    @Override
    public InvoiceDto create(InvoiceDto dto) {
        Invoice i = MapperUtil.toInvoice(dto);
        i.setIssuedAt(LocalDateTime.now());
        i = repo.save(i);
        return MapperUtil.toInvoiceDto(i);
    }

    @Override
    public InvoiceDto update(Long id, InvoiceDto dto) {
        Invoice existing = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Invoice not found: " + id));
        existing.setAmount(dto.getAmount());
        existing.setPaid(dto.isPaid());
        existing = repo.save(existing);
        return MapperUtil.toInvoiceDto(existing);
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("Invoice not found: " + id);
        repo.deleteById(id);
    }
}

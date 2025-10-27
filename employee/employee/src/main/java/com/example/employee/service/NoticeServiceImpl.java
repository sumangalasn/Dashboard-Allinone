
package com.example.employee.service;

import com.example.employee.dto.NoticeDto;
import com.example.employee.repository.NoticeRepository;
import com.example.employee.util.MapperUtil;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class NoticeServiceImpl implements NoticeService {

    private final NoticeRepository repo;

    public NoticeServiceImpl(NoticeRepository repo) { this.repo = repo; }

    @Override
    public List<NoticeDto> getAll() {
        return repo.findAll().stream().map(MapperUtil::toNoticeDto).collect(Collectors.toList());
    }

    @Override
    public NoticeDto getById(Long id) {
        return repo.findById(id).map(MapperUtil::toNoticeDto).orElse(null);
    }
}

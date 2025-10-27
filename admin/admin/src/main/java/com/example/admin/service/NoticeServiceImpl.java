
package com.example.admin.service;

import com.example.admin.dto.NoticeDto;
import com.example.admin.repository.NoticeRepository;
import com.example.admin.util.MapperUtil;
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

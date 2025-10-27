
package com.example.admin.service;

import com.example.admin.dto.NoticeDto;
import java.util.List;

public interface NoticeService {
    List<NoticeDto> getAll();
    NoticeDto getById(Long id);
}

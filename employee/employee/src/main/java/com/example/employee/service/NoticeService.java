
package com.example.employee.service;

import com.example.employee.dto.NoticeDto;
import java.util.List;

public interface NoticeService {
    List<NoticeDto> getAll();
    NoticeDto getById(Long id);
}

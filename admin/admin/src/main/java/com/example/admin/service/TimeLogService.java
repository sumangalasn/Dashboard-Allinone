
package com.example.admin.service;

import com.example.admin.dto.TimeLogDto;
import java.util.List;

public interface TimeLogService {
    List<TimeLogDto> getByEmployee(Long employeeId);
    TimeLogDto create(TimeLogDto dto);
    void delete(Long id);
}


package com.example.employee.service;

import com.example.employee.dto.TimeLogDto;
import java.util.List;

public interface TimeLogService {
    List<TimeLogDto> getByEmployee(Long employeeId);
    TimeLogDto create(TimeLogDto dto);
    void delete(Long id);
}

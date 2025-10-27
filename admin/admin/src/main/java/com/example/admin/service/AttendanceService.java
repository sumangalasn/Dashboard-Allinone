
package com.example.admin.service;

import com.example.admin.dto.AttendanceDto;
import java.time.LocalDate;
import java.util.List;

public interface AttendanceService {
    List<AttendanceDto> getForRange(Long employeeId, LocalDate start, LocalDate end);
    AttendanceDto create(AttendanceDto dto);
    void delete(Long id);
}

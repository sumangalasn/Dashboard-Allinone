
package com.example.employee.service;

import com.example.employee.dto.AttendanceDto;
import java.time.LocalDate;
import java.util.List;

public interface AttendanceService {
    List<AttendanceDto> getForRange(Long employeeId, LocalDate start, LocalDate end);
    AttendanceDto create(AttendanceDto dto);
    void delete(Long id);
}

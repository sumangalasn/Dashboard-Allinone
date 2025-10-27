
package com.example.employee.service;

import com.example.employee.dto.AttendanceDto;
import com.example.employee.entity.Attendance;
import com.example.employee.repository.AttendanceRepository;
import com.example.employee.exception.ResourceNotFoundException;
import com.example.employee.util.MapperUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository repo;

    public AttendanceServiceImpl(AttendanceRepository repo) { this.repo = repo; }

    @Override
    public List<AttendanceDto> getForRange(Long employeeId, LocalDate start, LocalDate end) {
        return repo.findByEmployeeIdAndDateBetween(employeeId, start, end).stream().map(MapperUtil::toAttendanceDto).collect(Collectors.toList());
    }

    @Override
    public AttendanceDto create(AttendanceDto dto) {
        Attendance a = MapperUtil.toAttendance(dto);
        a = repo.save(a);
        return MapperUtil.toAttendanceDto(a);
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("Attendance not found: " + id);
        repo.deleteById(id);
    }
}

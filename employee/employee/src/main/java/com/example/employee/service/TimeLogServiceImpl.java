
package com.example.employee.service;

import com.example.employee.dto.TimeLogDto;
import com.example.employee.entity.TimeLog;
import com.example.employee.exception.ResourceNotFoundException;
import com.example.employee.repository.TimeLogRepository;
import com.example.employee.util.MapperUtil;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TimeLogServiceImpl implements TimeLogService {

    private final TimeLogRepository repo;

    public TimeLogServiceImpl(TimeLogRepository repo) { this.repo = repo; }

    @Override
    public List<TimeLogDto> getByEmployee(Long employeeId) {
        return repo.findByEmployeeId(employeeId).stream().map(MapperUtil::toTimeLogDto).collect(Collectors.toList());
    }

    @Override
    public TimeLogDto create(TimeLogDto dto) {
        TimeLog t = MapperUtil.toTimeLog(dto);
        t = repo.save(t);
        return MapperUtil.toTimeLogDto(t);
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("TimeLog not found: " + id);
        repo.deleteById(id);
    }
}

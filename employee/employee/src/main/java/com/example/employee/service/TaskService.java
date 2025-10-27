
package com.example.employee.service;

import com.example.employee.dto.TaskDto;
import java.util.List;

public interface TaskService {
    List<TaskDto> getTasksForEmployee(Long employeeId);
    TaskDto getById(Long id);
    TaskDto create(TaskDto dto);
    TaskDto update(Long id, TaskDto dto);
    void delete(Long id);
}

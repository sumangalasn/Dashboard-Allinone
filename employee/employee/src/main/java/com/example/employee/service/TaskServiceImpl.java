
package com.example.employee.service;

import com.example.employee.dto.TaskDto;
import com.example.employee.entity.Task;
import com.example.employee.exception.ResourceNotFoundException;
import com.example.employee.repository.TaskRepository;
import com.example.employee.util.MapperUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repo;

    public TaskServiceImpl(TaskRepository repo) { this.repo = repo; }

    @Override
    public List<TaskDto> getTasksForEmployee(Long employeeId) {
        return repo.findByAssignedTo(employeeId).stream().map(MapperUtil::toTaskDto).collect(Collectors.toList());
    }

    @Override
    public TaskDto getById(Long id) {
        return repo.findById(id).map(MapperUtil::toTaskDto)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found: " + id));
    }

    @Override
    public TaskDto create(TaskDto dto) {
        Task t = MapperUtil.toTask(dto);
        t = repo.save(t);
        return MapperUtil.toTaskDto(t);
    }

    @Override
    public TaskDto update(Long id, TaskDto dto) {
        Task existing = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task not found: " + id));
        existing.setTitle(dto.getTitle());
        existing.setDescription(dto.getDescription());
        existing.setStatus(dto.getStatus());
        existing.setDueDate(dto.getDueDate());
        existing = repo.save(existing);
        return MapperUtil.toTaskDto(existing);
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("Task not found: " + id);
        repo.deleteById(id);
    }
}

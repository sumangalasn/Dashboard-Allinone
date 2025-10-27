
package com.example.admin.service;

import com.example.admin.dto.EmployeeDashboardDto;
import com.example.admin.dto.TaskDto;
import com.example.admin.repository.ProjectRepository;
import com.example.admin.repository.TaskRepository;
import com.example.admin.repository.TimeLogRepository;
import com.example.admin.util.MapperUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeDashboardServiceImpl implements EmployeeDashboardService {

    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;
    private final TimeLogRepository timeLogRepository;

    public EmployeeDashboardServiceImpl(ProjectRepository projectRepository,
                                        TaskRepository taskRepository,
                                        TimeLogRepository timeLogRepository) {
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
        this.timeLogRepository = timeLogRepository;
    }

    @Override
    public EmployeeDashboardDto getDashboardForEmployee(Long employeeId) {
        EmployeeDashboardDto dto = new EmployeeDashboardDto();
        dto.setEmployeeId(employeeId);

        long assignedProjects = projectRepository.countByClientId(employeeId); // placeholder: adapt if you have employee-project link
        dto.setTotalAssignedProjects(assignedProjects);

        long openTasks = taskRepository.countByAssignedToAndStatus(employeeId, "TODO");
        dto.setTotalOpenTasks(openTasks);

        LocalDateTime startOfDay = LocalDateTime.now().with(LocalTime.MIN);
        LocalDateTime endOfDay = LocalDateTime.now().with(LocalTime.MAX);
        long dueToday = taskRepository.countByAssignedToAndDueDateBetween(employeeId, startOfDay, endOfDay);
        dto.setTasksDueToday(dueToday);

        List<TaskDto> recent = taskRepository.findTop5ByAssignedToOrderByDueDateAsc(employeeId)
                .stream().map(MapperUtil::toTaskDto).collect(Collectors.toList());
        dto.setRecentTasks(recent);

        long totalMinutes = timeLogRepository.findByEmployeeId(employeeId).stream().mapToLong(t -> t.getMinutes()).sum();
        dto.setTotalTimeLoggedMinutes(totalMinutes);

        return dto;
    }
}

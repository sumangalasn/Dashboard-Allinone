
package com.example.employee.repository;

import com.example.employee.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByAssignedTo(Long employeeId);
    long countByAssignedToAndStatus(Long employeeId, String status);
    long countByAssignedToAndDueDateBetween(Long employeeId, LocalDateTime start, LocalDateTime end);
    List<Task> findTop5ByAssignedToOrderByDueDateAsc(Long employeeId);
}


package com.example.employee.repository;

import com.example.employee.entity.TimeLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TimeLogRepository extends JpaRepository<TimeLog, Long> {
    List<TimeLog> findByEmployeeId(Long employeeId);
}

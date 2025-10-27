
package com.example.admin.repository;

import com.example.admin.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByEmployeeIdAndDateBetween(Long employeeId, LocalDate start, LocalDate end);
    long countByEmployeeIdAndDateBetween(Long employeeId, LocalDate start, LocalDate end);
}

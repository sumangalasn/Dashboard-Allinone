
package com.example.employee.repository;

import com.example.employee.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    long countByClientId(Long clientId);
    long countByClientIdAndStatus(Long clientId, String status);
    List<Project> findTop5ByClientIdOrderByUpdatedAtDesc(Long clientId);
}

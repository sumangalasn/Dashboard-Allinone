
package com.example.admin.repository;

import com.example.admin.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    long countByClientId(Long clientId);
    long countByClientIdAndStatus(Long clientId, String status);
    List<Project> findTop5ByClientIdOrderByUpdatedAtDesc(Long clientId);
    // helper methods for admin: count by status across all clients
    long countByStatus(String status);
    default long countByClientIdAndStatusNot(Long clientId, String status) {
        // placeholder: admin usage may call countByStatusNegation
        return count() - countByStatus(status);
    }
}

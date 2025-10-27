
package com.example.admin.repository;

import com.example.admin.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    long countByClientId(Long clientId);
    long countByClientIdAndStatus(Long clientId, String status);
    long countByStatus(String status);
}


package com.example.employee.repository;

import com.example.employee.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    long countByClientId(Long clientId);
    long countByClientIdAndStatus(Long clientId, String status);
}


package com.example.employee.repository;

import com.example.employee.entity.StickyNote;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StickyNoteRepository extends JpaRepository<StickyNote, Long> {
    long countByClientId(Long clientId);
}

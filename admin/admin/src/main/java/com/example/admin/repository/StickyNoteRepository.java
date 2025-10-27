
package com.example.admin.repository;

import com.example.admin.entity.StickyNote;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StickyNoteRepository extends JpaRepository<StickyNote, Long> {
    long countByClientId(Long clientId);
}

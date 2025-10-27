
package com.example.client.repository;

import com.example.client.entity.StickyNote;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StickyNoteRepository extends JpaRepository<StickyNote, Long> {
    long countByClientId(Long clientId);
}

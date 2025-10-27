
package com.example.employee.repository;

import com.example.employee.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByToUserId(Long toUserId);
    List<Message> findByFromUserId(Long fromUserId);
}

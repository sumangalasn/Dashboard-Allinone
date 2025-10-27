
package com.example.employee.service;

import com.example.employee.dto.MessageDto;
import java.util.List;

public interface MessageService {
    List<MessageDto> getInbox(Long userId);
    MessageDto send(MessageDto dto);
}

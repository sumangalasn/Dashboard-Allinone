
package com.example.admin.service;

import com.example.admin.dto.MessageDto;
import java.util.List;

public interface MessageService {
    List<MessageDto> getInbox(Long userId);
    MessageDto send(MessageDto dto);
}


package com.example.employee.service;

import com.example.employee.dto.MessageDto;
import com.example.employee.entity.Message;
import com.example.employee.repository.MessageRepository;
import com.example.employee.util.MapperUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MessageServiceImpl implements MessageService {

    private final MessageRepository repo;

    public MessageServiceImpl(MessageRepository repo) { this.repo = repo; }

    @Override
    public List<MessageDto> getInbox(Long userId) {
        return repo.findByToUserId(userId).stream().map(MapperUtil::toMessageDto).collect(Collectors.toList());
    }

    @Override
    public MessageDto send(MessageDto dto) {
        Message m = MapperUtil.toMessage(dto);
        m.setSentAt(LocalDateTime.now());
        m = repo.save(m);
        return MapperUtil.toMessageDto(m);
    }
}

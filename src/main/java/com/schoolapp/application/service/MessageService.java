package com.schoolapp.application.service;

import com.schoolapp.application.dto.MessageDto;
import com.schoolapp.application.mapper.MessageMapper;
import com.schoolapp.application.port.in.MessageUseCase;
import com.schoolapp.application.port.out.MessageRepositoryPort;
import com.schoolapp.application.port.out.UserRepositoryPort;
import com.schoolapp.domain.model.Message;
import com.schoolapp.domain.model.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service for message operations.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class MessageService implements MessageUseCase {
    
    private final MessageRepositoryPort messageRepositoryPort;
    private final UserRepositoryPort userRepositoryPort;
    private final MessageMapper messageMapper;
    
    @Override
    public List<MessageDto> getMessages(String userId) {
        log.info("Getting messages for user: {}", userId);
        
        User user = userRepositoryPort.findById(Long.valueOf(userId))
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        List<Message> messages = messageRepositoryPort.findByRecipientOrderByCreatedAtDesc(user);
        List<MessageDto> messageDtos = messageMapper.toDtoList(messages);
        
        log.info("Retrieved {} messages for user: {}", messages.size(), userId);
        return messageDtos;
    }
} 
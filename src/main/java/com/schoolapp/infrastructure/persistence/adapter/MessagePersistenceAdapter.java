package com.schoolapp.infrastructure.persistence.adapter;

import com.schoolapp.application.port.out.MessageRepositoryPort;
import com.schoolapp.domain.model.Message;
import com.schoolapp.domain.model.User;
import com.schoolapp.infrastructure.persistence.repository.MessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Adapter for message persistence operations.
 */
@Component
@RequiredArgsConstructor
public class MessagePersistenceAdapter implements MessageRepositoryPort {
    
    private final MessageRepository messageRepository;
    
    @Override
    public List<Message> findByRecipientOrderByCreatedAtDesc(User recipient) {
        return messageRepository.findByRecipientOrderByCreatedAtDesc(recipient);
    }
} 
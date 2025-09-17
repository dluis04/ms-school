package com.schoolapp.application.port.out;

import com.schoolapp.domain.model.Message;
import com.schoolapp.domain.model.User;

import java.util.List;

/**
 * Port for message repository operations.
 */
public interface MessageRepositoryPort {
    
    /**
     * Find all messages by recipient.
     * @param recipient the recipient user
     * @return list of messages
     */
    List<Message> findByRecipientOrderByCreatedAtDesc(User recipient);
} 
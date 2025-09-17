package com.schoolapp.application.port.in;

import com.schoolapp.application.dto.MessageDto;

import java.util.List;

/**
 * Port for message use cases.
 */
public interface MessageUseCase {
    
    /**
     * Get all messages for the authenticated user.
     * @param userId the user id
     * @return list of messages
     */
    List<MessageDto> getMessages(String userId);
} 
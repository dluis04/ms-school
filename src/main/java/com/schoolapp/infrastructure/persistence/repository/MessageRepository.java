package com.schoolapp.infrastructure.persistence.repository;

import com.schoolapp.domain.model.Message;
import com.schoolapp.domain.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for Message entity.
 */
@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
    
    /**
     * Find all messages by recipient.
     * @param recipient the recipient user
     * @return list of messages
     */
    List<Message> findByRecipientOrderByCreatedAtDesc(User recipient);
    
    /**
     * Find unread messages by recipient.
     * @param recipient the recipient user
     * @return list of unread messages
     */
    //List<Message> findByRecipientAndReadFalseOrderByCreatedAtDesc(User recipient);
    
    /**
     * Count unread messages by recipient.
     * @param recipient the recipient user
     * @return count of unread messages
     */
    //long countByRecipientAndReadFalse(User recipient);
} 
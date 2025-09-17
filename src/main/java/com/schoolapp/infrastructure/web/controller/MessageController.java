package com.schoolapp.infrastructure.web.controller;

import com.schoolapp.application.dto.MessageDto;
import com.schoolapp.application.port.in.MessageUseCase;
import com.schoolapp.infrastructure.web.util.SecurityUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Controller for message endpoints.
 */
@RestController
@RequestMapping("/messages")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Messages", description = "School messages for the parent")
public class MessageController {
    
    private final MessageUseCase messageUseCase;
    private final SecurityUtils securityUtils;
    
    @GetMapping
    @Operation(
        summary = "List messages sent to the parent",
        description = "Retrieve all messages for the authenticated parent",
        security = @SecurityRequirement(name = "bearerAuth")
    )
    public ResponseEntity<List<MessageDto>> getMessages() {
        String userId = securityUtils.getCurrentUserId();
        log.info("Messages request received for user: {}", userId);
        
        List<MessageDto> messages = messageUseCase.getMessages(userId);
        
        log.info("Retrieved {} messages for user: {}", messages.size(), userId);
        return ResponseEntity.ok(messages);
    }
} 
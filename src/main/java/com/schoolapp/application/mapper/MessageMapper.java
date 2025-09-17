package com.schoolapp.application.mapper;

import com.schoolapp.application.dto.MessageDto;
import com.schoolapp.domain.model.Message;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * Mapper for Message entity to DTOs.
 */
@Mapper(componentModel = "spring")
public interface MessageMapper {
    
    @Mapping(target = "id", source = "id", numberFormat = "#")
    @Mapping(target = "date", source = "createdAt")
    MessageDto toDto(Message message);
    
    List<MessageDto> toDtoList(List<Message> messages);
} 
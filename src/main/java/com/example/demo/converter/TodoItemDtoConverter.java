package com.example.demo.converter;

import com.example.demo.dto.TodoItemDto;
import com.example.demo.entity.TodoItem;
import lombok.NonNull;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;


@Component
public class TodoItemDtoConverter implements Converter<TodoItem, TodoItemDto> {

    @Override
    public @NonNull TodoItemDto convert(TodoItem source) {
        return new TodoItemDto(source.getId(), source.getNotes(), source.getDueDate(), source.isMarkAsComplete(), source.getCompletionDate(), source.getCreatedAt(), source.getUpdatedAt());
    }
}

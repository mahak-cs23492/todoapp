package com.example.Todo.dto;

public record ResponseDto(
        String id,
        String title,
        String description,
        boolean completed
) {
}

package com.example.Todo.service;
import com.example.Todo.dto.RequestDto;
import com.example.Todo.dto.ResponseDto;
import com.example.Todo.model.TodoModel;
import com.example.Todo.repository.todorepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class TodoService {

    private final todorepository repository;

    public TodoService(todorepository repository) {
        this.repository = repository;
    }
    public ResponseDto addTodo(RequestDto dto) {

        TodoModel todo = new TodoModel();
        todo.setTitle(dto.getTitle());
        todo.setDescription(dto.getDescription());
        todo.setCompleted(dto.isCompleted());

        TodoModel saved = repository.save(todo);

        return new ResponseDto(
                saved.getId(),
                saved.getTitle(),
                saved.getDescription(),
                saved.isCompleted()
        );
    }
    public List<ResponseDto> getAllTodos() {
        return repository.findAll()
                .stream()
                .map(t -> new ResponseDto(
                        t.getId(),
                        t.getTitle(),
                        t.getDescription(),
                        t.isCompleted()
                ))
                .toList();
    }
    public void deleteTodo(String id) {
        TodoModel todo = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        repository.delete(todo);
    }
    public ResponseDto updateTodo(String id, RequestDto dto) {

        TodoModel existingTodo = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        existingTodo.setTitle(dto.getTitle());
        existingTodo.setDescription(dto.getDescription());
        existingTodo.setCompleted(dto.isCompleted());

        TodoModel updated = repository.save(existingTodo);

        return new ResponseDto(
                updated.getId(),
                updated.getTitle(),
                updated.getDescription(),
                updated.isCompleted()
        );
    }

    public ResponseDto patchTodo(String id, Map<String, Object> updates) {

        TodoModel todo = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        if (updates.containsKey("title")) {
            todo.setTitle((String) updates.get("title"));
        }

        if (updates.containsKey("description")) {
            todo.setDescription((String) updates.get("description"));
        }

        if (updates.containsKey("completed")) {
            todo.setCompleted((Boolean) updates.get("completed"));
        }

        TodoModel updated = repository.save(todo);

        return new ResponseDto(
                updated.getId(),
                updated.getTitle(),
                updated.getDescription(),
                updated.isCompleted()
        );
    }
}
package com.example.Todo.controller;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
public class TodoController {

    private final TodoService service;
    private final JwtUtil jwtUtil;

    public TodoController(TodoService service, JwtUtil jwtUtil) {
        this.service = service;
        this.jwtUtil = jwtUtil;
    }

    private void checkToken(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new RuntimeException("Invalid Token");
        }
        String token = authHeader.substring(7);
        jwtUtil.validateTokenAndGetEmail(token);
    }

    @PostMapping("/add-todo")
    public TodoResponseDto addTodo(
            @RequestHeader("Authorization") String authHeader,
            @Valid @RequestBody TodoRequestDto todo) {

        checkToken(authHeader);
        return service.addTodo(todo);
    }

    @GetMapping("/todos")
    public List<TodoResponseDto> getTodos(
            @RequestHeader(value = "Authorization", required = false) String authHeader) {

        checkToken(authHeader);
        return service.getAllTodos();
    }

    @PutMapping("/update/{id}")
    public TodoResponseDto updateTodo(
            @PathVariable String id,
            @Valid @RequestBody TodoRequestDto todo) {

        return service.updateTodo(id, todo);
    }

    @PatchMapping("/patch/{id}")
    public TodoResponseDto patchTodo(
            @PathVariable String id,
            @RequestBody Map<String, Object> updates) {

        return service.patchTodo(id, updates);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteTodo(@PathVariable String id) {
        service.deleteTodo(id);
        return "Todo deleted successfully";
    }
}

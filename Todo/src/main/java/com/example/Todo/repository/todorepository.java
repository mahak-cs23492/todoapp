package com.example.Todo.repository;

import com.example.Todo.model.TodoModel;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface todorepository extends MongoRepository<TodoModel, String> {

}

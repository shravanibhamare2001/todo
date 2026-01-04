package com.example.todolist.demotodo.repo;


import com.example.todolist.demotodo.model.Todo;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TodoRepository extends MongoRepository<Todo, String> {
}


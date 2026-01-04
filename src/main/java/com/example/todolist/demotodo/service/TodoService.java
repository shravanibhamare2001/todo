package com.example.todolist.demotodo.service;



import com.example.todolist.demotodo.model.Todo;
import com.example.todolist.demotodo.repo.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    // Create
    public Todo createTodo(Todo todo) {
        return todoRepository.save(todo);
    }

    // Read
    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    // Update
    public Todo updateTodo(String id, Todo todo) {
        Todo existing = todoRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setTask(todo.getTask());
            existing.setCompleted(todo.isCompleted());
            return todoRepository.save(existing);
        }
        return null;
    }

    // Delete
    public void deleteTodo(String id) {
        todoRepository.deleteById(id);
    }
}


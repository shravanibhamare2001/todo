package com.example.todolist.demotodo.controller;




import com.example.todolist.demotodo.model.Todo;
import com.example.todolist.demotodo.service.TodoService;
import com.example.todolist.demotodo.service.TodoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.example.todolist.demotodo.service.TodoService;
@RestController
@RequestMapping("/todos")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    // Create
    @PostMapping
    public Todo createTodo(@RequestBody Todo todo) {
        return todoService.createTodo(todo);
    }

    // Read
    @GetMapping
    public List<Todo> getTodos() {
        return todoService.getAllTodos();
    }

    // Update
    @PutMapping("/{id}")
    public Todo updateTodo(@PathVariable String id, @RequestBody Todo todo) {
        return todoService.updateTodo(id, todo);
    }

    // Delete
    @DeleteMapping("/{id}")
    public String deleteTodo(@PathVariable String id) {
        todoService.deleteTodo(id);
        return "Todo deleted successfully";
    }
}



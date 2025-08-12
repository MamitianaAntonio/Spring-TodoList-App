package com.antonio.TodoListExample.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import com.antonio.TodoListExample.model.Todo;
import lombok.Getter;

@Getter
@Service
public class TodoService {
  private final List<Todo> todos = new ArrayList<>();

  public TodoService() {
    todos.add(new Todo(1L, "Apprendre Spring Boot", false));
    todos.add(new Todo(2L, "Faire une todo list", true));
    todos.add(new Todo(3L, "Se reposer", false));
  }
}

package com.antonio.TodoListExample.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Todo {
  private Long id;
  private String title;
  private boolean completed;
}

package com.todo_app.todo.repository;

import com.todo_app.todo.model.Status;
import com.todo_app.todo.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStatus(Status status);
}

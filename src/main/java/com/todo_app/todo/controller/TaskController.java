package com.todo_app.todo.controller;


import com.todo_app.todo.model.Status;
import com.todo_app.todo.model.Task;
import com.todo_app.todo.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import javax.swing.plaf.PanelUI;
import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service){
        this.service = service;
    }

    @PostMapping
    public Task create(@Valid @RequestBody Task task){
        return service.create(task);
    }
    @GetMapping
    public List<Task> getAll(){
        return  service.getAll();
    }
    @GetMapping("/{id}")
    public Task getById(@PathVariable Long id){
        return service.getById(id);
    }
    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @Valid @RequestBody Task task){
        return service.update(id, task);
    }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        service.delete(id);
        return "Task deleted";
    }
    @GetMapping("/status/{status}")
    public List<Task> getByStatus(@PathVariable Status status){
        return service.getByStatus(status);
    }

}

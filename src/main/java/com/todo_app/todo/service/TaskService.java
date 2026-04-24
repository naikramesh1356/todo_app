package com.todo_app.todo.service;


import com.todo_app.todo.model.Status;
import com.todo_app.todo.model.Task;
import com.todo_app.todo.repository.TaskRepository;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository){
        this.repository = repository;
    }
    public Task create(Task task){
        return repository.save(task);
    }
    public List<Task> getAll(){
        return repository.findAll();
    }

    public Task getById(Long id){
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));

    }
    public Task update(Long id, Task updated){
        Task task = getById(id);
        task.setTitle(updated.getTitle());
        task.setDescription(updated.getDescription());
        task.setDeadline(updated.getDeadline());
        task.setStatus(updated.getStatus());
        return repository.save(task);
    }
    public void delete(Long id){
        repository.deleteById(id);
    }
    public List<Task> getByStatus(Status status){
        return repository.findByStatus(status);
    }
}

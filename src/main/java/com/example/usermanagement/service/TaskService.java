package com.example.usermanagement.service;

import com.example.usermanagement.entity.Task;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface TaskService {
    Task create(Task task, Long projectId);
    List<Task> getAll();
    Task getById(Long id);
    Task update(Long id, Task task);
    void delete(Long id);
}

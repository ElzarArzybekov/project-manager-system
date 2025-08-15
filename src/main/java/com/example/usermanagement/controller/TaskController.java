package com.example.usermanagement.controller;

import com.example.usermanagement.entity.Task;
import com.example.usermanagement.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;
    @PostMapping
    public Task create(@RequestBody Task task, @RequestParam Long projectId) {
        return taskService.create(task,  projectId);
    }
    @GetMapping
    public List<Task> getAll() {
        return taskService.getAll();
    }
    @GetMapping("/{id}")
    public Task getById(@PathVariable Long id) {
        return taskService.getById(id);
    }
    @PutMapping("/{id}")
    public Task update(@RequestBody Long id, @RequestBody Task task) {
        return taskService.update(id, task);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        taskService.delete(id);
    }
}

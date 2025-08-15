package com.example.usermanagement.service;

import com.example.usermanagement.entity.Project;
import com.example.usermanagement.entity.Task;
import com.example.usermanagement.repository.ProjectRepository;
import com.example.usermanagement.repository.TaskRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;

    @Override
    public Task create(Task task, Long projectId) {
        Project project = projectRepository.findById(projectId).orElseThrow(() -> new RuntimeException("Project not found"));
        task.setProject(project);
        return taskRepository.save(task);
    }
    @Override
    public List<Task> getAll() {
        return taskRepository.findAll();
    }
    @Override
    public Task getById(Long id) {
        return taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
    }
    @Override
    public Task update(Long id, Task updatedTask) {
        Task task = getById(id);
        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        return taskRepository.save(task);
    }
    @Override
    public void delete(Long id) {
        Task task = getById(id);
        taskRepository.delete(task);
    }
}

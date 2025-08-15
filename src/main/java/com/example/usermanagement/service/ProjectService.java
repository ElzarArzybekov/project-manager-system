package com.example.usermanagement.service;

import java.util.List;
import com.example.usermanagement.entity.Project;

public interface ProjectService {
    List<Project> getAllProjects();
    Project createProject(Project project);
    void deleteProjectById(Long id);
    Project save(Project project);
}

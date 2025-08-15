package com.example.usermanagement.service;

import com.example.usermanagement.entity.Project;
import com.example.usermanagement.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository projectRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository){
        this.projectRepository = projectRepository;
    }
    @Override
    public List<Project> getAllProjects(){
        return projectRepository.findAll();
    }
    @Override
    public Project createProject(Project project){
        return projectRepository.save(project);
    }
    @Override
    public void deleteProjectById(Long id){
        projectRepository.deleteById(id);
    }
    @Override
    public Project save(Project project){
        return projectRepository.save(project);
    }
}

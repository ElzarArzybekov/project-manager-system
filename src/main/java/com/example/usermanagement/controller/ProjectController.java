package com.example.usermanagement.controller;

import com.example.usermanagement.dto.ProjectRequest;
import com.example.usermanagement.dto.ProjectResponse;
import com.example.usermanagement.entity.Project;
import com.example.usermanagement.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects")
public class ProjectController {
    private final ProjectService projectService;
    @Autowired
    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }
    @GetMapping
    public List<Project> getAllProjects(){
        return projectService.getAllProjects();
    }
   @DeleteMapping("/{id}")
    public void deleteProjectById(@PathVariable Long id){
        projectService.deleteProjectById(id);
    }
    public ResponseEntity<Project> create(@RequestBody Project project){
        return ResponseEntity.ok(projectService.save(project));
    }
    @PostMapping
    public ResponseEntity<ProjectResponse> createProject(@RequestBody ProjectRequest request) {
        Project project = Project.builder()
                .name(request.getName())
                .description(request.getDescription())
                .build();

        Project saved = projectService.save(project);

        ProjectResponse response = new ProjectResponse();
        response.setId(saved.getId());
        response.setName(saved.getName());
        response.setDescription(saved.getDescription());

        return ResponseEntity.ok(response);
    }

}

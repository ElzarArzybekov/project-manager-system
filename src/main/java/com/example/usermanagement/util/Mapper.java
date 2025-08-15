package com.example.usermanagement.util;

import com.example.usermanagement.dto.ProjectRequest;
import com.example.usermanagement.dto.TaskRequest;
import com.example.usermanagement.entity.Project;
import com.example.usermanagement.entity.Task;

public class Mapper {
    public static Project toProject(ProjectRequest request) {
        Project project = new Project();
        project.setName(request.getName());
        project.setDescription(request.getDescription());
        return project;
    }
    public static Task toTask(TaskRequest request){
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        return task;
    }
}

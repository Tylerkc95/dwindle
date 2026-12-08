package com.example.dwindle.contollers;
import com.example.dwindle.models.Project;
import com.example.dwindle.repositories.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProjectController {
    @Autowired
    private ProjectRepository projectRepository;

    @PostMapping("/projects")
    public Project createProject(@RequestBody Project project) {
        return projectRepository.save(project);
    }

    @GetMapping("/projects")
    public List<Project> getProjects() {
        return projectRepository.findAll();
    }

    @GetMapping("/projects/{id}")
    public Project getProject(@PathVariable int id) {
        return projectRepository.findById(id).orElse(null);
    }

    @PutMapping("/projects/{id}")
    public Project updateProject(@PathVariable int id, @RequestBody Project project) {
        project.setProjectId(id);
        return projectRepository.save(project);
    }

    @DeleteMapping("/projects/{id}")
    public void deleteProject(@PathVariable int id) {
        projectRepository.deleteById(id);
    }
}

package com.example.dwindle.controllers;
import com.example.dwindle.dto.ProjectDTO;
import com.example.dwindle.mappers.ProjectMapper;
import com.example.dwindle.models.Item;
import com.example.dwindle.models.Project;
import com.example.dwindle.repositories.ItemRepository;
import com.example.dwindle.repositories.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProjectController {
    @Autowired
    private ProjectRepository projectRepository;
    @Autowired
    ItemRepository itemRepository;
    @Autowired
    private ProjectMapper projectMapper;

    @PostMapping("/projects")
    public ProjectDTO createProject(@RequestBody ProjectDTO projectData) {
        Project project = projectRepository.save(projectMapper.toEntity(projectData));
        return projectMapper.toDto(project);
    }

    @GetMapping("/projects")
    public List<ProjectDTO> getProjects() {
        return projectRepository.findAll().stream().map(projectMapper::toDto).toList();
    }

    @GetMapping("/projects/{id}")
    public ProjectDTO getProject(@PathVariable int id) {
        return projectMapper.toDto(projectRepository.findById(id).orElseThrow(() -> new RuntimeException("Project not found: " + id)));
    }

    @PutMapping("/projects/{id}")
    public ProjectDTO updateProject(@PathVariable int id, @RequestBody ProjectDTO projectData) {
        Project project = projectMapper.toEntity(projectData);
        project.setProjectId(id);
        Project updatedProject = projectRepository.save(project);
        return projectMapper.toDto(updatedProject);
    }

    @DeleteMapping("/projects/{id}")
    public void deleteProject(@PathVariable int id) {
        Project project = projectRepository.findById(id).orElseThrow(() -> new RuntimeException("Project not found: " + id));
        List<Item> items = itemRepository.findByProjectProjectId(id);
        for (Item item : items) {
            item.setProject(null);
        }
        itemRepository.saveAll(items);
        projectRepository.deleteById(id);
    }
}

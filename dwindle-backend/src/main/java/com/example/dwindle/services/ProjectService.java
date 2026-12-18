package com.example.dwindle.services;

import com.example.dwindle.dto.ProjectDTO;
import com.example.dwindle.models.Project;
import com.example.dwindle.models.User;
import com.example.dwindle.repositories.ProjectRepository;
import com.example.dwindle.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    public Project createOrFindProject(ProjectDTO projectData) {
        if (projectData.getName() == null || projectData.getName().isBlank()) {
            return null;
        }

        String projectName = projectData.getName().trim();

        Project project = projectRepository.findByUserUserIdAndNameIgnoreCase(projectData.getUserId(),projectName).orElse(null);

        if (project == null) {
            User user = userRepository.findById(projectData.getUserId()).orElseThrow(() -> new RuntimeException("User not found: " + projectData.getUserId()));
            project = projectRepository.save(new Project(user, projectName)
            );
        }

        return project;
    }
}
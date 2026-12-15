package com.example.dwindle.mappers;

import com.example.dwindle.dto.ProjectDTO;
import com.example.dwindle.models.Item;
import com.example.dwindle.models.Project;
import com.example.dwindle.models.User;
import com.example.dwindle.repositories.ProjectRepository;
import com.example.dwindle.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProjectMapper {

    @Autowired
    private UserRepository userRepository;

    public ProjectDTO toDto(Project entity) {
        if (entity == null) return null;

        return new ProjectDTO(
                entity.getProjectId(),
                entity.getUser().getUserId(),
                entity.getName()
        );
    }

    public Project toEntity(ProjectDTO dto) {
        if (dto == null) return null;
        User user = userRepository.findById(dto.getUserId()).orElse(null);
        return new Project(
                user,
                dto.getName()
        );
    }
}

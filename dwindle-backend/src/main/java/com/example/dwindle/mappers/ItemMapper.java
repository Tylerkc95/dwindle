package com.example.dwindle.mappers;

import com.example.dwindle.dto.ProjectDTO;
import com.example.dwindle.models.*;
import com.example.dwindle.repositories.*;
import com.example.dwindle.services.ProjectService;
import org.hibernate.Length;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.example.dwindle.dto.ItemDTO;

import java.util.ArrayList;
import java.util.List;

@Component
public class ItemMapper {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ProjectRepository projectRepository;
    @Autowired
    private ProjectService projectService;

    public ItemDTO toDto(Item entity) {
        if (entity == null) return null;

        String projectName = entity.getProject() != null
                ? entity.getProject().getName()
                : null;

        return new ItemDTO(
                entity.getUser().getUserId(),
                projectName,
                entity.getName(),
                entity.getProgress(),
                entity.getDescription(),
                entity.getTag(),
                entity.getAction()
        );
    }

    public Item toEntity(ItemDTO dto) {
        if (dto == null) return null;

        User user = userRepository.findById(dto.getUserId()).orElseThrow(() -> new RuntimeException("User not found: " + dto.getUserId()));

        Project project = projectService.createOrFindProject(new ProjectDTO(dto.getUserId(), dto.getProjectName()));

        return new Item(
                user,
                project,
                dto.getName(),
                dto.getProgress(),
                dto.getTag(),
                dto.getAction(),
                dto.getDescription()
        );
    }
}


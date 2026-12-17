package com.example.dwindle.mappers;

import com.example.dwindle.models.*;
import com.example.dwindle.repositories.*;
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

    public ItemDTO toDto(Item entity) {
        if (entity == null) return null;
        Integer projectId = entity.getProject() != null ? entity.getProject().getProjectId() : null;

        return new ItemDTO(
                entity.getUser().getUserId(),
                projectId,
                entity.getName(),
                entity.getProgress(),
                entity.getTag(),
                entity.getAction(),
                entity.getDescription()
        );
    }

    public Item toEntity(ItemDTO dto) {
        if (dto == null) return null;
        User user = userRepository.findById(dto.getUserId()).orElseThrow(() -> new RuntimeException("User not found: " + dto.getUserId()));
        Project project = dto.getProjectId() != null
                ? projectRepository.findById(dto.getProjectId()).orElseThrow(() -> new RuntimeException("Project not found: " + dto.getProjectId()))
                : null;
        return new Item(
                user,
                project,
                dto.getName(),
                dto.getProgress(),
                dto.getDescription(),
                dto.getTag(),
                dto.getAction()
        );
    }
}


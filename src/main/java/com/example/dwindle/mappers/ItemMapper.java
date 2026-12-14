package com.example.dwindle.mappers;

import com.example.dwindle.models.Item;
import com.example.dwindle.models.Project;
import com.example.dwindle.models.User;
import com.example.dwindle.repositories.ProjectRepository;
import com.example.dwindle.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.example.dwindle.dto.ItemDTO;;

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
                entity.getItemId(),
                entity.getUser().getUserId(),
                projectId,
                entity.getName(),
                entity.getProgress(),
                entity.getDescription()
        );
    }

    public Item toEntity(ItemDTO dto) {
        if (dto == null) return null;
        User user = userRepository.findById(dto.getUserId()).orElse(null);
        Project project = projectRepository.findById(dto.getProjectId()).orElse(null);
        return new Item(
                dto.getName(),
                dto.getProgress(),
                dto.getDescription(),
                user,
                project
        );
    }
}


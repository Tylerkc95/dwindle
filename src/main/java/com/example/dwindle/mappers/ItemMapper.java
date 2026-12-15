package com.example.dwindle.mappers;

import com.example.dwindle.models.*;
import com.example.dwindle.repositories.ActionRepository;
import com.example.dwindle.repositories.ProjectRepository;
import com.example.dwindle.repositories.TagRepository;
import com.example.dwindle.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.example.dwindle.dto.ItemDTO;
import java.util.List;

@Component
public class ItemMapper {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ProjectRepository projectRepository;
    @Autowired
    private TagRepository tagRepository;
    @Autowired
    private ActionRepository actionRepository;

    public ItemDTO toDto(Item entity) {
        if (entity == null) return null;
        Integer projectId = entity.getProject() != null ? entity.getProject().getProjectId() : null;
        List<Integer> tagIds = entity.getTags().stream().map(Tag::getTagId).toList();
        List<Integer> actionIds = entity.getActions().stream().map(Action::getActionId).toList();

        return new ItemDTO(
                entity.getItemId(),
                entity.getUser().getUserId(),
                projectId,
                entity.getName(),
                entity.getProgress(),
                entity.getDescription(),
                tagIds,
                actionIds
        );
    }

    public Item toEntity(ItemDTO dto) {
        if (dto == null) return null;
        User user = userRepository.findById(dto.getUserId()).orElse(null);
        Project project = projectRepository.findById(dto.getProjectId()).orElse(null);
        List<Tag> tags = dto.getTagIds().stream().map(tagId -> tagRepository.findById(tagId).orElse(null)).toList();
        List<Action> actions = dto.getActionIds().stream().map(actionId -> actionRepository.findById(actionId).orElse(null)).toList();

        return new Item(
                dto.getName(),
                dto.getProgress(),
                dto.getDescription(),
                user,
                project,
                tags,
                actions
        );
    }
}


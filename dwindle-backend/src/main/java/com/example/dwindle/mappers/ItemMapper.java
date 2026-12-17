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
        User user = userRepository.findById(dto.getUserId()).orElseThrow(() -> new RuntimeException("User not found: " + dto.getUserId()));
        Project project = dto.getProjectId() != null
                ? projectRepository.findById(dto.getProjectId()).orElseThrow(() -> new RuntimeException("Project not found: " + dto.getProjectId()))
                : null;
        List<Tag> tags = dto.getTagIds()!= null
                ? dto.getTagIds().stream().map(tagId -> tagRepository.findById(tagId).orElseThrow(() -> new RuntimeException("Tag not found: " + tagId))).toList()
                : new ArrayList<>();
        List<Action> actions = dto.getActionIds()!= null
                ? dto.getActionIds().stream().map(actionId -> actionRepository.findById(actionId).orElseThrow(() -> new RuntimeException("Action not found: " + actionId))).toList()
                : new ArrayList<>();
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


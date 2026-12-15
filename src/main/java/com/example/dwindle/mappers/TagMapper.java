package com.example.dwindle.mappers;

import com.example.dwindle.dto.ItemDTO;
import com.example.dwindle.dto.TagDTO;
import com.example.dwindle.models.Item;
import com.example.dwindle.models.Project;
import com.example.dwindle.models.Tag;
import com.example.dwindle.models.User;
import com.example.dwindle.repositories.ProjectRepository;
import com.example.dwindle.repositories.TagRepository;
import com.example.dwindle.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TagMapper {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ProjectRepository projectRepository;
    @Autowired
    private TagRepository tagRepository;

    public TagDTO toDto(Tag entity) {
        if (entity == null) return null;

        return new TagDTO(
                entity.getTagId(),
                entity.getName()
        );
    }

    public Tag toEntity(TagDTO dto) {
        if (dto == null) return null;

        return new Tag(
                dto.getName()
        );
    }
}

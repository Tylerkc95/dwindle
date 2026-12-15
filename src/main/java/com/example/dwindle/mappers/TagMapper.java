package com.example.dwindle.mappers;

import com.example.dwindle.dto.TagDTO;
import com.example.dwindle.models.Tag;
import org.springframework.stereotype.Component;

@Component
public class TagMapper {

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

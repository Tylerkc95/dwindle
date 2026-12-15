package com.example.dwindle.mappers;

import com.example.dwindle.dto.ActionDTO;
import com.example.dwindle.models.Action;
import org.springframework.stereotype.Component;

@Component
public class ActionMapper {
    public ActionDTO toDto(Action entity) {
        if (entity == null) return null;

        return new ActionDTO(
                entity.getActionId(),
                entity.getName()
        );
    }

    public Action toEntity(ActionDTO dto) {
        if (dto == null) return null;

        return new Action(
                dto.getName()
        );
    }
}

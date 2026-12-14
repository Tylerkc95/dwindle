package com.example.dwindle.mappers;

import com.example.dwindle.dto.UserDTO;
import com.example.dwindle.models.User;
import com.example.dwindle.models.Project;
import com.example.dwindle.models.User;
import com.example.dwindle.repositories.ProjectRepository;
import com.example.dwindle.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

;

@Component
public class UserMapper {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ProjectRepository projectRepository;

    public UserDTO toDto(User entity) {
        if (entity == null) return null;

        return new UserDTO(
                entity.getUserId(),
                entity.getEmail(),
                entity.getName(),
                entity.getPreferences()
        );
    }

    public User toEntity(UserDTO dto) {
        if (dto == null) return null;

        return new User(
                dto.getEmail(),
                dto.getName(),
                dto.getPreferences()
        );
    }
}

package com.example.dwindle.contollers;
import com.example.dwindle.dto.UserDTO;
import com.example.dwindle.mappers.UserMapper;
import com.example.dwindle.models.User;
import com.example.dwindle.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserMapper userMapper;

    // @RequestMapping("/users")

    @PostMapping("/users")
    public UserDTO createUser(@RequestBody UserDTO userData) {
        User user = userMapper.toEntity(userData);
        return userMapper.toDto(userRepository.save(user));
    }

    @GetMapping("/users")
    public List<UserDTO> getUsers() {
        return userRepository.findAll().stream().map(userMapper::toDto)
                .toList();
    }

    @GetMapping("/users/{id}")
    public UserDTO getUser(@PathVariable int id) {
        return userRepository.findById(id).map(userMapper::toDto)
                .orElseThrow(() -> new RuntimeException("User not found: " + id));
    }

    @PutMapping("/users/{id}")
    public UserDTO updateUser(@PathVariable int id, @RequestBody UserDTO userData) {
        User user = userMapper.toEntity(userData);
        user.setUserId(id);
        return userMapper.toDto(userRepository.save(user));
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable int id) {
        userRepository.deleteById(id);
    }
}

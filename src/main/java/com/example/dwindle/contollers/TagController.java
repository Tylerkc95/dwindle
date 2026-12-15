package com.example.dwindle.contollers;
import com.example.dwindle.dto.TagDTO;
import com.example.dwindle.mappers.TagMapper;
import com.example.dwindle.models.Tag;
import com.example.dwindle.repositories.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.stream.Collectors;

import java.util.List;

@RestController
public class TagController {
    @Autowired
    private TagRepository tagRepository;
    @Autowired
    private TagMapper tagMapper;

    @PostMapping("/tags")
    public TagDTO createTag(@RequestBody TagDTO tagData) {
        Tag tag = tagMapper.toEntity(tagData);
        return tagMapper.toDto(tagRepository.save(tag));
    }

    @GetMapping("/tags")
    public List<TagDTO> getTags() {
        return tagRepository.findAll().stream().map(tagMapper::toDto).toList();
    }

    @GetMapping("/tags/{id}")
    public TagDTO getTag(@PathVariable int id) {
        return tagMapper.toDto(tagRepository.findById(id).orElseThrow(() -> new RuntimeException("Tag not found: " + id)));
    }

    @PutMapping("/tags/{id}")
    public TagDTO updateTag(@PathVariable int id, @RequestBody TagDTO tagData) {
        Tag tag = tagMapper.toEntity(tagData);
        tag.setTagId(id);
        return tagMapper.toDto(tagRepository.save(tag));
    }

    @DeleteMapping("/tags/{id}")
    public void deleteTag(@PathVariable int id) {
        tagRepository.deleteById(id);
    }
}

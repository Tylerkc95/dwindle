package com.example.dwindle.contollers;
import com.example.dwindle.models.Tag;
import com.example.dwindle.repositories.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TagController {
    @Autowired
    private TagRepository tagRepository;

    @PostMapping("/tags")
    public Tag createTag(@RequestBody Tag tag) {
        return tagRepository.save(tag);
    }

    @GetMapping("/tags")
    public List<Tag> getTags() {
        return tagRepository.findAll();
    }

    @GetMapping("/tags/{id}")
    public Tag getTag(@PathVariable int id) {
        return tagRepository.findById(id).orElse(null);
    }

    @PutMapping("/tags/{id}")
    public Tag updateTag(@PathVariable int id, @RequestBody Tag tag) {
        tag.setTagId(id);
        return tagRepository.save(tag);
    }

    @DeleteMapping("/tags/{id}")
    public void deleteTag(@PathVariable int id) {
        tagRepository.deleteById(id);
    }
}

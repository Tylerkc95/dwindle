package com.example.dwindle.contollers;
import com.example.dwindle.dto.ActionDTO;
import com.example.dwindle.mappers.ActionMapper;
import com.example.dwindle.models.Action;
import com.example.dwindle.repositories.ActionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ActionController {
    @Autowired
    private ActionRepository actionRepository;
    @Autowired
    private ActionMapper actionMapper;

    @PostMapping("/actions")
    public ActionDTO createAction(@RequestBody ActionDTO actionData) {
        return actionMapper.toDto(actionRepository.save(actionMapper.toEntity(actionData)));
    }

    @GetMapping("/actions")
    public List<ActionDTO> getActions() {
        return actionRepository.findAll().stream().map(actionMapper::toDto).toList();
    }

    @GetMapping("/actions/{id}")
    public ActionDTO getAction(@PathVariable int id) {
        return actionMapper.toDto(actionRepository.findById(id).orElseThrow(() -> new RuntimeException("Action not found: " + id)));
    }

    @PutMapping("/actions/{id}")
    public ActionDTO updateAction(@PathVariable int id, @RequestBody ActionDTO actionData) {
        Action action = actionMapper.toEntity(actionData);
        action.setActionId(id);
        return actionMapper.toDto(actionRepository.save(action));
    }

    @DeleteMapping("/actions/{id}")
    public void deleteAction(@PathVariable int id) {
        actionRepository.deleteById(id);
    }
}



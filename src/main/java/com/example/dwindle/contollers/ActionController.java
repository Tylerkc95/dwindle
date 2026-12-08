package com.example.dwindle.contollers;
import com.example.dwindle.models.Action;
import com.example.dwindle.repositories.ActionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ActionController {
    @Autowired
    private ActionRepository actionRepository;

    @PostMapping("/actions")
    public Action createAction(@RequestBody Action action) {
        return actionRepository.save(action);
    }

    @GetMapping("/actions")
    public List<Action> getActions() {
        return actionRepository.findAll();
    }

    @GetMapping("/actions/{id}")
    public Action getAction(@PathVariable int id) {
        return actionRepository.findById(id).orElse(null);
    }

    @PutMapping("/actions/{id}")
    public Action updateAction(@PathVariable int id, @RequestBody Action action) {
        action.setActionId(id);
        return actionRepository.save(action);
    }

    @DeleteMapping("/actions/{id}")
    public void deleteAction(@PathVariable int id) {
        actionRepository.deleteById(id);
    }
}



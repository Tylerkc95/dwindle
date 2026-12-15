package com.example.dwindle.contollers;
import com.example.dwindle.models.Message;
import com.example.dwindle.repositories.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MessageController {
    @Autowired
    private MessageRepository messageRepository;

    @PostMapping("/messages")
    public Message createMessage(@RequestBody Message message) {
        return messageRepository.save(message);
    }

    @GetMapping("/messages")
    public List<Message> getMessages() {
        return messageRepository.findAll();
    }

    @GetMapping("/messages/{id}")
    public Message getMessage(@PathVariable int id) {
        return messageRepository.findById(id).orElseThrow(() -> new RuntimeException("Message not found: " + id));
    }

    @PutMapping("/messages/{id}")
    public Message updateMessage(@PathVariable int id, @RequestBody Message message) {
        message.setMessageId(id);
        return messageRepository.save(message);
    }

    @DeleteMapping("/messages/{id}")
    public void deleteMessage(@PathVariable int id) {
        messageRepository.deleteById(id);
    }
}


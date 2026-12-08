package com.example.dwindle.contollers;
import com.example.dwindle.models.Item;
import com.example.dwindle.models.User;
import com.example.dwindle.repositories.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ItemController {
    @Autowired
    private ItemRepository itemRepository;

    @PostMapping("/items")
    public Item createItem(@RequestBody Item item) {
        return itemRepository.save(item);
    }

    @GetMapping("/items")
    public List<Item> getItems() {
        return itemRepository.findAll();
    }

    @GetMapping("/items/{id}")
    public Item getItem(@PathVariable int id) {
        return itemRepository.findById(id).orElse(null);
    }

    @PutMapping("/items/{id}")
    public Item updateItem(@PathVariable int id, @RequestBody Item item) {
        item.setItemId(id);
        return itemRepository.save(item);
    }

    @DeleteMapping("/items/{id}")
    public void deleteItem(@PathVariable int id) {
        itemRepository.deleteById(id);
    }
}


package com.example.dwindle.contollers;
import com.example.dwindle.dto.ItemDTO;
import com.example.dwindle.dto.UserDTO;
import com.example.dwindle.mappers.ItemMapper;
import com.example.dwindle.models.Item;
import com.example.dwindle.models.Project;
import com.example.dwindle.models.User;
import com.example.dwindle.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ItemController {

    @Autowired
    private ItemRepository itemRepository;
    @Autowired
    private ItemMapper itemMapper;

    @PostMapping("/items")
    public Item createItem(@RequestBody ItemDTO itemData) {
        return itemRepository.save(itemMapper.toEntity(itemData));
    }

    @GetMapping("/items")
    public List<Item> getItems() {
        return itemRepository.findAll();
    }

    @GetMapping("/items/{id}")
    public Item getItem(@PathVariable int id) {
        return itemRepository.findById(id).orElseThrow(() -> new RuntimeException("Item not found: " + id));
    }

    @GetMapping("/users/{userId}/items")
    public List<Item> getItemsByUserId(@PathVariable int userId) {
        return itemRepository.findByUserUserId(userId);
    }

    @PutMapping("/items/{id}")
    public Item updateItem(@PathVariable int id, @RequestBody ItemDTO itemData) {
        Item item = itemMapper.toEntity(itemData);
        item.setItemId(id);
        return itemRepository.save(item);
    }

    @DeleteMapping("/items/{id}")
    public void deleteItem(@PathVariable int id) {
        itemRepository.deleteById(id);
    }
}


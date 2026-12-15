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
    public ItemDTO createItem(@RequestBody ItemDTO itemData) {
        return itemMapper.toDto(itemRepository.save(itemMapper.toEntity(itemData)));
    }

    @GetMapping("/items")
    public List<ItemDTO> getItems() {
        return itemRepository.findAll().stream().map(item -> itemMapper.toDto(item))
                .toList();
    }

    @GetMapping("/items/{id}")
    public ItemDTO getItem(@PathVariable int id) {
        return itemMapper.toDto(itemRepository.findById(id).orElseThrow(() -> new RuntimeException("Item not found: " + id)));
    }

    @GetMapping("/users/{userId}/items")
    public List<ItemDTO> getItemsByUserId(@PathVariable int userId) {
        return itemRepository.findByUserUserId(userId).stream().map(item -> itemMapper.toDto(item)).toList();
    }

    @PutMapping("/items/{id}")
    public ItemDTO updateItem(@PathVariable int id, @RequestBody ItemDTO itemData) {
        Item item = itemMapper.toEntity(itemData);
        item.setItemId(id);
        return itemMapper.toDto(itemRepository.save(item));
    }

    @DeleteMapping("/items/{id}")
    public void deleteItem(@PathVariable int id) {
        itemRepository.deleteById(id);
    }
}


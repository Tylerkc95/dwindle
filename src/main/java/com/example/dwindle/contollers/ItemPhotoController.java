package com.example.dwindle.contollers;
import com.example.dwindle.dto.ItemPhotoDTO;
import com.example.dwindle.mappers.ItemPhotoMapper;
import com.example.dwindle.models.ItemPhoto;
import com.example.dwindle.repositories.ItemPhotoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ItemPhotoController {
    @Autowired
    private ItemPhotoRepository itemPhotoRepository;

    @Autowired
    private ItemPhotoMapper itemPhotoMapper;

    @PostMapping("/itemphotos")
    public ItemPhotoDTO createItemPhoto(@RequestBody ItemPhotoDTO itemPhotoData) {
        ItemPhoto itemPhoto = itemPhotoMapper.toEntity(itemPhotoData);
        return itemPhotoMapper.toDto(itemPhotoRepository.save(itemPhoto));
    }

    @GetMapping("/itemphotos")
    public List<ItemPhotoDTO> getItemPhotos() {
        return itemPhotoRepository.findAll().stream().map(itemPhotoMapper::toDto).toList();
    }

    @GetMapping("/itemphotos/{id}")
    public ItemPhotoDTO getItemPhoto(@PathVariable int id) {
        return itemPhotoMapper.toDto(itemPhotoRepository.findById(id).orElseThrow(() -> new RuntimeException("ItemPhoto not found: " + id)));
    }

    @PutMapping("/itemphotos/{id}")
    public ItemPhotoDTO updateItemPhoto(@PathVariable int id, @RequestBody ItemPhotoDTO itemPhotoData) {
        ItemPhoto itemPhoto = itemPhotoMapper.toEntity(itemPhotoData);
        itemPhoto.setPhotoId(id);
        return itemPhotoMapper.toDto(itemPhotoRepository.save(itemPhoto));
    }

    @DeleteMapping("/itemphotos/{id}")
    public void deleteItemPhoto(@PathVariable int id) {
        itemPhotoRepository.deleteById(id);
    }
}

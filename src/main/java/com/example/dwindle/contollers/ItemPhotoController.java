package com.example.dwindle.contollers;
import com.example.dwindle.models.ItemPhoto;
import com.example.dwindle.repositories.ItemPhotoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ItemPhotoController {
    @Autowired
    private ItemPhotoRepository itemPhotoRepository;

    @PostMapping("/itemphotos")
    public ItemPhoto createItemPhoto(@RequestBody ItemPhoto itemPhoto) {
        return itemPhotoRepository.save(itemPhoto);
    }

    @GetMapping("/itemphotos")
    public List<ItemPhoto> getItemPhotos() {
        return itemPhotoRepository.findAll();
    }

    @GetMapping("/itemphotos/{id}")
    public ItemPhoto getItemPhoto(@PathVariable int id) {
        return itemPhotoRepository.findById(id).orElseThrow(() -> new RuntimeException("ItemPhoto not found: " + id));
    }

    @PutMapping("/itemphotos/{id}")
    public ItemPhoto updateItemPhoto(@PathVariable int id, @RequestBody ItemPhoto itemPhoto) {
        itemPhoto.setPhotoId(id);
        return itemPhotoRepository.save(itemPhoto);
    }

    @DeleteMapping("/itemphotos/{id}")
    public void deleteItemPhoto(@PathVariable int id) {
        itemPhotoRepository.deleteById(id);
    }
}

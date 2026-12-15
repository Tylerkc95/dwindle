package com.example.dwindle.contollers;

import com.example.dwindle.dto.ItemPhotoDTO;
import com.example.dwindle.mappers.ItemPhotoMapper;
import com.example.dwindle.models.Item;
import com.example.dwindle.models.ItemPhoto;
import com.example.dwindle.repositories.ItemPhotoRepository;
import com.example.dwindle.repositories.ItemRepository;
import com.example.dwindle.services.PhotoStorageService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.MediaType;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.List;

@RestController
public class ItemPhotoController {

    @Autowired
    private ItemPhotoRepository itemPhotoRepository;

    @Autowired
    private ItemPhotoMapper itemPhotoMapper;

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private PhotoStorageService photoStorageService;


    @PostMapping(
            value = "/items/{itemId}/photos",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE // endpoint now expects a file (multipart/form-data) instead of JSON
    )
    @ResponseStatus(HttpStatus.CREATED) // sets the HTTP status code to "201 Created" when a new photo is successfully uploaded (more specific than 200)
    public ItemPhotoDTO createItemPhoto(
            @PathVariable Integer itemId,
            @RequestParam("file") MultipartFile file // retrieves the uploaded file from the request
    ) throws IOException { // declares that this method may throw an IOException

        // Find the associated Item Entity in the database; if not found, throw a 404 Not Found error
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Item not found: " + itemId));

        // Upload the photo to Supabase
        String photoUrl =
                photoStorageService.uploadPhoto(itemId, file);

        // Create an ItemPhoto entity
        ItemPhoto itemPhoto = new ItemPhoto(item, photoUrl);

        // Save the photo URL to MySQL
        ItemPhoto savedPhoto =
                itemPhotoRepository.save(itemPhoto);

        // Return the DTO
        return itemPhotoMapper.toDto(savedPhoto);
    }


    @GetMapping("/itemphotos")
    public List<ItemPhotoDTO> getItemPhotos() {

        return itemPhotoRepository.findAll()
                .stream()
                .map(itemPhotoMapper::toDto)
                .toList();
    }


    @GetMapping("/itemphotos/{id}")
    public ItemPhotoDTO getItemPhoto(@PathVariable int id) {

        ItemPhoto photo = itemPhotoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "ItemPhoto not found: " + id));

        return itemPhotoMapper.toDto(photo);
    }


    @GetMapping("/items/{itemId}/photos")
    public List<ItemPhotoDTO> getPhotosByItemId(
            @PathVariable Integer itemId) {

        return itemPhotoRepository.findByItemItemId(itemId)
                .stream()
                .map(itemPhotoMapper::toDto)
                .toList();
    }


    @DeleteMapping("/itemphotos/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // sets the HTTP status code to "204 No Content" when a photo is successfully deleted (more specific than 200)
    public void deleteItemPhoto(@PathVariable int id) {

        ItemPhoto photo = itemPhotoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "ItemPhoto not found: " + id));

        // Delete the actual image from Supabase
        photoStorageService.deletePhoto(photo.getPhotoUrl());

        // Delete the database record from MySQL
        itemPhotoRepository.delete(photo);
    }
}

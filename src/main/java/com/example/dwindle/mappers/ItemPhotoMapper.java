package com.example.dwindle.mappers;

import com.example.dwindle.dto.ItemPhotoDTO;
import com.example.dwindle.models.Item;
import com.example.dwindle.models.ItemPhoto;
import com.example.dwindle.models.User;
import com.example.dwindle.repositories.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ItemPhotoMapper {
    @Autowired
    private ItemRepository itemRepository;

    public ItemPhotoDTO toDto(ItemPhoto entity) {
        if (entity == null) return null;

        return new ItemPhotoDTO(
                entity.getPhotoId(),
                entity.getItem().getItemId(),
                entity.getPhotoUrl()
        );
    }

    public ItemPhoto toEntity(ItemPhotoDTO dto) {
        if (dto == null) return null;
        Item item = itemRepository.findById(dto.getItemId()).orElse(null);

        return new ItemPhoto(
                item,
                dto.getPhotoUrl()
        );
    }
}

package com.example.dwindle.repositories;
import com.example.dwindle.models.ItemPhoto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemPhotoRepository extends JpaRepository<ItemPhoto, Integer>
{
    List<ItemPhoto> findByItemItemId(Integer itemId);
}
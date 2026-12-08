package com.example.dwindle.repositories;
import com.example.dwindle.models.ItemPhoto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemPhotoRepository extends JpaRepository<ItemPhoto, Integer>
{
}
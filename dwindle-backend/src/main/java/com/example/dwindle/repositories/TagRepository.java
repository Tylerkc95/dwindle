package com.example.dwindle.repositories;
import com.example.dwindle.models.Tag;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TagRepository extends JpaRepository<Tag, Integer>
{
    Tag findByNameIgnoreCase(String name);
}


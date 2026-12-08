package com.example.dwindle.repositories;
import com.example.dwindle.models.Tag;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TagRepository extends JpaRepository<Tag, Integer>
{
}


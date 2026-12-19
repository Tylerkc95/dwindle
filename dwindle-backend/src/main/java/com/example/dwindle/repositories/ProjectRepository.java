package com.example.dwindle.repositories;

import com.example.dwindle.models.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project, Integer> {
    Optional<Project> findByUserUserIdAndNameIgnoreCase(Integer userId,String name);
}
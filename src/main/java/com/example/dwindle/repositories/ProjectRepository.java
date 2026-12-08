package com.example.dwindle.repositories;
import com.example.dwindle.models.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Integer>
{
}
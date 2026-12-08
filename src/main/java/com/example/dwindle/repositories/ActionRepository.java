package com.example.dwindle.repositories;
import com.example.dwindle.models.Action;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActionRepository extends JpaRepository<Action, Integer>
{
}
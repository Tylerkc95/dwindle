package com.example.dwindle.repositories;
import com.example.dwindle.models.Message;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<Message, Integer>
{
}
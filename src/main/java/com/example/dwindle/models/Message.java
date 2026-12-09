package com.example.dwindle.models;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Timestamp;

@Entity
@Table(name = "messages")
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="message_id")
    private Integer messageId;

    @Column(name="item_id")
    private Integer itemId;

    @Column(name="role")
    private String role;

    @Column(name="content")
    private String content;

    @Column(name="created_at",updatable = false)
    @CreationTimestamp
    private Timestamp createdAt;

    public Message() {}

    public Message(Integer messageId, Integer itemId, String role, String content, Timestamp createdAt) {
        this.messageId = messageId;
        this.itemId = itemId;
        this.role = role;
        this.content = content;
        this.createdAt = createdAt;
    }

    public Integer getMessageId() {
        return messageId;
    }

    public void setMessageId(Integer messageId) {
        this.messageId = messageId;
    }

    public Integer getItemId() {
        return itemId;
    }

    public void setItemId(Integer itemId) {
        this.itemId = itemId;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}

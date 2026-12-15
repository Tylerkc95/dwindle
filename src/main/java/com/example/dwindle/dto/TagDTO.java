package com.example.dwindle.dto;

import com.example.dwindle.models.Item;
import jakarta.persistence.*;

public class TagDTO {

    private Integer tagId;
    private String name;
    public TagDTO() {}

    public TagDTO(Integer tagId, String name) {
        this.tagId = tagId;
        this.name = name;
    }

    public Integer getTagId() {
        return tagId;
    }

    public void setTagId(Integer tagId) {
        this.tagId = tagId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

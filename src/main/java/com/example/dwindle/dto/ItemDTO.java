package com.example.dwindle.dto;

import com.example.dwindle.models.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

public class ItemDTO {

    private Integer itemId;
    private Integer userId;
    private Integer projectId;
    private String name;
    private String progress;
    private String description;
    private List<Integer> tagIds = new ArrayList<>();
    private List<Integer> actionIds = new ArrayList<>();
    private List<Integer> photoIds = new ArrayList<>();

    public ItemDTO() {}

    public ItemDTO(Integer itemId, Integer userId, Integer projectId, String name, String progress, String description, List<Integer> tagIds, List<Integer> actionIds, List<Integer> photoIds) {
        this.itemId = itemId;
        this.name = name;
        this.progress = progress;
        this.description = description;
        this.tagIds = tagIds;
        this.actionIds = actionIds;
        this.photoIds = photoIds;
        this.userId = userId;
        this.projectId = projectId;
    }

    public Integer getItemId() {
        return itemId;
    }

    public void setItemId(Integer itemId) {
        this.itemId = itemId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getProjectId() {
        return projectId;
    }

    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getProgress() {
        return progress;
    }

    public void setProgress(String progress) {
        this.progress = progress;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Integer> getTagIds() {
        return tagIds;
    }

    public void setTagIds(List<Integer> tagIds) {
        this.tagIds = tagIds;
    }

    public List<Integer> getActionIds() {
        return actionIds;
    }

    public void setActionIds(List<Integer> actionIds) {
        this.actionIds = actionIds;
    }

    public List<Integer> getPhotoIds() {
        return photoIds;
    }

    public void setPhotoIds(List<Integer> photoIds) {
        this.photoIds = photoIds;
    }

}

package com.example.dwindle.dto;

public class ItemDTO {

    private Integer userId;
    private String projectName;
    private String name;
    private String progress;
    private String tag;
    private String action;
    private String description;

    public ItemDTO() {}

    public ItemDTO(Integer userId, String projectName, String name, String progress, String description, String tag, String action) {
        this.userId = userId;
        this.projectName = projectName;
        this.name = name;
        this.progress = progress;
        this.description = description;
        this.tag = tag;
        this.action = action;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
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


    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;

}
}

package com.example.dwindle.dto;

public class ProjectDTO {
    private Integer projectId;
    private Integer userId;
    private String name;

    public ProjectDTO() {}

    public ProjectDTO(Integer projectId, Integer userId, String name) {
        this.projectId = projectId;
        this.userId = userId;
        this.name = name;
    }

    public Integer getProjectId() {
        return projectId;
    }

    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

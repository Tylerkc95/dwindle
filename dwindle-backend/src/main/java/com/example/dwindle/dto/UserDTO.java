package com.example.dwindle.dto;

public class UserDTO {

    private Integer userId;
    private String email;
    private String name;

    public UserDTO() {}

    public UserDTO(Integer userId, String email, String name) {
        this.userId = userId;
        this.email = email;
        this.name = name;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
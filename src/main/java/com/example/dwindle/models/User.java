package com.example.dwindle.models;

import jakarta.persistence.*;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer user_id;;

    @Column(name="email")
    private String email;

    @Column(name="password_hash")
    private String password_hash;

    @Column(name="name")
    private String name;

    @Column(name="preferences")
    private String preferences;

    public User() {}
    public User(Integer user_id, String email, String password_hash, String name, String preferences) {
        this.user_id = user_id;
        this.email = email;
        this.password_hash = password_hash;
        this.name = name;
        this.preferences = preferences;
    }

    public Integer getUser_id() {
        return user_id;
    }

    public void setUser_id(Integer user_id) {
        this.user_id = user_id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword_hash() {
        return password_hash;
    }

    public void setPassword_hash(String password_hash) {
        this.password_hash = password_hash;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPreferences() {
        return preferences;
    }

    public void setPreferences(String preferences) {
        this.preferences = preferences;
    }
}

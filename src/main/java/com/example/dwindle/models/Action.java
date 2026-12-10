package com.example.dwindle.models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "actions")
public class Action {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="action_id")
    private Integer actionId;

    @Column(name="name")
    private String name;

    @JsonManagedReference
    @ManyToMany(cascade = CascadeType.ALL, mappedBy = "actions")
    private List<Item> items = new ArrayList<>();

    public Action() {}
    public Action(Integer actionId, String name) {
        this.actionId = actionId;
        this.name = name;
    }

    public Integer getActionId() {
        return actionId;
    }

    public void setActionId(Integer actionId) {
        this.actionId = actionId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}




package com.example.dwindle.dto;

public class ActionDTO {
    private Integer actionId;
    private String name;
    public ActionDTO() {}

    public ActionDTO(Integer actionId, String name) {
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

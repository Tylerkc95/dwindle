package com.example.dwindle.dto;

public class ItemPhotoDTO {

    private Integer photoId;
    private Integer itemId;
    private String photoUrl;

    public ItemPhotoDTO() {}
    public ItemPhotoDTO(Integer photoId, Integer itemId, String photoUrl) {
        this.photoId = photoId;
        this.itemId = itemId;
        this.photoUrl = photoUrl;
    }

    public Integer getPhotoId() {
        return photoId;
    }

    public void setPhotoId(Integer photoId) {
        this.photoId = photoId;
    }

    public Integer getItemId() {
        return itemId;
    }

    public void setItemId(Integer itemId) {
        this.itemId = itemId;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public void setPhotoUrl(String photoUrl) {
        this.photoUrl = photoUrl;
    }
}

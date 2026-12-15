package com.example.dwindle.dto;

public class ItemPhotoDTO {

    private Integer photoId;
    private Integer item;
    private String photoUrl;

    public ItemPhotoDTO() {}
    public ItemPhotoDTO(Integer photoId, Integer item, String photoUrl) {
        this.photoId = photoId;
        this.item = item;
        this.photoUrl = photoUrl;
    }

    public Integer getPhotoId() {
        return photoId;
    }

    public void setPhotoId(Integer photoId) {
        this.photoId = photoId;
    }

    public Integer getItem() {
        return item;
    }

    public void setItem(Integer item) {
        this.item = item;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public void setPhotoUrl(String photoUrl) {
        this.photoUrl = photoUrl;
    }
}

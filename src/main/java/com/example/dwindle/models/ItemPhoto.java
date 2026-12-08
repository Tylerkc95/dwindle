package com.example.dwindle.models;

import jakarta.persistence.*;

@Entity
@Table(name = "item_photos")
public class ItemPhoto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="photo_id")
    private Integer photoId;

    @Column(name="item_id")
    private String itemId;

    @Column(name="photo_url")
    private String photoUrl;

    public ItemPhoto() {}
    public ItemPhoto(Integer photoId, String itemId, String photoUrl) {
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

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public void setPhotoUrl(String photoUrl) {
        this.photoUrl = photoUrl;
    }
}
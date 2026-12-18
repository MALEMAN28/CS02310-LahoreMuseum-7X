package com.example.lahoremeuseum;

import java.io.Serializable;


public class artifacts implements Serializable {

    private String id;
    private String title;
    private String era;
    private String description;
    private String imageUrl;
    private String createdBy;

    // Empty constructor: Firestore needs it to turn a document into an Artifact
    public artifacts() { }


    public artifacts(String id, String title, String era, String description,
                    String imageUrl, String createdBy) {
        this.id = id;
        this.title = title;
        this.era = era;
        this.description = description;
        this.imageUrl = imageUrl;
        this.createdBy = createdBy;
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getEra() {
        return era;
    }

    public void setEra(String era) {
        this.era = era;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }
}
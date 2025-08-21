package com.example.RucheCo.model;

import java.util.List;
import com.google.firebase.database.Exclude;
import com.google.firebase.database.IgnoreExtraProperties;

@IgnoreExtraProperties
public class Apiaries {
    // Champs de la base de données combinée
    private String id;
    private String name; // Correspond à "nom"
    private String description;
    private String location; // Correspond à "adresse"
    private Double latitude;
    private Double longitude;
    private String ownerId; // Correspond à "userId"
    private Long createdAt;
    private Integer hiveCount;
    private Long updatedAt; // Ajouté pour la cohérence

    // Constructeur par défaut requis par Firebase
    public Apiaries() {
    }

    // Getters et Setters pour chaque champ
    @Exclude
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public Long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
    }

    public Integer getHiveCount() {
        return hiveCount;
    }

    public void setHiveCount(Integer hiveCount) {
        this.hiveCount = hiveCount;
    }
    
    public Long getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Long updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "Apiaries{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", location='" + location + '\'' +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                ", ownerId='" + ownerId + '\'' +
                ", createdAt=" + createdAt +
                ", hiveCount=" + hiveCount +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
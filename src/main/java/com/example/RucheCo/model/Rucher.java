package com.example.RucheCo.model;

import java.util.List;
import com.google.firebase.database.Exclude;
import com.google.firebase.database.IgnoreExtraProperties;

@IgnoreExtraProperties
public class Rucher {
    private String id;
    private String adresse;
    private String description;
    private List<String> ruches;
    private String userId;
    private String nom;
    private Double latitude;
    private Double longitude;

    public Rucher() {
    }

    public Rucher(String id, String adresse, String description, List<String> ruches, String userId, String nom, Double latitude, Double longitude) {
        this.id = id;
        this.adresse = adresse;
        this.description = description;
        this.ruches = ruches;
        this.userId = userId;
        this.nom = nom;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    @Exclude
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getRuches() {
        return ruches;
    }

    public void setRuches(List<String> ruches) {
        this.ruches = ruches;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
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

    // L'annotation @Override a été supprimée
    public String toString() {
        return "Rucher{" +
               "id='" + id + '\'' +
               ", adresse='" + adresse + '\'' +
               ", description='" + description + '\'' +
               ", ruches=" + ruches +
               ", userId='" + userId + '\'' +
               ", nom='" + nom + '\'' +
               ", latitude=" + latitude +
               ", longitude=" + longitude +
               '}';
    }
}
package com.example.RucheCo.model;

public class Hives {
    private String id;
    private String nom; // Facultatif, pour identifier facilement la ruche
    private String rucherId; // ID du rucher auquel appartient cette ruche

    public Hives() {
    }

    public Hives(String id, String nom, String rucherId) {
        this.id = id;
        this.nom = nom;
        this.rucherId = rucherId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getRucherId() {
        return rucherId;
    }

    public void setRucherId(String rucherId) {
        this.rucherId = rucherId;
    }
}
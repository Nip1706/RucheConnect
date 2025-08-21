package com.example.RucheCo.model;

import java.time.LocalDateTime;
import java.util.List;

public class Beekeepers {
    private String id; // L'UID Firebase de l'utilisateur
    private String nom;
    private String prenom;
    private String adresse;
    private String email;
    // Pas besoin de stocker le mot de passe ici si on utilise Firebase Auth

    public Beekeepers() {
    }

    public Beekeepers(String id, String nom, String prenom, String adresse, String email) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.email = email;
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

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
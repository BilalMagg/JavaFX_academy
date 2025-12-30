package org.local.fx.academy.model;

import java.util.UUID;

public class Eleve {
    private UUID id;
    private String matricule;
    private String nom;
    private String prenom;
    private String email;
    private UUID filiereId; // Foreign Key

    public Eleve() {}

    public Eleve(UUID id, String matricule, String nom, String prenom, String email, UUID filiereId) {
        this.id = id;
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.filiereId = filiereId;
    }

    public Eleve(String matricule, String nom, String prenom, String email, UUID filiereId) {
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.filiereId = filiereId;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getMatricule() { return matricule; }
    public void setMatricule(String matricule) { this.matricule = matricule; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public UUID getFiliereId() { return filiereId; }
    public void setFiliereId(UUID filiereId) { this.filiereId = filiereId; }

    @Override
    public String toString() {
        return nom + " " + prenom;
    }
}
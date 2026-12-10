package main.java.model;

import java.util.Date;

public class Patient {
    int id;
    String nom;
    String prenom;
    Date dateNaissance;
    String sexe;
    String adresse;
    String etat_civil;

    public Patient() {
    }
    
    public Patient(int id, String nom, String prenom, Date dateNaissance, String sexe, String adresse,
            String etat_civil) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.sexe = sexe;
        this.adresse = adresse;
        this.etat_civil = etat_civil;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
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
    public Date getDateNaissance() {
        return dateNaissance;
    }
    public void setDateNaissance(Date dateNaissance) {
        this.dateNaissance = dateNaissance;
    }
    public String getSexe() {
        return sexe;
    }
    public void setSexe(String sexe) {
        this.sexe = sexe;
    }
    public String getAdresse() {
        return adresse;
    }
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }
    public String getEtat_civil() {
        return etat_civil;
    }
    public void setEtat_civil(String etat_civil) {
        this.etat_civil = etat_civil;
    }

}

package org.example;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Livre {
    public Livre(String nom, String auteur, String edition, Integer annee, Date datePublication) {
        this.nom = nom;
        this.auteur = auteur;
        this.edition = edition;
        this.annee = annee;
        this.datePublication = datePublication;
    }

    private String nom;
    private String auteur;
    private String edition;
    private Integer annee;
    private Date datePublication;




    //les setters and getters

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public String getEdition() {
        return edition;
    }

    public void setEdition(String edition) {
        this.edition = edition;
    }

    public Integer getAnnee() {
        return annee;
    }

    public void setAnnee(Integer annee) {
        this.annee = annee;
    }

    public Date getDatePublication() {
        return datePublication;
    }

    public void setDatePublication(Date datePublication) {
        this.datePublication = datePublication;
    }

    @Override
    public String toString() {
        return "Livre{" +
                "nom='" + nom + '\'' +
                ", auteur='" + auteur + '\'' +
                ", edition='" + edition + '\'' +
                ", annee=" + annee +
                ", datePublication=" + datePublication +
                '}';
    }
}

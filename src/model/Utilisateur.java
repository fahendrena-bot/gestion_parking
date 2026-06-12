package model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author dell
 */
public class Utilisateur {
    private int id;
    private String nom;
    private String prenom;
    private String cin;
    private String badge;
    private String typeUtlisateur;
  

    public Utilisateur(String nom, String prenom, String cin, String badge, String typeUtlisateur) {
        this.nom = nom;
        this.prenom = prenom;
        this.cin = cin;
        this.badge = badge;
        this.typeUtlisateur = typeUtlisateur;
       
    }

    public Utilisateur() {
         // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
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

    public String getCin() {
        return cin;
    }

    public void setCin(String cin) {
        this.cin = cin;
    }

    public String getBadge() {
        return badge;
    }

    public void setBadge(String badge) {
        this.badge = badge;
    }

    public String getTypeUtlisateur() {
        return typeUtlisateur;
    }

    public void setTypeUtlisateur(String typeUtlisateur) {
        this.typeUtlisateur = typeUtlisateur;
    }


}

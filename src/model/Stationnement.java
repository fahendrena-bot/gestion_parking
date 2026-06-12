/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.sql.Date;
import java.sql.Time;
/**
 *
 * @author dell
 */
public class Stationnement {
private int id;
private Date dateEntree;
private Time heureEntree;
private Date dateSortie;
private Time heureSortie;
private double duree;
private double tarif;
private int idVehicule;
private int idParking;

    public Stationnement(Date dateEntree, Time heureEntree, Date dateSortie, Time heureSortie, double duree, double tarif, int idVehicule, int idParking) {
        this.dateEntree = dateEntree;
        this.heureEntree = heureEntree;
        this.dateSortie = dateSortie;
        this.heureSortie = heureSortie;
        this.duree = duree;
        this.tarif = tarif;
        this.idVehicule = idVehicule;
        this.idParking = idParking;
    }

    public Stationnement() {
         // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getDateEntree() {
        return dateEntree;
    }

    public void setDateEntree(Date dateEntree) {
        this.dateEntree = dateEntree;
    }

    public Time getHeureEntree() {
        return heureEntree;
    }

    public void setHeureEntree(Time heureEntree) {
        this.heureEntree = heureEntree;
    }

    public Date getDateSortie() {
        return dateSortie;
    }

    public void setDateSortie(Date dateSortie) {
        this.dateSortie = dateSortie;
    }

    public Time getHeureSortie() {
        return heureSortie;
    }

    public void setHeureSortie(Time heureSortie) {
        this.heureSortie = heureSortie;
    }

    public double getDuree() {
        return duree;
    }

    public void setDuree(double duree) {
        this.duree = duree;
    }

    public double getTarif() {
        return tarif;
    }

    public void setTarif(double tarif) {
        this.tarif = tarif;
    }

    public int getIdVehicule() {
        return idVehicule;
    }

    public void setIdVehicule(int idVehicule) {
        this.idVehicule = idVehicule;
    }

    public int getIdParking() {
        return idParking;
    }

    public void setIdParking(int idParking) {
        this.idParking = idParking;
    }


}

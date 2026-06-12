/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import connexion.ConnexionBD;
import model.Utilisateur;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

/**
 *
 * @author dell
 */
public class UtilisateurDAO {
    
public boolean ajouterUtilisateur(Utilisateur u){

    try{

        Connection con = ConnexionBD.getConnection();

        String sql =
        "INSERT INTO utilisateur "
      + "(nom,prenom,cin,badge,typeUtilisateur) "
      + "VALUES(?,?,?,?,?)";

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setString(1, u.getNom());
        pst.setString(2, u.getPrenom());
        pst.setString(3, u.getCin());
        pst.setString(4, u.getBadge());
        pst.setString(5, u.getTypeUtlisateur());
        

        return pst.executeUpdate() > 0;

    }catch(Exception e){

        e.printStackTrace();

    }

    return false;
}

public ArrayList<Utilisateur> rechercherUtilisateur(
        String motCle){

    ArrayList<Utilisateur> liste =
            new ArrayList<>();

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "SELECT * FROM utilisateur "
      + "WHERE nom LIKE ? "
      + "OR cin LIKE ?";

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setString(1,"%"+motCle+"%");
        pst.setString(2,"%"+motCle+"%");

        ResultSet rs =
                pst.executeQuery();

        while(rs.next()){

            Utilisateur u =
                    new Utilisateur();

            u.setId(
              rs.getInt("id"));

            u.setNom(
              rs.getString("nom"));

            u.setPrenom(
              rs.getString("prenom"));

            u.setCin(
              rs.getString("cin"));

            u.setBadge(
              rs.getString("badge"));

            u.setTypeUtlisateur(
              rs.getString(
                  "typeUtilisateur"));

           

            liste.add(u);

        }

    }catch(Exception e){

        e.printStackTrace();

    }

    return liste;
}


public boolean modifierUtilisateur(Utilisateur u){

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "UPDATE utilisateur SET "
      + "nom=?,"
      + "prenom=?,"
      + "cin=?,"
      + "badge=?,"
      + "typeUtilisateur=? "
      + "WHERE id=?";
  

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setString(1,u.getNom());
        pst.setString(2,u.getPrenom());
        pst.setString(3,u.getCin());
        pst.setString(4,u.getBadge());
        pst.setString(5,u.getTypeUtlisateur());
        pst.setInt(6,u.getId());

        return pst.executeUpdate()>0;

    }catch(Exception e){

        e.printStackTrace();

    }

    return false;
}
public boolean supprimerUtilisateur(int id){

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "DELETE FROM utilisateur "
      + "WHERE id=?";

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setInt(1,id);

        return pst.executeUpdate()>0;

    }catch(Exception e){

        e.printStackTrace();

    }

    return false;
}


public ArrayList<Utilisateur> listeUtilisateurs() {

    ArrayList<Utilisateur> liste = new ArrayList<>();

    try {

        Connection con = ConnexionBD.getConnection();

        String sql = "SELECT * FROM utilisateur";

        PreparedStatement pst =
                con.prepareStatement(sql);

        ResultSet rs = pst.executeQuery();

        while(rs.next()) {

            Utilisateur u = new Utilisateur();

            u.setId(rs.getInt("id"));
            u.setNom(rs.getString("nom"));
            u.setPrenom(rs.getString("prenom"));
            u.setCin(rs.getString("cin"));
            u.setBadge(rs.getString("badge"));
            u.setTypeUtlisateur(
                    rs.getString("typeUtilisateur"));


            liste.add(u);

        }

    } catch(Exception e) {

        e.printStackTrace();

    }

    return liste;
}

public int nombreVisiteurs(){

    int nombre = 0;

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "SELECT COUNT(*) "
      + "FROM utilisateur "
      + "WHERE typeUtilisateur='Visiteur'";

        PreparedStatement pst =
                con.prepareStatement(sql);

        ResultSet rs =
                pst.executeQuery();

        if(rs.next()){

            nombre = rs.getInt(1);

        }

    }catch(Exception e){

        e.printStackTrace();

    }

    return nombre;
}

public int nombreResidents(){

    int nombre = 0;

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "SELECT COUNT(*) "
      + "FROM utilisateur "
      + "WHERE typeUtilisateur='Resident'";

        PreparedStatement pst =
                con.prepareStatement(sql);

        ResultSet rs =
                pst.executeQuery();

        if(rs.next()){

            nombre = rs.getInt(1);

        }

    }catch(Exception e){

        e.printStackTrace();

    }

    return nombre;
}



    
    
}

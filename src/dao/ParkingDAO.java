/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import model.Parking;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import connexion.ConnexionBD;
/**
 *
 * @author dell
 */
public class ParkingDAO {
    
    public boolean ajouterParking(
        Parking p){

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "INSERT INTO parking "
      + "(numeroPlace,statut)"
      + " VALUES(?,?)";

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setString(
                1,
                p.getNumeroPlace());

        pst.setString(
                2,
                p.getStatut());

        return pst.executeUpdate()>0;

    }catch(Exception e){

        e.printStackTrace();

    }

    return false;
}
    
    public ArrayList<Parking>
listeParking(){

    ArrayList<Parking> liste =
            new ArrayList<>();

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
                "SELECT * FROM parking";

        PreparedStatement pst =
                con.prepareStatement(sql);

        ResultSet rs =
                pst.executeQuery();

        while(rs.next()){

            Parking p = new Parking();

            p.setId(
              rs.getInt("id"));

            p.setNumeroPlace(
              rs.getString(
                      "numeroPlace"));

            p.setStatut(
              rs.getString(
                      "statut"));

            liste.add(p);

        }

    }catch(Exception e){

        e.printStackTrace();

    }

    return liste;
}

public boolean modifierParking(
        Parking p){

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "UPDATE parking "
      + "SET numeroPlace=?,"
      + "statut=? "
      + "WHERE id=?";

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setString(
                1,
                p.getNumeroPlace());

        pst.setString(
                2,
                p.getStatut());

        pst.setInt(
                3,
                p.getId());

        return pst.executeUpdate()>0;

    }catch(Exception e){

        e.printStackTrace();

    }

    return false;
}

public boolean supprimerParking(
        int id){

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "DELETE FROM parking "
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

public ArrayList<Parking> rechercherParking(
        String motCle){

    ArrayList<Parking> liste =
            new ArrayList<>();

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "SELECT * FROM parking "
      + "WHERE numeroPlace LIKE ? ";

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setString(1,"%"+motCle+"%");
       

        ResultSet rs =
                pst.executeQuery();

        while(rs.next()){

            Parking v =
                    new Parking();

            v.setId(
                    rs.getInt("id"));

            v.setNumeroPlace(
                    rs.getString(
                            "numeroPlace"));

            v.setStatut(
                    rs.getString(
                            "statut"));

            liste.add(v);


        }

    }catch(Exception e){

        e.printStackTrace();

    }

    return liste;
}

public ArrayList<Parking> listePlacesLibres(){

    ArrayList<Parking> liste =
            new ArrayList<>();

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "SELECT * FROM parking "
      + "WHERE statut='LIBRE'";

        PreparedStatement pst =
                con.prepareStatement(sql);

        ResultSet rs =
                pst.executeQuery();

        while(rs.next()){

            Parking p =
                    new Parking();

            p.setId(
                    rs.getInt("id"));

            p.setNumeroPlace(
                    rs.getString(
                            "numeroPlace"));

            p.setStatut(
                    rs.getString(
                            "statut"));

            liste.add(p);

        }

    }catch(Exception e){

        e.printStackTrace();

    }

    return liste;
}

public int nombrePlacesLibres(){

    int nombre = 0;

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "SELECT COUNT(*) "
      + "FROM parking "
      + "WHERE statut='LIBRE'";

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

public int nombrePlacesOccupees(){

    int nombre = 0;

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "SELECT COUNT(*) "
      + "FROM parking "
      + "WHERE statut='OCCUPE'";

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

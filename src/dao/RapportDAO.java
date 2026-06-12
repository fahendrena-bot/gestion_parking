/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import connexion.ConnexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author dell
 */
public class RapportDAO {
    

public ResultSet rapportGlobal() {

    try {

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "SELECT "
      + "u.nom,"
      + "u.prenom,"
      + "u.cin,"
      + "u.badge,"
      + "v.immatriculation,"
      + "v.marque,"
      + "v.modele,"
      + "p.numeroPlace,"
      + "p.statut,"
      + "s.dateEntree,"
      + "s.heureEntree,"
      + "s.dateSortie,"
      + "s.heureSortie,"
      + "s.duree,"
      + "s.tarif "
      + "FROM stationnement s "
      + "INNER JOIN vehicule v "
      + "ON s.idVehicule=v.id "
      + "INNER JOIN utilisateur u "
      + "ON v.idUtilisateur=u.id "
      + "INNER JOIN parking p "
      + "ON s.idParking=p.id";

        PreparedStatement pst =
                con.prepareStatement(sql);

        return pst.executeQuery();

    } catch(Exception e) {

        e.printStackTrace();

    }

    return null;
}
    
}

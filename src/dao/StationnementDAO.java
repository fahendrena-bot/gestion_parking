/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import connexion.ConnexionBD;
import model.Stationnement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.sql.ResultSet;

/**
 *
 * @author dell
 */
public class StationnementDAO {
    
public boolean enregistrerEntree(Stationnement s){

try{

    Connection con =
            ConnexionBD.getConnection();

    String sql =
    "INSERT INTO stationnement "
  + "(dateEntree,"
  + "heureEntree,"
  + "idVehicule,"
  + "idParking)"
  + " VALUES(?,?,?,?)";

    PreparedStatement pst =
            con.prepareStatement(sql);

    pst.setDate(
            1,
            s.getDateEntree());

    pst.setTime(
            2,
            s.getHeureEntree());

    pst.setInt(
            3,
            s.getIdVehicule());

    pst.setInt(
            4,
            s.getIdParking());

    int resultat =
            pst.executeUpdate();

    if(resultat > 0){

        String sqlParking =
        "UPDATE parking "
      + "SET statut='OCCUPE' "
      + "WHERE id=?";

        PreparedStatement pst2 =
                con.prepareStatement(
                        sqlParking);

        pst2.setInt(
                1,
                s.getIdParking());

        pst2.executeUpdate();

        return true;
    }

}catch(Exception e){

    e.printStackTrace();

}

return false;

} 

public ArrayList<Integer> listeVehiculesActifs(){

    ArrayList<Integer> liste =
            new ArrayList<>();

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "SELECT idVehicule "
      + "FROM stationnement "
      + "WHERE dateSortie IS NULL";

        PreparedStatement pst =
                con.prepareStatement(sql);

        ResultSet rs =
                pst.executeQuery();

        while(rs.next()){

            liste.add(
                rs.getInt("idVehicule"));

        }

    }catch(Exception e){

        e.printStackTrace();

    }

    return liste;
}

public Stationnement rechercherStationnementActif(
        int idVehicule){

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "SELECT * FROM stationnement "
      + "WHERE idVehicule=? "
      + "AND dateSortie IS NULL";

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setInt(1,idVehicule);

        ResultSet rs =
                pst.executeQuery();

        if(rs.next()){

            Stationnement s =
                    new Stationnement();

            s.setId(
                rs.getInt("id"));

            s.setDateEntree(
                rs.getDate("dateEntree"));

            s.setHeureEntree(
                rs.getTime("heureEntree"));

            s.setIdVehicule(
                rs.getInt("idVehicule"));

            s.setIdParking(
                rs.getInt("idParking"));

            return s;
        }

    }catch(Exception e){

        e.printStackTrace();

    }

    return null;
}

public boolean validerSortie(
        Stationnement s){

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "UPDATE stationnement "
      + "SET dateSortie=?, "
      + "heureSortie=?, "
      + "duree=?, "
      + "tarif=? "
      + "WHERE id=?";

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setDate(
                1,
                s.getDateSortie());

        pst.setTime(
                2,
                s.getHeureSortie());

        pst.setDouble(
                3,
                s.getDuree());

        pst.setDouble(
                4,
                s.getTarif());

        pst.setInt(
                5,
                s.getId());

        int resultat =
                pst.executeUpdate();

        if(resultat > 0){

            String sqlParking =
            "UPDATE parking "
          + "SET statut='LIBRE' "
          + "WHERE id=?";

            PreparedStatement pst2 =
                    con.prepareStatement(
                            sqlParking);

            pst2.setInt(
                    1,
                    s.getIdParking());

            pst2.executeUpdate();

            return true;
        }

    }catch(Exception e){

        e.printStackTrace();

    }

    return false;
}

public ArrayList<Object[]> listeHistorique(){

    ArrayList<Object[]> liste =
            new ArrayList<>();

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "SELECT "
      + "s.id, "
      + "v.immatriculation, "
      + "p.numeroPlace, "
      + "s.dateEntree, "
      + "s.heureEntree, "
      + "s.dateSortie, "
      + "s.heureSortie, "
      + "s.duree, "
      + "s.tarif "
      + "FROM stationnement s "
      + "INNER JOIN vehicule v "
      + "ON s.idVehicule=v.id "
      + "INNER JOIN parking p "
      + "ON s.idParking=p.id "
      + "ORDER BY s.id DESC";

        PreparedStatement pst =
                con.prepareStatement(sql);

        ResultSet rs =
                pst.executeQuery();

        while(rs.next()){

            liste.add(new Object[]{

                rs.getInt("id"),

                rs.getString(
                        "immatriculation"),

                rs.getString(
                        "numeroPlace"),

                rs.getDate(
                        "dateEntree"),

                rs.getTime(
                        "heureEntree"),

                rs.getDate(
                        "dateSortie"),

                rs.getTime(
                        "heureSortie"),

                rs.getDouble(
                        "duree"),

                rs.getDouble(
                        "tarif")
            });

        }

    }catch(Exception e){

        e.printStackTrace();

    }

    return liste;
}

public ArrayList<Object[]> rechercherHistorique(
        String motCle){

    ArrayList<Object[]> liste =
            new ArrayList<>();

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "SELECT "
      + "s.id, "
      + "v.immatriculation, "
      + "p.numeroPlace, "
      + "s.dateEntree, "
      + "s.heureEntree, "
      + "s.dateSortie, "
      + "s.heureSortie, "
      + "s.duree, "
      + "s.tarif "
      + "FROM stationnement s "
      + "INNER JOIN vehicule v "
      + "ON s.idVehicule=v.id "
      + "INNER JOIN parking p "
      + "ON s.idParking=p.id "
      + "WHERE v.immatriculation LIKE ?";

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setString(
                1,
                "%" + motCle + "%");

        ResultSet rs =
                pst.executeQuery();

        while(rs.next()){

            liste.add(new Object[]{

                rs.getInt("id"),
                rs.getString("immatriculation"),
                rs.getString("numeroPlace"),
                rs.getDate("dateEntree"),
                rs.getTime("heureEntree"),
                rs.getDate("dateSortie"),
                rs.getTime("heureSortie"),
                rs.getDouble("duree"),
                rs.getDouble("tarif")
            });

        }

    }catch(Exception e){

        e.printStackTrace();

    }

    return liste;
}


public double recettesTotales(){

    double recette = 0;

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "SELECT SUM(tarif) "
      + "FROM stationnement";

        PreparedStatement pst =
                con.prepareStatement(sql);

        ResultSet rs =
                pst.executeQuery();

        if(rs.next()){

            recette = rs.getDouble(1);

        }

    }catch(Exception e){

        e.printStackTrace();

    }

    return recette;
}

public double recettesJour(){

    double recette = 0;

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "SELECT SUM(tarif) "
      + "FROM stationnement "
      + "WHERE dateSortie=CURDATE()";

        PreparedStatement pst =
                con.prepareStatement(sql);

        ResultSet rs =
                pst.executeQuery();

        if(rs.next()){

            recette = rs.getDouble(1);

        }

    }catch(Exception e){

        e.printStackTrace();

    }

    return recette;
}



    
}


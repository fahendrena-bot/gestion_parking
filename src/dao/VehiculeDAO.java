/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import connexion.ConnexionBD;
import model.Vehicule;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
/**
 *
 * @author dell
 */
public class VehiculeDAO {
    
 public boolean ajouterVehicule(
        Vehicule v){

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "INSERT INTO vehicule "
      + "(immatriculation,"
      + "marque,"
      + "modele,"
      + "couleur,"
      + "typeVehicule,"
      + "idUtilisateur,"
      + "qrcode)"
      + " VALUES(?,?,?,?,?,?,?)";

        PreparedStatement pst =
                con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);

        pst.setString(
                1,
                v.getImmatriculation());

        pst.setString(
                2,
                v.getMarque());

        pst.setString(
                3,
                v.getModele());

        pst.setString(
                4,
                v.getCouleur());

        pst.setString(
                5,
                v.getTypeVehicule());

        pst.setInt(
                6,
                v.getIdUtilisateur());
         pst.setString(
                7,
                v.getQrcode());

   int lignes = pst.executeUpdate();

if(lignes > 0){

    ResultSet rs =
            pst.getGeneratedKeys();

    if(rs.next()){

        int idVehicule =
                rs.getInt(1);

        String chemin =
                "qrcodes/vehicule_"
                + idVehicule
                + ".png";

        qr.QRGenerator.genererQR(
                "VEH-" + idVehicule,
                chemin);

        String sqlUpdate =
                "UPDATE vehicule "
              + "SET qrcode=? "
              + "WHERE id=?";

        PreparedStatement pst2 =
                con.prepareStatement(
                        sqlUpdate);

        pst2.setString(
                1,
                chemin);

        pst2.setInt(
                2,
                idVehicule);

        pst2.executeUpdate();

    }

    return true;
}


    }catch(Exception e){

        e.printStackTrace();

    }

    return false;
}
 
public ArrayList<Vehicule> listeVehicules(){

    ArrayList<Vehicule> liste =
            new ArrayList<>();

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
                "SELECT * FROM vehicule";

        PreparedStatement pst =
                con.prepareStatement(sql);

        ResultSet rs =
                pst.executeQuery();

        while(rs.next()){

            Vehicule v =
                    new Vehicule();

            v.setId(
                    rs.getInt("id"));

            v.setImmatriculation(
                    rs.getString(
                            "immatriculation"));

            v.setMarque(
                    rs.getString(
                            "marque"));

            v.setModele(
                    rs.getString(
                            "modele"));

            v.setCouleur(
                    rs.getString(
                            "couleur"));

            v.setTypeVehicule(
                    rs.getString(
                            "typeVehicule"));

            v.setIdUtilisateur(
                    rs.getInt(
                            "idUtilisateur"));
              v.setQrcode("");

            liste.add(v);

        }

    }catch(Exception e){

        e.printStackTrace();

    }

    return liste;
}

public ArrayList<Vehicule> rechercherVehicule(
        String motCle){

    ArrayList<Vehicule> liste =
            new ArrayList<>();

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "SELECT * FROM vehicule "
      + "WHERE immatriculation LIKE ? ";

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setString(1,"%"+motCle+"%");
       

        ResultSet rs =
                pst.executeQuery();

        while(rs.next()){

            Vehicule v =
                    new Vehicule();

            v.setId(
                    rs.getInt("id"));

            v.setImmatriculation(
                    rs.getString(
                            "immatriculation"));

            v.setMarque(
                    rs.getString(
                            "marque"));

            v.setModele(
                    rs.getString(
                            "modele"));

            v.setCouleur(
                    rs.getString(
                            "couleur"));

            v.setTypeVehicule(
                    rs.getString(
                            "typeVehicule"));

            v.setIdUtilisateur(
                    rs.getInt(
                            "idUtilisateur"));
            v.setQrcode("");

            liste.add(v);


        }

    }catch(Exception e){

        e.printStackTrace();

    }

    return liste;
}

public boolean modifierVehicule(
        Vehicule v){

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "UPDATE vehicule SET "
      + "immatriculation=?,"
      + "marque=?,"
      + "modele=?,"
      + "couleur=?,"
      + "typeVehicule=?,"
      + "idUtilisateur=? "
      + "WHERE id=?";

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setString(1,
                v.getImmatriculation());

        pst.setString(2,
                v.getMarque());

        pst.setString(3,
                v.getModele());

        pst.setString(4,
                v.getCouleur());

        pst.setString(5,
                v.getTypeVehicule());

        pst.setInt(6,
                v.getIdUtilisateur());

        pst.setInt(7,
                v.getId());

        return pst.executeUpdate() > 0;

    }catch(Exception e){

        e.printStackTrace();

    }

    return false;
}

public boolean supprimerVehicule(
        int id){

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "DELETE FROM vehicule "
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

public Vehicule rechercherParId(int id){

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "SELECT * FROM vehicule "
      + "WHERE id=?";

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setInt(1,id);

        ResultSet rs =
                pst.executeQuery();

        if(rs.next()){

            Vehicule v =
                    new Vehicule();

            v.setId(
                rs.getInt("id"));

            v.setImmatriculation(
                rs.getString(
                        "immatriculation"));
            v.setMarque(
                    rs.getString("marque"));
            v.setModele(
                    rs.getString("modele"));
            v.setCouleur(
                    rs.getString("couleur"));
            v.setTypeVehicule(
                    rs.getString("typeVehicule"));
            v.setIdUtilisateur(
                    rs.getInt("idUtilisateur"));
             v.setQrcode(
                    rs.getString("qrcode"));

            return v;
        }

    }catch(Exception e){

        e.printStackTrace();

    }

    return null;
    
    
}

public int nombreVehicules(){

    int nombre = 0;

    try{

        Connection con =
                ConnexionBD.getConnection();

        String sql =
                "SELECT COUNT(*) FROM vehicule";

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

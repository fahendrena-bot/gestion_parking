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
public class CompteDAO {
    public ResultSet verifierConnexion(
        String username,
        String password) {
        
  

    try {

        Connection con =
                ConnexionBD.getConnection();

        String sql =
        "SELECT * FROM compte "
      + "WHERE username=? "
      + "AND password=?";

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setString(1, username);
        pst.setString(2, password);

        return  pst.executeQuery();



    } catch(Exception e) {

        System.out.println(e.getMessage());

    }
    return null;
    }

   


    
}

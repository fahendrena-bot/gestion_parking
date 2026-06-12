/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */



package main;
//import connexion.ConnexionBD;
//import dao.CompteDAO;
import dao.ParkingDAO;
import dao.UtilisateurDAO;
import dao.VehiculeDAO;
import model.Parking;
import model.Utilisateur;
import model.Vehicule;
import view.LoginForm;
/**
 *
 * @author dell
 */
public class Main {
 
  public static void main(String[]args){
      java.awt.EventQueue.invokeLater(new 
        Runnable(){
      @Override
      public void run()
      {new LoginForm().setVisible(true);}});
  };
  //ConnexionBD.getConnection();
 /*CompteDAO dao=new CompteDAO();
  boolean resultat = dao.verifierConnexion("admin","1234");
  System.out.println(resultat);
  
 if(ConnexionBD.getConnection()!=null){System.out.println("Reussie");}
 else {System.out.println("Echouee");}*/
 
        /* Utilisateur u = new Utilisateur();

        u.setNom("Rakoto");
        u.setPrenom("Jean");
        u.setCin("123456789");
        u.setBadge("B001");
        u.setTypeUtlisateur("RESIDENT");
        u.setQrcode("");

        UtilisateurDAO dao =
                new UtilisateurDAO();

        System.out.println(
                dao.ajouterUtilisateur(u)
        );*/

 /*UtilisateurDAO dao =
        new UtilisateurDAO();

for(Utilisateur u : dao.listeUtilisateurs()) {

    System.out.println(
            u.getNom() + " "
          + u.getPrenom()
    );*/

/*Vehicule v = new Vehicule();

v.setImmatriculation(
        "1234 TAA");

v.setMarque(
        "Toyota");

v.setModele(
        "Corolla");

v.setCouleur(
        "Blanc");

v.setTypeVehicule(
        "LEGER");

v.setIdUtilisateur(1);

VehiculeDAO dao =
        new VehiculeDAO();

System.out.println(
        dao.ajouterVehicule(v));*/

/*VehiculeDAO dao =
        new VehiculeDAO();

for(Vehicule v :
        dao.listeVehicules()){

    System.out.println(
            v.getImmatriculation());

}*/

/*Parking p = new Parking();

p.setNumeroPlace("P001");
p.setStatut("LIBRE");

ParkingDAO dao =
        new ParkingDAO();

System.out.println(
        dao.ajouterParking(p));*/

/*try {

    String texte =
        qr.QRCodeReader
        .lireQR("qr_test.png");

System.out.println(texte);

} catch (Exception e) {

    e.printStackTrace();

}*/
//qr.WebcamQRScanner.scannerQR();
//qr.WebcamViewer.ouvrirCamera();
/*VehiculeDAO dao =
        new VehiculeDAO();

Vehicule v =
        dao.rechercherParId(1);

System.out.println(
        v.getImmatriculation());*/


    
    
}

    





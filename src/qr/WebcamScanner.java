/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package qr;

import com.github.sarxos.webcam.Webcam;

public class WebcamScanner {

    public static void testerWebcam() {

        Webcam webcam =
                Webcam.getDefault();

        if(webcam != null){

            System.out.println(
                    "Webcam détectée : "
                    + webcam.getName());

        }else{

            System.out.println(
                    "Aucune webcam détectée");

        }

    }

}


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package qr;

import com.github.sarxos.webcam.Webcam;
import com.github.sarxos.webcam.WebcamPanel;

import javax.swing.JFrame;

public class WebcamViewer {

    public static void ouvrirCamera() {

        Webcam webcam =
                Webcam.getDefault();

        webcam.setViewSize(
                new java.awt.Dimension(
                        640,
                        480));

        WebcamPanel panel =
                new WebcamPanel(webcam);

        JFrame frame =
                new JFrame("Scanner QR");

        frame.add(panel);

        frame.pack();

        frame.setLocationRelativeTo(null);

        frame.setVisible(true);

        frame.setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE);

    }

}


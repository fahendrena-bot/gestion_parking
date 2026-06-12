/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package qr;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.Result;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.common.HybridBinarizer;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class QRCodeReader {

    public static String lireQR(String chemin)
            throws Exception {

        BufferedImage image =
                ImageIO.read(
                        new File(chemin));

        BinaryBitmap bitmap =
                new BinaryBitmap(
                new HybridBinarizer(
                new BufferedImageLuminanceSource(
                image)));

        Result result =
                new MultiFormatReader()
                .decode(bitmap);

        return result.getText();
    }
}


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package qr;

import com.github.sarxos.webcam.Webcam;
import com.google.zxing.*;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.common.HybridBinarizer;

import java.awt.image.BufferedImage;

public class WebcamQRScanner {

public static String scannerQR() {

    try {

        Webcam webcam =
                Webcam.getDefault();

        webcam.open();

        while(true) {

            BufferedImage image =
                    webcam.getImage();

            if(image == null) {
                continue;
            }

            try {

                LuminanceSource source =
                        new BufferedImageLuminanceSource(
                                image);

                BinaryBitmap bitmap =
                        new BinaryBitmap(
                                new HybridBinarizer(
                                        source));

                Result result =
                        new MultiFormatReader()
                                .decode(bitmap);

                webcam.close();

                return result.getText();

            } catch(NotFoundException e) {

            }
        }

    } catch(Exception e) {

        e.printStackTrace();

    }

    return null;
}

}

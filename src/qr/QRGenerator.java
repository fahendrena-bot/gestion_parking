/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package qr;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import java.nio.file.Path;
import java.nio.file.Paths;


/**
 *
 * @author dell
 */
public class QRGenerator {
    public static void genererQR(
            String texte,
            String chemin)
            throws Exception {

        BitMatrix matrix =
                new MultiFormatWriter()
                .encode(
                        texte,
                        BarcodeFormat.QR_CODE,
                        300,
                        300);

        Path path = Paths.get(chemin);

        MatrixToImageWriter.writeToPath(
                matrix,
                "PNG",
                path);
    }

    
}

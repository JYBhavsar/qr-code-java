package com.qrcode.demo;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.common.HybridBinarizer;
import com.google.zxing.qrcode.QRCodeReader;
import com.google.zxing.qrcode.QRCodeWriter;

import javax.imageio.ImageIO;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class QRCodeDecoder {
    public static void decodeMyQRCode(Path filePath) {

        try {
            QRCodeReader qrCodeReader = new QRCodeReader();
            Result result = new MultiFormatReader().decode(new BinaryBitmap(new HybridBinarizer(new BufferedImageLuminanceSource(ImageIO.read(filePath.toFile())))));

            System.out.println("Decoded result: "+result);

        }catch (NotFoundException | IOException e){
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        Path filePath = Paths.get("resources/generated_qr/qr_code.png");
        decodeMyQRCode(filePath);
    }
}

package com.qrcode.demo;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class QRCodeGenerator {

    public static void generateQRCode(String text, Path filePath){

        try {
            QRCodeWriter qrCodeWriter = new QRCodeWriter();

            BitMatrix bitMatrix = qrCodeWriter.encode(text, BarcodeFormat.QR_CODE, 300, 300);
            MatrixToImageWriter.writeToPath(bitMatrix, "PNG", filePath);

            System.out.println("QR Code generated successfully at:"+filePath);
        } catch (WriterException | IOException e) {
            throw  new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
            String text = "https://infinitecastle.dev";
            Path filePath = Paths.get("resources/generated_qr/qr_code.png");
            generateQRCode(text,filePath);
    }
}
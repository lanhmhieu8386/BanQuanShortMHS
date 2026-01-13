package com.example.assignment_1_sof3012.QRCode;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Path;

public class QRCodeHelper {
    public static void generateQRCodeImage(String text, int width, int height, String filePath) {
        try {
            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            BitMatrix bitMatrix = qrCodeWriter.encode(text, BarcodeFormat.QR_CODE, width, height);

            Path path = FileSystems.getDefault().getPath(filePath);

            // tạo thư mục nếu chưa tồn tại
            File file = new File(filePath);
            File parentDir = file.getParentFile();
            if (parentDir != null && !parentDir.exists()) {
                parentDir.mkdirs();
            }

            MatrixToImageWriter.writeToPath(bitMatrix, "PNG", path);

            System.out.println("QR Code đã tạo: " + filePath);
        } catch (WriterException e) {
            e.printStackTrace();
            System.err.println("Lỗi WriterException khi tạo QR Code");
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Lỗi IO khi lưu QR Code");
        }
    }
}

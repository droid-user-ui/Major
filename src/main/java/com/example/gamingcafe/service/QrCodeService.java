package com.example.gamingcafe.service;

import java.io.IOException;
import java.io.InputStream;

public interface QrCodeService {
    byte[] generateQrCode(String text, int width, int height) throws IOException;
    String decodeQrCode(InputStream inputStream) throws IOException;
}

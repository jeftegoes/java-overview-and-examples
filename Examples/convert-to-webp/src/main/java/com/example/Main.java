package com.example;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    static void main() throws IOException {
        Path path = Path.of("dog.jpg");
        String fileName = getFileNameWithoutExtension(path);

        byte[] pngBytes = Files.readAllBytes(path);

        byte[] webpBytes = convertToWebp(pngBytes);

        Files.write(Path.of(fileName + ".webp"), webpBytes);
    }

    public static String getFileNameWithoutExtension(Path path) {
        String fileName = path.getFileName().toString();
        int extensionIndex = fileName.lastIndexOf('.');

        return extensionIndex > 0
                ? fileName.substring(0, extensionIndex)
                : fileName;
    }

    public static byte[] convertToWebp(byte[] inputBytes) throws IOException {
        BufferedImage image = ImageIO.read(
                new ByteArrayInputStream(inputBytes)
        );

        if (image == null) {
            throw new IOException("Invalid image");
        }

        try (ByteArrayOutputStream output = new ByteArrayOutputStream()) {

            ImageIO.write(image, "webp", output);

            return output.toByteArray();
        }
    }
}

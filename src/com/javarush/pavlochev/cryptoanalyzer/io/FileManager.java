package com.javarush.pavlochev.cryptoanalyzer.io;

import com.javarush.pavlochev.cryptoanalyzer.cipher.CaesarCipher;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileManager {
    private final CaesarCipher cipher;

    public FileManager(CaesarCipher cipher) {
        this.cipher = cipher;
    }

    public void processFile(Path source, Path destination, int key, boolean isEncrypt) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(source, StandardCharsets.UTF_8);
             BufferedWriter writer = Files.newBufferedWriter(destination, StandardCharsets.UTF_8)) {
            int character;
            while ((character = reader.read()) != -1) {
                char ch = (char) character;
                char processed = isEncrypt ? cipher.encrypt(ch, key) : cipher.decrypt(ch, key);
                writer.write(processed);
            }
        }
    }
}
package com.javarush.pavlochev.cryptoanalyzer;

import com.javarush.pavlochev.cryptoanalyzer.cipher.CaesarCipher;
import com.javarush.pavlochev.cryptoanalyzer.io.FileManager;
import com.javarush.pavlochev.cryptoanalyzer.util.Validator;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CaesarCipher cipher = new CaesarCipher();
        FileManager fileManager = new FileManager(cipher);

        while (true) {
            System.out.println("\nЯ ПРОГРАММА ШИФРОВАЛЬЩИК/ДЕШИФРОВАЛЬЩИК");
            System.out.println("1. Зашифровать");
            System.out.println("2. Расшифровать");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("0")) {
                System.out.println("Программа завершена.");
                break;
            }

            try {
                System.out.print("Введите путь к исходному файлу: ");
                String sourcePathStr = scanner.nextLine().trim();
                Path sourcePath = Paths.get(sourcePathStr);
                Validator.validateSourceFile(sourcePath);

                System.out.print("Введите путь к файлу для результата: ");
                String destPathStr = scanner.nextLine().trim();
                Path destPath = Paths.get(destPathStr);

                System.out.print("Введите ключ (целое число): ");
                int key = Integer.parseInt(scanner.nextLine().trim());

                boolean isEncrypt = choice.equals("1");
                fileManager.processFile(sourcePath, destPath, key, isEncrypt);
                System.out.println("Операция успешно завершена!");

            } catch (NumberFormatException e) {
                System.out.println("Ошибка: Ключ должен быть целым числом.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Произошла непредвиденная ошибка: " + e.getMessage());
            }
        }
        scanner.close();
    }
}

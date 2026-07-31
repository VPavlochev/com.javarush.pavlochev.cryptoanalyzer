package com.javarush.pavlochev.cryptoanalyzer.util;

import java.nio.file.Files;
import java.nio.file.Path;

public class Validator {
    public static void validateSourceFile(Path path) {
        if (!Files.exists(path)) {
            throw new IllegalArgumentException("Ошибка: Исходный файл не найден по пути: " + path);
        }
        if (!Files.isReadable(path)) {
            throw new IllegalArgumentException("Ошибка: Отсутствуют права на чтение файла: " + path);
        }
    }
}
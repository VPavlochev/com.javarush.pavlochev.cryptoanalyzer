package com.javarush.pavlochev.cryptoanalyzer.cipher;

public class CaesarCipher {
    private static final char[] ALPHABET = {
            'а', 'б', 'в', 'г', 'д', 'е', 'ё', 'ж', 'з', 'и', 'й', 'к', 'л', 'м', 'н', 'о', 'п', 'р', 'с', 'т', 'у', 'ф',
            'х', 'ц', 'ч', 'ш', 'щ', 'ъ', 'ы', 'ь', 'э', 'ю', 'я',
            '.', ',', '«', '»', ':', '!', '?', ' '
    };

    public char encrypt(char c, int key) {
        boolean isUpperCase = Character.isUpperCase(c);
        char lowerC = Character.toLowerCase(c);
        int index = indexOf(lowerC);
        if (index == -1) return c;
        int newIndex = (index + key) % ALPHABET.length;
        char result = ALPHABET[newIndex];
        return isUpperCase ? Character.toUpperCase(result) : result;
    }

    public char decrypt(char c, int key) {
        boolean isUpperCase = Character.isUpperCase(c);
        char lowerC = Character.toLowerCase(c);
        int index = indexOf(lowerC);
        if (index == -1) return c;
        int newIndex = (index - (key % ALPHABET.length) + ALPHABET.length) % ALPHABET.length;
        char result = ALPHABET[newIndex];
        return isUpperCase ? Character.toUpperCase(result) : result;
    }

    private int indexOf(char c) {
        for (int i = 0; i < ALPHABET.length; i++) {
            if (ALPHABET[i] == c) return i;
        }
        return -1;
    }
}

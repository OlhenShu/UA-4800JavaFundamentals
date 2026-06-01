package com.softserve.academy.module13.homework;

public class CaesarCode {

    public static void main(String[] args) {
        String text = "Hello, World!";
        int shift = 3;
        String encodedText = encrypt(text, shift);
        System.out.println("Encoded text: " + encodedText);
        String decodedText = decrypt(encodedText, shift);
        System.out.println("Decoded text: " + decodedText);
    }

    public static String encrypt(String text, int shift) {
        StringBuilder encodedText = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                c = (char) ((c - base + shift) % 26 + base);
            }
            encodedText.append(c);
        }
        return encodedText.toString();
    }

    public static String decrypt(String text, int shift) {
        StringBuilder encodedText = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                c = (char) ((c - base - shift + 26) % 26 + base);
            }
            encodedText.append(c);
        }
        return encodedText.toString();
    }

}

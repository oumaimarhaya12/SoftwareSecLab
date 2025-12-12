package com.security;

public class AtbashCipherTest {

    public static void main(String[] args) {
        String ciphertext = "tivzgqlyzooblfmvvwglwlmldrhglhvmwnvblfiqzezurovhglnbvnzrokilerwvwzggsv" +
                "ylgglnlugsrhozy";

        System.out.println("╔══════════════════════════════════════════════════════════════════════╗");
        System.out.println("║              ATBASH CIPHER (REVERSE ALPHABET) DECODER                ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════════╝\n");

        System.out.println("CIPHER METHOD: Atbash (Reverse Alphabet)");
        System.out.println("Each letter is replaced with its reverse:");
        System.out.println("A↔Z, B↔Y, C↔X, D↔W, E↔V, F↔U, G↔T, H↔S, I↔R, J↔Q, K↔P, L↔O, M↔N");
        System.out.println();

        System.out.println("GIVEN CIPHERTEXT:");
        System.out.println("-".repeat(70));
        System.out.println(formatText(ciphertext, 70));
        System.out.println("-".repeat(70));
        System.out.println("Length: " + ciphertext.length() + " characters\n");

        // Decode using Atbash
        String plaintext = atbashDecode(ciphertext);

        System.out.println("DECODED PLAINTEXT:");
        System.out.println("=".repeat(70));
        System.out.println(formatText(plaintext, 70));
        System.out.println("=".repeat(70));

        // Show character mapping examples
        System.out.println("\nEXAMPLE CHARACTER MAPPINGS:");
        System.out.println("-".repeat(70));
        showMappingExamples(ciphertext, plaintext);

        // Summary
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ANSWER:");
        System.out.println("=".repeat(70));
        System.out.println("Plaintext: " + plaintext);
        System.out.println("=".repeat(70));
    }

    /**
     * Atbash cipher: Replace each letter with its reverse in the alphabet
     * A↔Z, B↔Y, C↔X, etc.
     */
    public static String atbashDecode(String text) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                // Reverse: A becomes Z, B becomes Y, etc.
                // Formula: reversed = base + (25 - (c - base))
                char reversed = (char) (base + (25 - (c - base)));
                result.append(reversed);
            } else {
                result.append(c);
            }
        }

        return result.toString();
    }

    /**
     * Show how some characters were mapped
     */
    public static void showMappingExamples(String cipher, String plain) {
        System.out.println("First 10 character transformations:");

        int count = 0;
        for (int i = 0; i < cipher.length() && count < 10; i++) {
            char c = cipher.charAt(i);
            char p = plain.charAt(i);

            if (Character.isLetter(c)) {
                count++;
                System.out.printf("  %d. '%c' → '%c'%n", count, c, p);
            }
        }

        System.out.println("\nAtbash mapping table:");
        System.out.println("  Cipher: A B C D E F G H I J K L M N O P Q R S T U V W X Y Z");
        System.out.println("  Plain:  Z Y X W V U T S R Q P O N M L K J I H G F E D C B A");
    }

    /**
     * Format text into lines of specified length
     */
    public static String formatText(String text, int lineLength) {
        StringBuilder formatted = new StringBuilder();
        int pos = 0;

        while (pos < text.length()) {
            int end = Math.min(pos + lineLength, text.length());
            formatted.append(text.substring(pos, end)).append("\n");
            pos = end;
        }

        return formatted.toString().trim();
    }

    /**
     * Alternative implementation using Caesar cipher with key 25
     * (Since Atbash is equivalent to Caesar with shift of 25 or -1)
     */
    public static String atbashUsingCaesar(String text) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                // Shift by 25 (or -1) positions
                int shifted = (c - base + 25) % 26;
                result.append((char) (shifted + base));
            } else {
                result.append(c);
            }
        }

        return result.toString();
    }
}
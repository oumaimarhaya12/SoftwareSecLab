package com.security;

public class FrequencyAnalysisTest {

    public static double[] englishFreq = {
            0.082, 0.015, 0.028, 0.043, 0.127, 0.022, 0.020, 0.061, 0.070, 0.002,
            0.008, 0.040, 0.024, 0.067, 0.075, 0.019, 0.001, 0.060, 0.063, 0.091,
            0.028, 0.010, 0.023, 0.001, 0.020, 0.001
    };

    public static void main(String[] args) {
        System.out.println("=== Caesar Cipher Frequency Analysis Test ===\n");

        // Test 1: Simple message
        testFrequencyAnalysis(
                "The quick brown fox jumps over the lazy dog",
                5
        );

        // Test 2: Longer text (more accurate)
        testFrequencyAnalysis(
                "In cryptography, a Caesar cipher is one of the simplest and most widely " +
                        "known encryption techniques. It is a type of substitution cipher in which " +
                        "each letter in the plaintext is replaced by a letter some fixed number of " +
                        "positions down the alphabet.",
                13
        );

        // Test 3: Real-world scenario
        testRealWorldScenario();

        // Test 4: Compare with brute force
        compareWithBruteForce();
    }

    public static void testFrequencyAnalysis(String plaintext, int actualKey) {
        System.out.println("--- Frequency Analysis Test ---");
        System.out.println("Original text: " + plaintext);
        System.out.println("Actual key: " + actualKey);

        String encrypted = encryption.encrypt(plaintext, actualKey);
        System.out.println("Encrypted: " + encrypted);

        int foundKey = findCaesarKeyByIC(encrypted);
        System.out.println("Found key: " + foundKey);

        encryption enc = new encryption();
        String decrypted = enc.decrypt(encrypted, foundKey);
        System.out.println("Decrypted: " + decrypted);

        boolean success = (foundKey == actualKey);
        System.out.println("Status: " + (success ? "SUCCESS ✓" : "FAILED ✗"));
        System.out.println();
    }

    public static int findCaesarKeyByIC(String ciphertext) {
        double[] freq = new double[26];
        int total = 0;

        for (char c : ciphertext.toLowerCase().toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                freq[c - 'a']++;
                total++;
            }
        }

        // Handle edge case: no letters in text
        if (total == 0) {
            return 0;
        }

        for (int i = 0; i < 26; i++) {
            freq[i] /= total;
        }

        double bestIC = 0;
        int bestKey = 0;
        for (int shift = 0; shift < 26; shift++) {
            double ic = 0;
            for (int i = 0; i < 26; i++) {
                ic += englishFreq[i] * freq[(i + shift) % 26];
            }
            if (ic > bestIC) {
                bestIC = ic;
                bestKey = shift;
            }
        }

        return bestKey;
    }

    public static void testRealWorldScenario() {
        System.out.println("--- Real-World Scenario ---");
        System.out.println("You intercepted an encrypted message:\n");

        String intercepted = "Wkh vhfuhw phhwlqj lv vfkhgxohg iru plgqljkw dw wkh rog zduhkrxvh";
        System.out.println("Intercepted: " + intercepted);

        int foundKey = findCaesarKeyByIC(intercepted);
        System.out.println("Auto-detected key: " + foundKey);

        encryption enc = new encryption();
        String decrypted = enc.decrypt(intercepted, foundKey);
        System.out.println("Decrypted message: " + decrypted);
        System.out.println();
    }

    public static void compareWithBruteForce() {
        System.out.println("--- Comparison: Frequency Analysis vs Brute Force ---");

        String message = "Attack at dawn with full force";
        int key = 17;
        String encrypted = encryption.encrypt(message, key);

        System.out.println("Original: " + message);
        System.out.println("Key used: " + key);
        System.out.println("Encrypted: " + encrypted);
        System.out.println();

        // Method 1: Frequency Analysis
        System.out.println("Method 1: Frequency Analysis (automatic)");
        long start1 = System.nanoTime();
        int foundKey = findCaesarKeyByIC(encrypted);
        encryption enc = new encryption();
        String result1 = enc.decrypt(encrypted, foundKey);
        long end1 = System.nanoTime();

        System.out.println("Found key: " + foundKey);
        System.out.println("Result: " + result1);
        System.out.println("Time: " + (end1 - start1) / 1000 + " microseconds");
        System.out.println();

        // Method 2: Brute Force
        System.out.println("Method 2: Brute Force (requires human to read all)");
        long start2 = System.nanoTime();

        for (int k = 0; k < 26; k++) {
            try {
                String attempt = enc.decrypt(encrypted, k);
                boolean isCorrect = attempt.equals(message);
                System.out.println("Key " + String.format("%2d", k) + ": " + attempt +
                        (isCorrect ? " ← CORRECT!" : ""));
            } catch (Exception e) {
                System.out.println("Key " + String.format("%2d", k) + ": ERROR - " + e.getMessage());
            }
        }

        long end2 = System.nanoTime();
        System.out.println("\nTime: " + (end2 - start2) / 1000 + " microseconds");
        System.out.println("(But human must read all 26 options!)");
    }
}
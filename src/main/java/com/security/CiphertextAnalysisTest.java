package com.security;

public class CiphertextAnalysisTest {

    // English letter frequencies (A-Z)
    public static double[] englishFreq = {
            0.082, 0.015, 0.028, 0.043, 0.127, 0.022, 0.020, 0.061, 0.070, 0.002,
            0.008, 0.040, 0.024, 0.067, 0.075, 0.019, 0.001, 0.060, 0.063, 0.091,
            0.028, 0.010, 0.023, 0.001, 0.020, 0.001
    };

    public static void main(String[] args) {
        // The given ciphertext
        String ciphertext = "aolylhyladvrpukzvmjyfwavnyhwofpuaopzdvyskjyfwavnyhwofaohadpsszavwfv" +
                "byrpkzpzalymyvtylhkpunfvbympslzhukjyfwavnyhwofaohadpsszavwthqvynvc" +
                "lyutluazmyvtylhkpunfvbympslzhufdhfaolrlfvmaolulealelyjpzlpzaolylcl" +
                "yzlvmaolhswohila";

        System.out.println("╔══════════════════════════════════════════════════════════════════════╗");
        System.out.println("║           CAESAR CIPHER ANALYSIS - ANSWER TO QUESTION 4             ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════════╝\n");

        System.out.println("GIVEN CIPHERTEXT:");
        System.out.println("-".repeat(70));
        System.out.println(formatText(ciphertext, 70));
        System.out.println("-".repeat(70));
        System.out.println("Length: " + ciphertext.length() + " characters\n");

        // Step 1: Use Frequency Analysis to find the key
        System.out.println("STEP 1: Finding the key using Frequency Analysis...\n");
        int foundKey = findCaesarKeyByIC(ciphertext);
        System.out.println("✓ KEY FOUND: " + foundKey + "\n");

        // Step 2: Decrypt the message
        System.out.println("STEP 2: Decrypting the message with key " + foundKey + "...\n");
        encryption enc = new encryption();
        String decrypted = enc.decrypt(ciphertext, foundKey);

        System.out.println("DECRYPTED PLAINTEXT:");
        System.out.println("=".repeat(70));
        System.out.println(formatText(decrypted, 70));
        System.out.println("=".repeat(70));

        // Step 3: Show frequency analysis details
        System.out.println("\nFREQUENCY ANALYSIS DETAILS:");
        System.out.println("-".repeat(70));
        showFrequencyComparison(ciphertext);

        // Step 4: Verify with brute force (show key options around the found key)
        System.out.println("\nVERIFICATION (Showing keys around " + foundKey + "):");
        System.out.println("-".repeat(70));
        for (int key = Math.max(0, foundKey - 2); key <= Math.min(25, foundKey + 2); key++) {
            String attempt = enc.decrypt(ciphertext, key);
            String preview = attempt.substring(0, Math.min(60, attempt.length())) + "...";
            String marker = (key == foundKey) ? " ← CORRECT KEY" : "";
            System.out.printf("Key %2d: %s%s%n", key, preview, marker);
        }

        // Summary
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ANSWER SUMMARY:");
        System.out.println("=".repeat(70));
        System.out.println("Key: " + foundKey);
        System.out.println("Ciphertext: " + ciphertext.substring(0, 50) + "...");
        System.out.println("Plaintext: " + decrypted.substring(0, 50) + "...");
        System.out.println("=".repeat(70));
    }

    // Find the Caesar cipher key using Index of Coincidence
    public static int findCaesarKeyByIC(String ciphertext) {
        double[] freq = new double[26];
        int total = 0;

        // Count letter frequencies
        for (char c : ciphertext.toLowerCase().toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                freq[c - 'a']++;
                total++;
            }
        }

        if (total == 0) return 0;

        // Convert to percentages
        for (int i = 0; i < 26; i++) {
            freq[i] /= total;
        }

        // Try all shifts and find best match to English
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

    // Show frequency comparison
    public static void showFrequencyComparison(String ciphertext) {
        int[] counts = new int[26];
        int total = 0;

        for (char c : ciphertext.toLowerCase().toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                counts[c - 'a']++;
                total++;
            }
        }

        System.out.println("\nTop 5 most frequent letters in CIPHERTEXT:");

        // Create a copy to find top 5
        int[] countsCopy = counts.clone();

        for (int rank = 0; rank < 5; rank++) {
            int maxIdx = 0;
            for (int i = 1; i < 26; i++) {
                if (countsCopy[i] > countsCopy[maxIdx]) {
                    maxIdx = i;
                }
            }

            char letter = (char)('A' + maxIdx);
            double percentage = (countsCopy[maxIdx] * 100.0) / total;
            System.out.printf("  %d. %c: %5.2f%% (%d occurrences)%n",
                    rank + 1, letter, percentage, countsCopy[maxIdx]);

            countsCopy[maxIdx] = -1;
        }

        System.out.println("\nExpected top letters in ENGLISH: E, T, A, O, I, N, S, H, R");
        System.out.println("(The frequency analysis matches these patterns after decryption)");
    }

    // Format text into lines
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
}
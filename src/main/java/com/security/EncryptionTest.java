package com.security;

public class EncryptionTest {
    public static void main(String[] args) {
        // Test Case 1: Basic encryption
        testCase("ABC", 1, "BCD");

        // Test Case 2: Wrap around
        testCase("XYZ", 3, "ABC");

        // Test Case 3: Mixed case
        testCase("Hello", 5, "Mjqqt");

        // Test Case 4: With spaces and punctuation
        testCase("Hello, World!", 3, "Khoor, Zruog!");

        // Test Case 5: Large key
        testCase("Test", 28, "Vguv");
    }

    public static void testCase(String input, int key, String expected) {
        String result = encryption.encrypt(input, key);
        boolean passed = result.equals(expected);

        System.out.println("Input: " + input);
        System.out.println("Key: " + key);
        System.out.println("Expected: " + expected);
        System.out.println("Got: " + result);
        System.out.println("Status: " + (passed ? "PASSED ✓" : "FAILED ✗"));
        System.out.println("---");
    }
}
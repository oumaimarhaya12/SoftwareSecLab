package com.security;

public class encryption {
        public static String encrypt(String plainText, int key) {
            StringBuilder cipherText = new StringBuilder();
            key = key % 26;
            for (char c : plainText.toCharArray()) {
                char base = 0;
                if (Character.isLetter(c)) {
                    base = Character.isUpperCase(c) ? 'A' : 'a';
                    int shifted = (c - base + key) % 26;
                    cipherText.append((char) (shifted + base));
                } else {
                    cipherText.append(c);
                }
            }
            return cipherText.toString();
        }

        // ✓ CORRECTED decrypt method
        public String decrypt(String cipherText, int key) {
            return encrypt(cipherText, 26 - (key % 26));
        }

    public void caesarBruteforce(String ciphertext) {
        for(int key=0;key<26;key++){
            String decrypted=decrypt(ciphertext,key);
            System.out.println("key :"+key+" decryption result:"+decrypted);
        }
    }
    public static double[] englishFreq = {
            0.082,0.015,0.028,0.043,0.127,0.022,0.020,0.061,0.070,0.002,0.008,
            0.040,0.024,0.067,0.075,0.019,0.001,0.060,0.063,0.091,0.028,0.010,
            0.023,0.001,0.020,0.001
    };
    public static int findCaesarKeyByIC(String cipherText) {
        double[] freq=new double[26];
        int total=0;
        for(char c:cipherText.toLowerCase().toCharArray()){
            if(c>='a' && c<='z'){
                freq[c-'a']++;
                total++;
            }
        }
        for(int i=0;i<26;i++){
            freq[i]=freq[i]/total;
        }
            double bestIC=0;
            int bestKey=0;
            for(int shift=0;shift<26;shift++){
                double ic=0;
                for(int i=0;i<26;i++){
                    ic+=englishFreq[i]*freq[(i+shift)%26];
                }
                if(ic>bestIC){
                    bestIC=ic;
                    bestKey=shift;
            }
        }
  return bestKey;
    }

}

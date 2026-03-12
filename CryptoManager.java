package assignment33;

/**
 
 util class that performs encryption and decryption
 * using three classic cipher techniques: caesar, Vigenere, and Playfair.
 * 
 */
public class CryptoManager {

    private static final char LOWER_RANGE = ' ';
    private static final char UPPER_RANGE = '_';
    private static final int RANGE = UPPER_RANGE - LOWER_RANGE + 1;
    private static final String ALPHABET64 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789 !\"#$%&'()*+,-./:;<=>?@[\\]^_";

    
    /**
     * checks if every char in str falls is in ASCII range
     */
    
    public static boolean isStringInBounds(String plainText) {
        for (int i = 0; i < plainText.length(); i++) {
            char c = plainText.charAt(i);
            if (c < LOWER_RANGE || c > UPPER_RANGE) {
                return false;
            }
        }
        return true;
    }

    /**
     * encrypts a str using the Caesar cipher.
     * & each char is shifted forward by keyval.
     */
    
    // Caesar Encryption
    public static String caesarEncryption(String plainText, int key) {
        String encrypted = "";
        for (int i = 0; i < plainText.length(); i++) {
            char c = plainText.charAt(i);
            int enc = (c - LOWER_RANGE + key) % RANGE;
            encrypted += (char) (enc + LOWER_RANGE);
        }
        return encrypted;
    }

    // Caesar Decryption
    public static String caesarDecryption(String encryptedText, int key) {
        String decrypted = "";
        for (int i = 0; i < encryptedText.length(); i++) {
            char c = encryptedText.charAt(i);
            int dec = (c - LOWER_RANGE - key + RANGE) % RANGE;
            decrypted += (char) (dec + LOWER_RANGE);
        }
        return decrypted;
    }
    
    /**
     * encrypts text using the Vigenere cipher.
     *  key repeats if shorter than plaintxt.
     */

    // Vigenere Encryption
    public static String vigenereEncryption(String plainText, String key) {
        String encrypted = "";
        int keyIndex = 0;

        for (int i = 0; i < plainText.length(); i++) {
            char p = plainText.charAt(i);
            char k = key.charAt(keyIndex);

            int pVal = p - LOWER_RANGE;
            int kVal = k - LOWER_RANGE;

            int encVal = (pVal + kVal) % RANGE;

            encrypted += (char) (encVal + LOWER_RANGE);
            keyIndex = (keyIndex + 1) % key.length();
        }

        return encrypted;
    }

    // Vigenere Decryption
    public static String vigenereDecryption(String encryptedText, String key) {
        String decrypted = "";
        int keyIndex = 0;

        for (int i = 0; i < encryptedText.length(); i++) {
            char e = encryptedText.charAt(i);
            char k = key.charAt(keyIndex);

            int eVal = e - LOWER_RANGE;
            int kVal = k - LOWER_RANGE;

            int decVal = (eVal - kVal + RANGE) % RANGE;

            decrypted += (char) (decVal + LOWER_RANGE);
            keyIndex = (keyIndex + 1) % key.length();
        }

        return decrypted;
    }
    /**
     * encrypts using an 8x8 matrix.
     * if the plaintext length is odd, x is added at end.
     */
    
    // Playfair Encryption
    public static String playfairEncryption(String plainText, String key) {

        char[][] matrix = new char[8][8];
        boolean[] used = new boolean[128];
        String combined = key + ALPHABET64;

        int index = 0;
        for (int i = 0; i < combined.length(); i++) {
            char c = combined.charAt(i);
            if (!used[c]) {
                matrix[index / 8][index % 8] = c;
                used[c] = true;
                index++;
            }
            if (index == 64)
                break;
        }

        if (plainText.length() % 2 != 0)
            plainText += "X";

        String encrypted = "";

        for (int i = 0; i < plainText.length(); i += 2) {

            char a = plainText.charAt(i);
            char b = plainText.charAt(i + 1);

            int r1 = 0, c1 = 0, r2 = 0, c2 = 0;

            for (int r = 0; r < 8; r++) {
                for (int c = 0; c < 8; c++) {
                    if (matrix[r][c] == a) {
                        r1 = r;
                        c1 = c;
                    }
                    if (matrix[r][c] == b) {
                        r2 = r;
                        c2 = c;
                    }
                }
            }

            if (r1 == r2) {
                encrypted += matrix[r1][(c1 + 1) % 8];
                encrypted += matrix[r2][(c2 + 1) % 8];
            } else if (c1 == c2) {
                encrypted += matrix[(r1 + 1) % 8][c1];
                encrypted += matrix[(r2 + 1) % 8][c2];
            } else {
                encrypted += matrix[r1][c2];
                encrypted += matrix[r2][c1];
            }
        }

        return encrypted;
    }

    // Playfair Decryption
    public static String playfairDecryption(String encryptedText, String key) {
    	
    	// i rebuild the matrix here again so encryption and decryption
    	// always use the same layout
        char[][] matrix = new char[8][8];
        boolean[] used = new boolean[128];
        String combined = key + ALPHABET64;

        int index = 0;
        for (int i = 0; i < combined.length(); i++) {
            char c = combined.charAt(i);
            if (!used[c]) {
                matrix[index / 8][index % 8] = c;
                used[c] = true;
                index++;
            }
            if (index == 64)
                break;
        }

        String decrypted = "";

        for (int i = 0; i < encryptedText.length(); i += 2) {

            char a = encryptedText.charAt(i);
            char b = encryptedText.charAt(i + 1);

            int r1 = 0, c1 = 0, r2 = 0, c2 = 0;

            for (int r = 0; r < 8; r++) {
                for (int c = 0; c < 8; c++) {
                    if (matrix[r][c] == a) {
                        r1 = r;
                        c1 = c;
                    }
                    if (matrix[r][c] == b) {
                        r2 = r;
                        c2 = c;
                    }
                }
            }

            if (r1 == r2) {
                decrypted += matrix[r1][(c1 + 7) % 8];
                decrypted += matrix[r2][(c2 + 7) % 8];
            } else if (c1 == c2) {
                decrypted += matrix[(r1 + 7) % 8][c1];
                decrypted += matrix[(r2 + 7) % 8][c2];
            } else {
                decrypted += matrix[r1][c2];
                decrypted += matrix[r2][c1];
            }
        }

        return decrypted;
    } }
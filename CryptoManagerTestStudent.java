package assignment33;

import static org.junit.Assert.*;
import org.junit.Test;

public class CryptoManagerTestStudent {
	
	  /* 
    
     confirms that the method correctly identifies
    whether a string has valid chars.
    */

    /* sStringInBounds Tests  */
    @Test
    public void testIsStringInBoundsValidString() {
        assertTrue(CryptoManager.isStringInBounds("HELLO STUDENT"));
    }

    @Test
    public void testIsStringInBoundsInvalidString() {
        assertFalse(CryptoManager.isStringInBounds("hello*")); 
    }

    /*
    caesar shifts characters forward in the ASCII range.
   confirms that encryption and decryption
    acts correct.
    */
    /* Caesar Cipher Tests */
    @Test
    public void testCaesarEncryptionDecryption() {
        String text = "JAVA TEST";
        int key = 7;
        String encrypted = CryptoManager.caesarEncryption(text, key);
        String decrypted = CryptoManager.caesarDecryption(encrypted, key);
        assertEquals(text, decrypted);
    }

    @Test
    public void testCaesarEncryptionEdgeWrap() {
        String text = "_";
        int key = 1;
        String encrypted = CryptoManager.caesarEncryption(text, key);
        assertEquals(" ", encrypted);
    }

    @Test
    public void testCaesarDecryptionEdgeWrap() {
        String text = " ";
        int key = 1;
        String decrypted = CryptoManager.caesarDecryption(text, key);
        assertEquals("_", decrypted);
    }


    /* 
        uses a repeating keyword to shift
       characters differently for each position.
       --------------------------------------------------- */
    @Test
    public void testVigenereEncryptionDecryption() {
        String text = "SECURITY";
        String key = "LOCK";
        String encrypted = CryptoManager.vigenereEncryption(text, key);
        String decrypted = CryptoManager.vigenereDecryption(encrypted, key);
        assertEquals(text, decrypted);
    }

    @Test
    public void testVigenereSingleCharacter() {
        String text = "Z";
        String key = "A";
        String encrypted = CryptoManager.vigenereEncryption(text, key);
        String decrypted = CryptoManager.vigenereDecryption(encrypted, key);
        assertEquals(text, decrypted);
    }

    /*  Playfair Cipher Tests */
    @Test
    public void testPlayfairEncryptionDecryption() {
        String text = "HELLO WORLD";
        String key = "SECRET";
        String encrypted = CryptoManager.playfairEncryption(text, key);
        String decrypted = CryptoManager.playfairDecryption(encrypted, key);
        // Playfair adds x char if length is odd; in this case, "HELLO WORLD" is 11 chars, so decrypted may add x char
        
        assertTrue(decrypted.startsWith("HELLO WORLD"));
    }

    @Test
    public void testPlayfairSingleCharacter() {
        String text = "G";
        String key = "CODE";
        String encrypted = CryptoManager.playfairEncryption(text, key);
        String decrypted = CryptoManager.playfairDecryption(encrypted, key);
        assertEquals(text + "X", decrypted);
    }

    @Test
    public void testPlayfairTwoCharacters() {
        String text = "AB";
        String key = "KEY";
        String encrypted = CryptoManager.playfairEncryption(text, key);
        String decrypted = CryptoManager.playfairDecryption(encrypted, key);
        assertEquals(text, decrypted);
    }

    @Test
    public void testPlayfairSymbols() {
        String text = "@!";
        String key = "SYMBOL";
        String encrypted = CryptoManager.playfairEncryption(text, key);
        String decrypted = CryptoManager.playfairDecryption(encrypted, key);
        assertEquals(text, decrypted);
    }
}
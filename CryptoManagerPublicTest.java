package assignment33;

import static org.junit.Assert.*;
import org.junit.Test;

public class CryptoManagerPublicTest {

    @Test
    public void testCaesar() {

        String text = "ABC XYZ";
        int key = 4;

        assertEquals(text,
                CryptoManager.caesarDecryption(
                        CryptoManager.caesarEncryption(text, key), key));
    }

    @Test
    public void testVigenere() {

        String text = "SECURE DATA";
        String key = "KEY";

        assertEquals(text,
                CryptoManager.vigenereDecryption(
                        CryptoManager.vigenereEncryption(text, key), key));
    }
}
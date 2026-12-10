// Question 10: Write a Java program to create an interface Encryptable with methods encrypt
// (String data) and decrypt (String encryptedData) that define encryption and decryption
// operations. Create two classes AES and RSA that implement the Encryptable interface and provide
// their own encryption and decryption algorithms.

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.spec.MGF1ParameterSpec;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;

public class Question10EncryptDecrypt {
    interface Encryptable {
        String encrypt(String data) throws GeneralSecurityException;
        String decrypt(String encryptedData) throws GeneralSecurityException;
    }

    // Base64 turns bytes into text so we can print them in the terminal.
    static String encode(byte[] bytes) {
        return Base64.getEncoder().encodeToString(bytes);
    }

    static byte[] decode(String text) {
        return Base64.getDecoder().decode(text);
    }

    static class AES implements Encryptable {
        private final SecretKey key;

        AES() throws GeneralSecurityException {
            KeyGenerator generator = KeyGenerator.getInstance("AES");
            generator.init(128);
            key = generator.generateKey(); // AES uses one secret key for both operations.
        }

        @Override
        public String encrypt(String data) throws GeneralSecurityException {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.ENCRYPT_MODE, key); // Java generates a fresh IV for this message.
            byte[] encrypted = cipher.doFinal(data.getBytes(StandardCharsets.UTF_8));
            // Keep the IV with the encrypted bytes so decrypt can read it.
            return encode(cipher.getIV()) + ":" + encode(encrypted);
        }

        @Override
        public String decrypt(String encryptedData) throws GeneralSecurityException {
            String[] parts = encryptedData.split(":", 2);
            if (parts.length != 2) {
                throw new IllegalArgumentException("The AES message must contain an IV and data.");
            }
            GCMParameterSpec settings = new GCMParameterSpec(128, decode(parts[0]));
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.DECRYPT_MODE, key, settings);
            return new String(cipher.doFinal(decode(parts[1])), StandardCharsets.UTF_8);
        }
    }

    static class RSA implements Encryptable {
        private final KeyPair keys;
        private static final String MODE = "RSA/ECB/OAEPWithSHA-256AndMGF1Padding";
        private static final OAEPParameterSpec SETTINGS = new OAEPParameterSpec(
                "SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT);

        RSA() throws GeneralSecurityException {
            KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
            generator.initialize(2048);
            keys = generator.generateKeyPair();
        }

        @Override
        public String encrypt(String data) throws GeneralSecurityException {
            Cipher cipher = Cipher.getInstance(MODE);
            cipher.init(Cipher.ENCRYPT_MODE, keys.getPublic(), SETTINGS); // Use the public key.
            return encode(cipher.doFinal(data.getBytes(StandardCharsets.UTF_8)));
        }

        @Override
        public String decrypt(String encryptedData) throws GeneralSecurityException {
            Cipher cipher = Cipher.getInstance(MODE);
            cipher.init(Cipher.DECRYPT_MODE, keys.getPrivate(), SETTINGS); // Use the private key.
            return new String(cipher.doFinal(decode(encryptedData)), StandardCharsets.UTF_8);
        }
    }

    static void showResult(String name, Encryptable example, String message)
            throws GeneralSecurityException {
        String encrypted = example.encrypt(message);
        System.out.println(name + " encrypted: " + encrypted);
        System.out.println(name + " decrypted: " + example.decrypt(encrypted));
    }

    public static void main(String[] args) throws GeneralSecurityException {
        String message = "Hello, Java!";
        showResult("AES", new AES(), message);
        showResult("RSA", new RSA(), message);
    }
}

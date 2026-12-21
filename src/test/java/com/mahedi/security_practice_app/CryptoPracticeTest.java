package com.mahedi.security_practice_app;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.util.Base64;
import java.util.HexFormat;

import static org.junit.jupiter.api.Assertions.*;

public class CryptoPracticeTest {

    @Test
    void encodingExample(){
        String original = "Spring Security tutorial";
        byte bytes[] = original.getBytes(StandardCharsets.UTF_8);
        String encoded = Base64.getEncoder().encodeToString(bytes);
        byte decodedBytes[] = Base64.getDecoder().decode(encoded);
        String decoded = new String(decodedBytes, StandardCharsets.UTF_8);

        assertEquals(original, decoded);
        System.out.println(encoded);
        System.out.println(decoded);
    }

    @Test
    void hashingExample() throws Exception{
        String original = "Spring Security with Mike";

        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte hash[] = digest.digest(original.getBytes(StandardCharsets.UTF_8));
        String result = HexFormat.of().formatHex(hash);
        assertEquals(32, hash.length);
        System.out.println(result);
    }

    @Test
    void bcryptExample() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
        String password = "Mike1234";
        String firstHash = encoder.encode(password);
        String secondHash = encoder.encode(password);
        assertNotEquals(firstHash, secondHash);
        assertTrue(encoder.matches(password, firstHash));
        assertFalse(encoder.matches("Mahedi", firstHash));
        System.out.println(firstHash);
        System.out.println(secondHash);
    }

    /// AES Encryption Example
    @Test
    void symmetricEncryptExp() throws Exception {
        KeyGenerator generator = KeyGenerator.getInstance("AES");
        generator.init(256);
        SecretKey key = generator.generateKey();
        String original = "Spring Security with Mahedi!";
        byte iv[] = new byte[12];
        new SecureRandom().nextBytes(iv);

        GCMParameterSpec parameters = new GCMParameterSpec(128, iv);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.ENCRYPT_MODE, key, parameters);

        byte encrypted[] = cipher.doFinal(original.getBytes(StandardCharsets.UTF_8));
        cipher.init(Cipher.DECRYPT_MODE, key, parameters);
        byte decrypted[] = cipher.doFinal(encrypted);
        String result = new String(decrypted, StandardCharsets.UTF_8);
        assertEquals(original, result);
    }


    // Asymmetric Encryption Example
    @Test
    void asymmetricEncryptExp() throws Exception {
        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(3072);
        KeyPair keys = generator.generateKeyPair();
        byte message[] = "Approved User or Transaction".getBytes(StandardCharsets.UTF_8);
        Signature signature = Signature.getInstance("SHA256withRSA");
        signature.initSign(keys.getPrivate());
        signature.update(message);
        byte signaturex[] = signature.sign();
        Signature verifier = Signature.getInstance("SHA256withRSA");
        verifier.initVerify(keys.getPublic());
        verifier.update(message);
        assertTrue(verifier.verify(signaturex));

    }
}

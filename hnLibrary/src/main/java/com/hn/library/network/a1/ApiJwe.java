package com.hn.library.network.a1;

import android.util.Base64;

import org.json.JSONObject;

import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.util.Arrays;

import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

final class ApiJwe {
    static final String MEDIA_TYPE = "application/jose";
    private static final String CONTENT_ALGORITHM = "A256GCM";
    private static final int IV_BYTES = 12;
    private static final int TAG_BYTES = 16;
    private final KeyPair recipient;
    private final byte[] point;
    final String responseKey;

    ApiJwe() throws Exception {
        KeyPairGenerator generator = KeyPairGenerator.getInstance("EC");
        generator.initialize(new ECGenParameterSpec("secp256r1"));
        recipient = generator.generateKeyPair();
        point = DeviceSigningKey.point((ECPublicKey) recipient.getPublic());
        responseKey = DeviceSigningKey.base64Url(point);
    }

    byte[] encrypt(RequestKey key, JSONObject body, String host, String uri, long timestamp)
            throws Exception {
        JSONObject header = new JSONObject().put("alg", "dir").put("enc", CONTENT_ALGORITHM)
                .put("kid", key.id);
        String protectedHeader = DeviceSigningKey.base64Url(utf8(header.toString()));
        byte[] iv = DeviceSigningKey.randomBytes(IV_BYTES);
        JSONObject payload = new JSONObject()
                .put("body", body)
                .put("method", "POST")
                .put("host", host)
                .put("uri", uri)
                .put("timestamp", timestamp)
                .put("nonce", DeviceSigningKey.base64Url(DeviceSigningKey.randomBytes(16)))
                .put("response_key", responseKey);
        byte[] sealed = cipher(Cipher.ENCRYPT_MODE, key.bytes, iv, protectedHeader)
                .doFinal(utf8(payload.toString()));
        int tagStart = sealed.length - TAG_BYTES;
        String compact = protectedHeader + ".." + DeviceSigningKey.base64Url(iv) + "."
                + DeviceSigningKey.base64Url(Arrays.copyOf(sealed, tagStart)) + "."
                + DeviceSigningKey.base64Url(Arrays.copyOfRange(sealed, tagStart, sealed.length));
        return utf8(compact);
    }

    byte[] decrypt(String compact) throws Exception {
        String[] parts = compact.split("\\.", -1);
        if (parts.length != 5 || !parts[1].isEmpty() || parts[3].isEmpty()) {
            throw new IOException("Invalid a1api response envelope");
        }
        JSONObject header = new JSONObject(new String(decode(parts[0]), StandardCharsets.UTF_8));
        if (header.length() != 4 || !"ECDH-ES".equals(header.getString("alg"))
                || !CONTENT_ALGORITHM.equals(header.getString("enc"))) {
            throw new IOException("Unsupported a1api response encryption");
        }
        byte[] fingerprint = DeviceSigningKey.sha256(point);
        if (!MessageDigest.isEqual(fingerprint, decode(header.getString("apv")))) {
            throw new IOException("a1api response key mismatch");
        }

        JSONObject epk = header.getJSONObject("epk");
        if (epk.length() != 4 || !"EC".equals(epk.getString("kty"))
                || !"P-256".equals(epk.getString("crv"))) {
            throw new IOException("Invalid a1api sender key");
        }
        ECPoint senderPoint = new ECPoint(new BigInteger(1, decode(epk.getString("x"), 32)),
                new BigInteger(1, decode(epk.getString("y"), 32)));
        ECPublicKey recipientKey = (ECPublicKey) recipient.getPublic();
        PublicKey sender = KeyFactory.getInstance("EC")
                .generatePublic(new ECPublicKeySpec(senderPoint, recipientKey.getParams()));
        KeyAgreement agreement = KeyAgreement.getInstance("ECDH");
        agreement.init(recipient.getPrivate());
        agreement.doPhase(sender, true);
        byte[] secret = agreement.generateSecret();
        if (secret.length != 32) throw new IOException("Invalid a1api shared secret");

        byte[] algorithm = utf8(CONTENT_ALGORITHM);
        ByteBuffer input = ByteBuffer.allocate(20 + secret.length + algorithm.length + fingerprint.length);
        input.putInt(1).put(secret).putInt(algorithm.length).put(algorithm)
                .putInt(0).putInt(fingerprint.length).put(fingerprint).putInt(256);
        byte[] contentKey = DeviceSigningKey.sha256(input.array());

        byte[] ciphertext = decode(parts[3]);
        byte[] tag = decode(parts[4], TAG_BYTES);
        byte[] sealed = Arrays.copyOf(ciphertext, ciphertext.length + TAG_BYTES);
        System.arraycopy(tag, 0, sealed, ciphertext.length, TAG_BYTES);
        return cipher(Cipher.DECRYPT_MODE, contentKey, decode(parts[2], IV_BYTES), parts[0])
                .doFinal(sealed);
    }

    private static Cipher cipher(int mode, byte[] key, byte[] iv, String protectedHeader)
            throws Exception {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(mode, new SecretKeySpec(key, "AES"), new GCMParameterSpec(128, iv));
        cipher.updateAAD(utf8(protectedHeader));
        return cipher;
    }

    private static byte[] utf8(String value) {
        return value.getBytes(StandardCharsets.UTF_8);
    }

    private static byte[] decode(String value) throws IOException {
        byte[] bytes = Base64.decode(value, Base64.URL_SAFE | Base64.NO_WRAP | Base64.NO_PADDING);
        if (!value.equals(DeviceSigningKey.base64Url(bytes))) {
            throw new IOException("Invalid a1api Base64URL");
        }
        return bytes;
    }

    private static byte[] decode(String value, int length) throws IOException {
        byte[] bytes = decode(value);
        if (bytes.length != length) throw new IOException("Invalid a1api field length");
        return bytes;
    }

    static final class RequestKey {
        final String id;
        final byte[] bytes;
        final long expiresAt;

        RequestKey(JSONObject parameters) throws Exception {
            id = parameters.getString("kid");
            if (!id.matches("[a-f0-9]{32}")) throw new IOException("Invalid a1api request key ID");
            bytes = decode(parameters.getString("symmetric_key"), 32);
            expiresAt = parameters.getLong("expires_at");
        }
    }
}

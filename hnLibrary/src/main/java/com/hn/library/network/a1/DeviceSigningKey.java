package com.hn.library.network.a1;

import android.content.Context;
import android.os.Build;
import android.security.KeyPairGeneratorSpec;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyProperties;
import android.util.Base64;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.util.Calendar;
import javax.security.auth.x500.X500Principal;

final class DeviceSigningKey {
    private static final String ALIAS = "a1api.device-signing.p256";
    private static final SecureRandom RANDOM = new SecureRandom();

    private DeviceSigningKey() {
    }

    @SuppressWarnings("deprecation")
    static synchronized KeyStore.PrivateKeyEntry load(Context context) throws Exception {
        KeyStore store = KeyStore.getInstance("AndroidKeyStore");
        store.load(null);
        if (!store.containsAlias(ALIAS)) {
            KeyPairGenerator generator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
            if (Build.VERSION.SDK_INT >= 23) {
                generator.initialize(new KeyGenParameterSpec.Builder(ALIAS, KeyProperties.PURPOSE_SIGN)
                        .setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1"))
                        .setDigests(KeyProperties.DIGEST_SHA256)
                        .build());
            } else {
                Calendar start = Calendar.getInstance();
                Calendar end = (Calendar) start.clone();
                end.add(Calendar.YEAR, 25);
                generator.initialize(new KeyPairGeneratorSpec.Builder(context)
                        .setAlias(ALIAS).setKeyType("EC").setKeySize(256)
                        .setSubject(new X500Principal("CN=a1api"))
                        .setSerialNumber(BigInteger.ONE)
                        .setStartDate(start.getTime()).setEndDate(end.getTime())
                        .build());
            }
            generator.generateKeyPair();
        }
        return (KeyStore.PrivateKeyEntry) store.getEntry(ALIAS, null);
    }

    static byte[] point(ECPublicKey key) throws GeneralSecurityException {
        byte[] point = new byte[65];
        point[0] = 4;
        putCoordinate(key.getW().getAffineX(), point, 1);
        putCoordinate(key.getW().getAffineY(), point, 33);
        return point;
    }

    private static void putCoordinate(BigInteger coordinate, byte[] output, int offset)
            throws GeneralSecurityException {
        if (coordinate.signum() < 0 || coordinate.bitLength() > 256) {
            throw new GeneralSecurityException("Invalid P-256 coordinate");
        }
        byte[] bytes = coordinate.toByteArray();
        int length = Math.min(bytes.length, 32);
        System.arraycopy(bytes, bytes.length - length, output, offset + 32 - length, length);
    }

    static String sign(KeyStore.PrivateKeyEntry entry, String payload) throws GeneralSecurityException {
        Signature signature = Signature.getInstance("SHA256withECDSA");
        signature.initSign(entry.getPrivateKey());
        signature.update(payload.getBytes(StandardCharsets.UTF_8));
        return base64Url(signature.sign());
    }

    static String base64Url(byte[] bytes) {
        return Base64.encodeToString(bytes, Base64.URL_SAFE | Base64.NO_WRAP | Base64.NO_PADDING);
    }

    static byte[] randomBytes(int length) {
        byte[] bytes = new byte[length];
        RANDOM.nextBytes(bytes);
        return bytes;
    }

    static byte[] sha256(byte[] bytes) throws GeneralSecurityException {
        return MessageDigest.getInstance("SHA-256").digest(bytes);
    }

    static String hex(byte[] bytes) {
        char[] digits = "0123456789abcdef".toCharArray();
        char[] result = new char[bytes.length * 2];
        for (int i = 0; i < bytes.length; i++) {
            int value = bytes[i] & 0xff;
            result[i * 2] = digits[value >>> 4];
            result[i * 2 + 1] = digits[value & 0x0f];
        }
        return new String(result);
    }
}

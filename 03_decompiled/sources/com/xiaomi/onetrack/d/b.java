package com.xiaomi.onetrack.d;

import android.annotation.TargetApi;
import android.content.Context;
import android.security.KeyPairGeneratorSpec;
import android.util.Base64;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;
import java.lang.reflect.Constructor;
import java.math.BigInteger;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.util.GregorianCalendar;
import javax.crypto.Cipher;
import javax.security.auth.x500.X500Principal;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {
    private static final String b = s.d(new byte[]{115, 10, 80, 70, 12, 90, 5, 46, 87, 73, 100, Ascii.DC2, 93, Ascii.SYN, 81}, "2d44c3");
    private static final String c = s.d(new byte[]{34, 87, 93, 70, 91, 94, 5, 46, 87, 73, 100, Ascii.DC2, 12, 75, 92}, "c99447");
    private static final String d = s.d(new byte[]{101, 55, 32, Ascii.GS, 39, 38, 35, 74, 98, 123, 116, 53, 6, 52, 0, 86, 6, 12, 15, 2}, "7da2be");
    private static final String e = s.d(new byte[]{48, 48, 37, 108, 126, 124, 56}, "bcd359");

    /* renamed from: a, reason: collision with root package name */
    public static final String f11953a = b();

    public static synchronized String a(Context context, String str) {
        synchronized (b.class) {
            Cipher cipher = Cipher.getInstance(d);
            KeyStore keyStore = KeyStore.getInstance(b);
            keyStore.load(null);
            a(context, keyStore);
            Certificate certificate = keyStore.getCertificate(e);
            if (certificate == null) {
                return null;
            }
            cipher.init(1, certificate.getPublicKey());
            return Base64.encodeToString(cipher.doFinal(str.getBytes(s.d(new byte[]{49, 53, 119, 26, 12}, "da174a"))), 0);
        }
    }

    private static String b() {
        try {
            return new String(new byte[]{104, 42, 89, 51, 49, 93, 99, 33, SignedBytes.MAX_POWER_OF_TWO, 53, 78, 115, 95, 106, 80, 115, 118, 101, 106, 33, SignedBytes.MAX_POWER_OF_TWO, 51, 91, 40, 42, 119, 40, 33, 108}, s.d(new byte[]{52, 55, 36, 75, 89}, "acbfaf"));
        } catch (Exception e2) {
            p.b(b, e2.getMessage());
            return "";
        }
    }

    private static void a() {
        Class<?> cls = Class.forName(s.d(new byte[]{80, 95, 80, 69, 95, 11, 5, 75, 65, 85, 84, 19, 67, 88, SignedBytes.MAX_POWER_OF_TWO, 78, Ascii.RS, 9, 4, Ascii.FS, 65, 68, 88, Ascii.DC4, 84, Ascii.US, Byte.MAX_VALUE, 82, 73, 37, 4, 11, 98, 81, 69, 7, 92, 84, SignedBytes.MAX_POWER_OF_TWO, 82, 66, 49, 17, 0, 81, Ascii.DC4, 117, 19, 88, 93, 80, 82, 66}, "11470b"));
        Constructor<?> constructor = cls.getConstructor(String.class, Integer.TYPE);
        Class<?> cls2 = Class.forName(s.d(new byte[]{0, 87, 2, 75, 93, 12, 5, 75, 65, 85, 84, 19, 19, 80, Ascii.DC2, SignedBytes.MAX_POWER_OF_TWO, Ascii.FS, 14, 4, Ascii.FS, 65, 68, 88, Ascii.DC4, 4, Ascii.ETB, 45, 92, 75, 53, 19, 10, 66, 85, 69, Ascii.DC2, 8, 92, Ascii.NAK}, "a9f92e"));
        Object newInstance = constructor.newInstance(e, Integer.valueOf(cls2.getDeclaredField(s.d(new byte[]{105, 96, 54, 105, Byte.MAX_VALUE, 103, 36, 58, 119, 126, 116, 52, 96, 101, 48}, "95d904")).getInt(null) | cls2.getDeclaredField(s.d(new byte[]{50, 103, 102, 100, Byte.MAX_VALUE, 48, 36, 58, 118, 117, 116, 52, 59, 98, 96}, "b2440c")).getInt(null)));
        cls.getMethod(s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 82, 71, 38, 89, 80, 4, Ascii.SYN, 70, 67}, "373b07"), String[].class).invoke(newInstance, new String[]{(String) cls2.getDeclaredField(s.d(new byte[]{119, 40, 33, 36, 99, 53, 62, 54, 122, 113, 5, 83, 5}, "3afa0a")).get(null), (String) cls2.getDeclaredField(s.d(new byte[]{32, 40, 33, 39, 48, 50, 62, 54, 122, 113, 2, 87, 86}, "dafbcf")).get(null)});
        cls.getMethod(s.d(new byte[]{66, 85, 71, 39, 11, 90, 19, Ascii.FS, 66, 68, 94, 9, 95, 96, 82, 6, 1, 80, 15, 2, 65}, "103be9"), String[].class).invoke(newInstance, new String[]{(String) cls2.getDeclaredField(s.d(new byte[]{112, 43, 123, 48, 110, 103, 53, 44, 125, 126, 104, 54, 116, 33, 124, 43, 121, 112, 62, 55, 97, 113, 104, 54, 126, 38, 107, 83}, "5e8b77")).get(null)});
        Object invoke = cls.getMethod(s.d(new byte[]{91, Ascii.ETB, 91, 84, 92}, "9b2888"), null).invoke(newInstance, null);
        Class<?> cls3 = Class.forName(s.d(new byte[]{93, 84, 78, 81, Ascii.GS, 71, 4, 6, 71, 66, 94, Ascii.DC2, 78, Ascii.ESC, 115, 85, 74, 100, 0, 12, SignedBytes.MAX_POWER_OF_TWO, 119, 82, 8, 82, 71, 89, 68, 92, 70}, "758034"));
        KeyPairGenerator keyPairGenerator = (KeyPairGenerator) cls3.getMethod(s.d(new byte[]{84, 86, 77, 42, 91, Ascii.NAK, Ascii.NAK, 4, 92, 83, 82}, "339c5f"), String.class, String.class).invoke(null, s.d(new byte[]{103, 98, 39}, "51f76f"), b);
        cls3.getMethod(s.d(new byte[]{8, 88, 89, 68, 10, 89, 13, 12, 72, 85}, "a600c8"), AlgorithmParameterSpec.class).invoke(keyPairGenerator, invoke);
        keyPairGenerator.generateKeyPair();
    }

    public static synchronized String b(Context context, String str) {
        String str2;
        synchronized (b.class) {
            Cipher cipher = Cipher.getInstance(d);
            KeyStore keyStore = KeyStore.getInstance(b);
            keyStore.load(null);
            a(context, keyStore);
            cipher.init(2, (PrivateKey) keyStore.getKey(e, null));
            str2 = new String(cipher.doFinal(Base64.decode(str, 0)), s.d(new byte[]{51, 102, 119, 76, 9}, "f21a12"));
        }
        return str2;
    }

    @TargetApi(18)
    private static void a(Context context) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
        gregorianCalendar2.add(1, 1);
        KeyPairGeneratorSpec build = new KeyPairGeneratorSpec.Builder(context).setAlias(e).setSubject(new X500Principal(s.d(new byte[]{118, 119, 92, 96, 100, 120, 62, 46, 119, 105}, "59a279"))).setSerialNumber(BigInteger.valueOf(1337L)).setStartDate(gregorianCalendar.getTime()).setEndDate(gregorianCalendar2.getTime()).build();
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(s.d(new byte[]{97, 102, 39}, "35f088"), b);
        keyPairGenerator.initialize(build);
        keyPairGenerator.generateKeyPair();
    }

    private static void a(Context context, KeyStore keyStore) {
        try {
            if (keyStore.containsAlias(e)) {
                return;
            }
            a();
        } catch (Throwable th) {
            p.b(b, s.d(new byte[]{0, 68, 7, 0, Ascii.NAK, 87, 42, 0, 75, 16, 82}, "c6baa2"), th);
        }
    }
}

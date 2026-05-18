package com.geetest.gtc4;

import android.content.Context;
import android.content.Intent;
import android.content.pm.Signature;
import android.os.Looper;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.cert.X509Certificate;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class Utils {
    public static String c(Context context) {
        return new w0(context.getPackageManager()).a();
    }

    public static String d(Context context) {
        AtomicReference atomicReference;
        CountDownLatch countDownLatch;
        String str;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            try {
                atomicReference = new AtomicReference();
                countDownLatch = new CountDownLatch(1);
                b7 b7Var = new b7(atomicReference, countDownLatch);
                Intent intent = new Intent();
                intent.setAction("com.tencent.soter.soterserver.ISoterService");
                intent.setPackage("com.tencent.soter.soterserver");
                c7.a(context, intent, b7Var);
            } catch (Throwable unused) {
            }
            if (countDownLatch.await(1L, TimeUnit.SECONDS)) {
                str = (String) atomicReference.get();
                if (str != null || str.isEmpty()) {
                    return "";
                }
                int indexOf = str.indexOf(10);
                return indexOf == -1 ? str : str.substring(0, indexOf);
            }
        }
        str = "";
        if (str != null) {
        }
        return "";
    }

    public static String getCert() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (keyStore.containsAlias("no506b3822wb")) {
                keyStore.deleteEntry("no506b3822wb");
            }
            KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder("no506b3822wb", 12);
            byte[] bArr = new byte[8];
            new Random().nextBytes(bArr);
            builder.setAttestationChallenge(bArr);
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
            keyPairGenerator.initialize(builder.build());
            keyPairGenerator.generateKeyPair();
            return Base64.encodeToString(((X509Certificate) keyStore.getCertificateChain("no506b3822wb")[0]).getExtensionValue("1.3.6.1.4.1.11129.2.1.17"), 2);
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String getSignature(Context context) {
        try {
            Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
            if (signatureArr == null || signatureArr.length <= 0) {
                return "";
            }
            byte[] digest = MessageDigest.getInstance("SHA1").digest(signatureArr[0].toByteArray());
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
            }
            return sb.toString();
        } catch (Throwable unused) {
            return "";
        }
    }
}

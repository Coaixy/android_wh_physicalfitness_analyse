package com.meizu.cloud.pushsdk.e;

import android.text.TextUtils;
import java.nio.charset.Charset;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final Charset f6498a = Charset.forName("UTF-8");

    private static byte[] a(String str) {
        return a.a(str);
    }

    private static RSAPublicKey b(String str) {
        StringBuilder sb;
        String str2;
        try {
            return (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(a(str)));
        } catch (NoSuchAlgorithmException e) {
            e = e;
            sb = new StringBuilder();
            str2 = "loadPublicKey NoSuchAlgorithmException ";
            sb.append(str2);
            sb.append(e.getMessage());
            com.meizu.cloud.pushsdk.f.a.b("RSAUtils", sb.toString());
            return null;
        } catch (InvalidKeySpecException e2) {
            e = e2;
            sb = new StringBuilder();
            str2 = "loadPublicKey InvalidKeySpecException ";
            sb.append(str2);
            sb.append(e.getMessage());
            com.meizu.cloud.pushsdk.f.a.b("RSAUtils", sb.toString());
            return null;
        }
    }

    public static String a(String str, String str2) {
        if (str != null) {
            try {
                if (!TextUtils.isEmpty(str2)) {
                    return new String(a(b(str), a(str2)), f6498a);
                }
            } catch (Exception e) {
                com.meizu.cloud.pushsdk.f.a.b("RSAUtils", "decrypt " + e.getMessage());
            }
        }
        return null;
    }

    private static byte[] a(PublicKey publicKey, byte[] bArr) {
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(2, publicKey);
        return cipher.doFinal(bArr);
    }
}

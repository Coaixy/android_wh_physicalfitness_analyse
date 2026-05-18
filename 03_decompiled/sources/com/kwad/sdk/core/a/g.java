package com.kwad.sdk.core.a;

import java.io.ByteArrayOutputStream;
import java.security.KeyFactory;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class g {
    private static byte[] a(byte[] bArr, Cipher cipher, int i) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                int length = bArr.length;
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    int i4 = length - i2;
                    if (i4 <= 0) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        return byteArray;
                    }
                    byte[] doFinal = cipher.doFinal(bArr, i2, Math.min(i4, i));
                    byteArrayOutputStream.write(doFinal, 0, doFinal.length);
                    i3++;
                    i2 = i3 * i;
                }
            } finally {
            }
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
            return new byte[0];
        }
    }

    public static byte[] e(byte[] bArr, String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        RSAPublicKey eF = eF(str);
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
        cipher.init(1, eF);
        return a(bArr, cipher, (eF.getModulus().bitLength() / 8) - 66);
    }

    private static RSAPublicKey eF(String str) {
        return (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(c.LJ().decode(str)));
    }
}

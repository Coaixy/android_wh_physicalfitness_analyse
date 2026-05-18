package com.byazt.bv;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

@com.byazt.od.st(st = {0, 1, 478, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public static volatile ix ix = null;
    public static String l = "OutProcessEncryptUtils";
    public static String st = "MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBALo9WqslO45/EjPWz6YMAu8PBgzV9Ujk3TSQSgebYdNPLJ2u0Y69eSj5DRk7uVplC+WkdEJGznST4OXTRZyKI9ECAwEAAQ==";
    public k eb;
    public PublicKey k = null;

    private ix() {
    }

    private PublicKey ix(Context context) throws InvalidKeySpecException, NoSuchAlgorithmException {
        if (this.k == null) {
            this.k = l(context);
        }
        return this.k;
    }

    private k k(Context context) {
        k kVar = new k();
        kVar.st = l.st();
        kVar.ix = l.st();
        String str = kVar.st + "#" + kVar.ix;
        for (int i = 2; i >= 0; i--) {
            byte[] st2 = st(context, str);
            if (st2 != null && st2.length > 0) {
                kVar.l = Base64.encodeToString(st2, 2);
            }
            if (!TextUtils.isEmpty(kVar.l)) {
                break;
            }
        }
        return kVar;
    }

    private PublicKey l(Context context) throws InvalidKeySpecException, NoSuchAlgorithmException {
        return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(st, 2)));
    }

    public static ix st() {
        if (ix == null) {
            synchronized (ix.class) {
                try {
                    if (ix == null) {
                        ix = new ix();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    private byte[] st(PublicKey publicKey, byte[] bArr) throws InvalidKeyException, NoSuchPaddingException, NoSuchAlgorithmException, IllegalBlockSizeException, BadPaddingException {
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(1, publicKey);
        return cipher.doFinal(bArr);
    }

    public k st(Context context) {
        k k;
        k kVar = this.eb;
        if (kVar != null) {
            return kVar;
        }
        synchronized (this) {
            k = k(context);
            this.eb = k;
        }
        return k;
    }

    private byte[] st(Context context, String str) {
        try {
            return st(ix(context), str.getBytes());
        } catch (Exception unused) {
            return null;
        }
    }
}

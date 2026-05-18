package com.getui.gtc.i.a;

import com.getui.gtc.base.crypt.CryptTools;
import javax.crypto.spec.IvParameterSpec;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class b {
    public static byte[] a(byte[] bArr, String str) {
        return a(bArr, str.getBytes());
    }

    private static byte[] a(byte[] bArr, byte[] bArr2) {
        int length = bArr2.length;
        if (length > 0 && length <= 256) {
            int i = 0;
            for (byte b : bArr2) {
                if ((b & 255) != 14 || (i = i + 1) <= 3) {
                }
            }
            if (bArr.length <= 0) {
                throw new IllegalArgumentException("data is fail!");
            }
            try {
                return CryptTools.encrypt("RC4", CryptTools.wrapperKey("RC4", bArr2), (IvParameterSpec) null, bArr);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        throw new IllegalArgumentException("key is fail!");
    }
}

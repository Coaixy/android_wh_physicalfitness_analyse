package ijiami_1011.s.s;

import java.io.UnsupportedEncodingException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class s {
    public static String d(byte[] bArr, String str) {
        String str2 = str + "ae207f";
        int length = bArr.length;
        int length2 = str2.length();
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) (bArr[i] ^ str2.charAt(i % length2));
        }
        try {
            return new String(bArr, com.igexin.push.g.s.b).intern();
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static byte[] e(String str, String str2) {
        byte[] bArr;
        try {
            bArr = str.getBytes(com.igexin.push.g.s.b);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            bArr = null;
        }
        int length = bArr.length;
        int length2 = str2.length();
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) (bArr[i] ^ str2.charAt(i % length2));
        }
        return bArr;
    }
}

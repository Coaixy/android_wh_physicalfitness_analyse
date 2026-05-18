package com.netease.NetSecKit.interfacejni;

import android.content.Context;
import com.netease.NetSecKit.a.a.b;
import com.netease.NetSecKit.a.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SecurityStore {

    /* renamed from: a, reason: collision with root package name */
    c f7096a;
    b b;

    public SecurityStore(Context context) {
        this.f7096a = null;
        this.b = null;
        c a2 = c.a(context);
        this.f7096a = a2;
        if (a2 != null) {
            this.b = a2.b();
        }
    }

    private int a(String str, byte[] bArr) {
        int a2;
        synchronized (SecruityInfo.class) {
            a2 = this.b.a(str, bArr);
        }
        return a2;
    }

    private static byte[] b(String str) {
        if (str == null) {
            return null;
        }
        return str.getBytes();
    }

    public byte[] getByteArray(String str) {
        if (str.isEmpty()) {
            return null;
        }
        return a(str + a("XZiÿPbJ", "\u00078\u001c\u00996"));
    }

    public String getString(String str) {
        return a(a(str));
    }

    public int putByteArray(String str, byte[] bArr) {
        if (str.isEmpty() || bArr.length <= 0) {
            return 3;
        }
        return a(str + a("XZiÿPbJ", "\u00078\u001c\u00996"), bArr);
    }

    public int putString(String str, String str2) {
        int a2;
        byte[] b = b(str2);
        synchronized (SecruityInfo.class) {
            a2 = this.b.a(str, b);
        }
        return a2;
    }

    public int removeByteArray(String str) {
        if (str.isEmpty()) {
            return 3;
        }
        return removeString(str + a("XZiÿPbJ", "\u00078\u001c\u00996"));
    }

    public int removeString(String str) {
        int d;
        synchronized (SecruityInfo.class) {
            d = this.b.d(str);
        }
        return d;
    }

    public int updateByteArray(String str, byte[] bArr) {
        if (str.isEmpty() || bArr.length <= 0) {
            return 3;
        }
        int removeString = removeString(str + a("XZiÿPbJ", "\u00078\u001c\u00996"));
        if (removeString != 0) {
            return removeString;
        }
        return putByteArray(str + a("XZiÿPbJ", "\u00078\u001c\u00996"), bArr);
    }

    public int updateString(String str, String str2) {
        int d;
        if (str.isEmpty() || str2.isEmpty()) {
            return 3;
        }
        synchronized (SecruityInfo.class) {
            d = this.b.d(str);
        }
        if (d == 0) {
            byte[] b = b(str2);
            synchronized (SecruityInfo.class) {
                d = this.b.a(str, b);
            }
        }
        return d;
    }

    private String a(String str, String str2) {
        char[] charArray = str2.toCharArray();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < str.length(); i++) {
            stringBuffer.append((char) (str.charAt(i) ^ charArray[i % charArray.length]));
        }
        return stringBuffer.toString();
    }

    private static String a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return new String(bArr);
    }

    private byte[] a(String str) {
        byte[] c;
        synchronized (SecruityInfo.class) {
            c = this.b.c(str);
        }
        return c;
    }
}

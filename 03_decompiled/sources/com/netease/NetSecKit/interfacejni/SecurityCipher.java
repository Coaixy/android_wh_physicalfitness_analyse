package com.netease.NetSecKit.interfacejni;

import android.content.Context;
import android.util.Base64;
import com.netease.NetSecKit.a.a.b;
import com.netease.NetSecKit.a.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SecurityCipher {

    /* renamed from: a, reason: collision with root package name */
    c f7094a;
    b b;

    public SecurityCipher(Context context) {
        this.f7094a = null;
        this.b = null;
        c a2 = c.a(context);
        this.f7094a = a2;
        if (a2 != null) {
            this.b = a2.b();
        }
    }

    public static byte[] decode(String str) {
        return Base64.decode(str.getBytes(), 0);
    }

    public static String encode(byte[] bArr) {
        return new String(Base64.encode(bArr, 0));
    }

    public byte[] getWBDecryptBuffer(String str) {
        return decode(getWBDecryptString(str));
    }

    public String getWBDecryptString(String str) {
        String f;
        synchronized (SecruityInfo.class) {
            f = this.b.f(str);
        }
        return f;
    }

    public String getWBEncryptBuffer(byte[] bArr) {
        return getWBEncryptString(encode(bArr));
    }

    public String getWBEncryptString(String str) {
        String e;
        synchronized (SecruityInfo.class) {
            e = this.b.e(str);
        }
        return e;
    }
}

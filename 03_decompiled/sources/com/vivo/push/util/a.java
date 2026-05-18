package com.vivo.push.util;

import android.content.Context;
import android.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {
    private static volatile a c;

    /* renamed from: a, reason: collision with root package name */
    private byte[] f11710a;
    private byte[] b;

    private a(Context context) {
        ad.c().a(ContextDelegate.getContext(context));
    }

    public static synchronized a a(Context context) {
        a aVar;
        synchronized (a.class) {
            try {
                if (c == null) {
                    synchronized (a.class) {
                        try {
                            if (c == null) {
                                c = new a(context.getApplicationContext());
                            }
                        } finally {
                        }
                    }
                }
                aVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    private synchronized byte[] b() {
        byte[] bArr = this.b;
        if (bArr != null && bArr.length > 0) {
            return bArr;
        }
        byte[] e = ad.c().e();
        this.b = e;
        return e;
    }

    public final String a(String str) {
        String a2 = j.a(a());
        String a3 = j.a(b());
        byte[] decode = Base64.decode(str, 2);
        SecretKeySpec secretKeySpec = new SecretKeySpec(a3.getBytes(com.igexin.push.g.s.b), "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(a2.getBytes(com.igexin.push.g.s.b)));
        return new String(cipher.doFinal(decode), com.igexin.push.g.s.b);
    }

    private synchronized byte[] a() {
        try {
            byte[] bArr = this.f11710a;
            if (bArr != null) {
                if (bArr.length <= 0) {
                }
            }
            this.f11710a = ad.c().d();
        } catch (Throwable th) {
            throw th;
        }
        return this.f11710a;
    }
}

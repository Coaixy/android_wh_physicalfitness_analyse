package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class pj {

    /* renamed from: a, reason: collision with root package name */
    private Context f3092a;
    private String b;
    private String c;
    private String d;
    private String e;

    public pj(Context context, String str, String str2, String str3) throws me {
        if (TextUtils.isEmpty(str3) || str3.length() > 256) {
            throw new me("无效的参数 - IllegalArgumentException");
        }
        this.f3092a = context.getApplicationContext();
        this.c = str;
        this.d = str2;
        this.b = str3;
    }

    private byte[] b(String str) {
        byte[] a2;
        if (!TextUtils.isEmpty(str) && (a2 = ms.a(this.e)) != null) {
            return ms.a(a2.length);
        }
        return new byte[]{0, 0};
    }

    public final void a(String str) throws me {
        if (TextUtils.isEmpty(str) || str.length() > 65536) {
            throw new me("无效的参数 - IllegalArgumentException");
        }
        this.e = str;
    }

    private static byte[] a(int i) {
        return new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    public final byte[] a() {
        int i = 0;
        byte[] bArr = new byte[0];
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    ms.a(byteArrayOutputStream2, this.c);
                    ms.a(byteArrayOutputStream2, this.d);
                    ms.a(byteArrayOutputStream2, this.b);
                    ms.a(byteArrayOutputStream2, String.valueOf(mj.j(this.f3092a)));
                    try {
                        i = (int) (System.currentTimeMillis() / 1000);
                    } catch (Throwable unused) {
                    }
                    byteArrayOutputStream2.write(a(i));
                    byteArrayOutputStream2.write(b(this.e));
                    byteArrayOutputStream2.write(ms.a(this.e));
                    bArr = byteArrayOutputStream2.toByteArray();
                    byteArrayOutputStream2.close();
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        nv.c(th, "se", "tds");
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        return bArr;
                    } catch (Throwable th2) {
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th5.printStackTrace();
        }
        return bArr;
    }
}

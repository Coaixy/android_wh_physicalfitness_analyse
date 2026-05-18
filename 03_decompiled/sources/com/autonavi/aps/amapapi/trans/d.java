package com.autonavi.aps.amapapi.trans;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.mr;
import com.amap.api.col.p0003nsl.ou;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class d extends ou {
    Map<String, String> d;
    String e;
    String f;
    byte[] g;
    byte[] h;
    boolean i;
    String j;
    Map<String, String> k;
    boolean p;
    private String q;

    public d(Context context, mr mrVar) {
        super(context, mrVar);
        this.d = null;
        this.q = "";
        this.e = "";
        this.f = "";
        this.g = null;
        this.h = null;
        this.i = false;
        this.j = null;
        this.k = null;
        this.p = false;
    }

    public final void a(Map<String, String> map) {
        this.k = map;
    }

    public final void b(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            if (bArr != null) {
                try {
                    byteArrayOutputStream2.write(ou.a(bArr));
                    byteArrayOutputStream2.write(bArr);
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        th.printStackTrace();
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                                return;
                            } catch (IOException e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        return;
                    } catch (Throwable th2) {
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        throw th2;
                    }
                }
            }
            this.h = byteArrayOutputStream2.toByteArray();
            try {
                byteArrayOutputStream2.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void c(byte[] bArr) {
        this.g = bArr;
    }

    @Override // com.amap.api.col.p0003nsl.ou
    public final byte[] d() {
        return this.g;
    }

    @Override // com.amap.api.col.p0003nsl.ou
    public final boolean f() {
        return this.i;
    }

    @Override // com.amap.api.col.p0003nsl.ou
    public final String g() {
        return this.j;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getIPDNSName() {
        return this.q;
    }

    @Override // com.amap.api.col.p0003nsl.mm, com.amap.api.col.p0003nsl.pa
    public final String getIPV6URL() {
        return this.f;
    }

    @Override // com.amap.api.col.p0003nsl.ou, com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getParams() {
        return this.k;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getRequestHead() {
        return this.d;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getSDKName() {
        return "loc";
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        return this.e;
    }

    @Override // com.amap.api.col.p0003nsl.ou
    public final boolean h() {
        return this.p;
    }

    public final void a(String str) {
        this.j = str;
    }

    public final void c(String str) {
        this.f = str;
    }

    public final void d(String str) {
        if (TextUtils.isEmpty(str)) {
            this.q = "";
        } else {
            this.q = str;
        }
    }

    public final void a(boolean z) {
        this.i = z;
    }

    @Override // com.amap.api.col.p0003nsl.ou
    public final byte[] c() {
        return this.h;
    }

    public final void b(String str) {
        this.e = str;
    }

    public final void b(Map<String, String> map) {
        this.d = map;
    }

    public final void b(boolean z) {
        this.p = z;
    }
}

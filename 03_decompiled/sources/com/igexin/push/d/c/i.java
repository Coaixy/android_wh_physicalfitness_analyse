package com.igexin.push.d.c;

import com.google.common.base.Ascii;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class i extends c {

    /* renamed from: a, reason: collision with root package name */
    public static final int f6251a = 4;
    public long b;
    public byte c;
    public int d;
    public String e;
    public short f = (short) com.igexin.push.config.d.e;
    public List<j> g;

    public i() {
        this.m = 4;
        this.n = Ascii.DC4;
    }

    private static String a(byte[] bArr, int i, int i2) {
        try {
            return new String(bArr, i, i2, "UTF-8");
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.igexin.push.d.c.c
    public final byte[] b() {
        int i;
        int i2;
        List<j> list = this.g;
        byte[] bArr = null;
        if (list != null && list.size() > 0) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Iterator<j> it = this.g.iterator();
            while (it.hasNext()) {
                try {
                    byteArrayOutputStream.write(it.next().b());
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException e) {
                    com.igexin.c.a.c.a.a(e);
                }
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException e2) {
                com.igexin.c.a.c.a.a(e2);
            }
        }
        if (bArr != null) {
            i2 = bArr.length;
            i = i2 + 1;
        } else {
            i = 1;
            i2 = 0;
        }
        byte[] bArr2 = new byte[i + 12 + this.e.getBytes().length + 3];
        com.igexin.c.a.b.g.a(this.b, bArr2, 0);
        com.igexin.c.a.b.g.a(((this.c & 255) << 24) | this.d, bArr2, 8);
        bArr2[12] = (byte) i2;
        int a2 = i2 > 0 ? 13 + com.igexin.c.a.b.g.a(bArr, bArr2, 13, i2) : 13;
        byte[] bytes = this.e.getBytes();
        int i3 = a2 + 1;
        bArr2[a2] = (byte) bytes.length;
        System.arraycopy(bytes, 0, bArr2, i3, bytes.length);
        com.igexin.c.a.b.g.b(this.f, bArr2, i3 + bytes.length);
        return bArr2;
    }

    @Override // com.igexin.push.d.c.c
    public final void a(byte[] bArr) {
        this.b = com.igexin.c.a.b.g.d(bArr, 0);
        this.c = bArr[8];
        this.d = com.igexin.c.a.b.g.c(bArr, 9);
        int i = 13;
        if (bArr.length > 13) {
            int i2 = bArr[13] & 255;
            i = 14;
            if (i2 > 0) {
                this.g = new ArrayList();
                int i3 = i2 + 14;
                while (i < i3) {
                    j jVar = new j();
                    this.g.add(jVar);
                    int i4 = i + 1;
                    int i5 = bArr[i] & 255;
                    int i6 = i + 2;
                    int i7 = bArr[i4] & 255;
                    jVar.f6252a = (byte) i5;
                    if ((i5 == 1 || i5 == 4) && i7 > 0) {
                        try {
                            jVar.b = new String(bArr, i6, i7, "UTF-8");
                        } catch (Exception e) {
                            com.igexin.c.a.c.a.a(e);
                        }
                    }
                    i = i6 + i7;
                }
            }
        }
        if (bArr.length > i) {
            this.e = a(bArr, i + 1, bArr[i] & 255);
        }
    }
}

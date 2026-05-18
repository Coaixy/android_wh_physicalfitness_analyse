package com.geetest.gtc4;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class c1 implements c {

    /* renamed from: a, reason: collision with root package name */
    public final c0 f4437a;
    public t1 b;

    public c1(c0 c0Var) {
        this.f4437a = c0Var;
    }

    @Override // com.geetest.gtc4.c
    public final InputStream a() {
        t1 t1Var = new t1(this.f4437a);
        this.b = t1Var;
        return t1Var;
    }

    @Override // com.geetest.gtc4.i5
    public final w b() {
        t1 t1Var = new t1(this.f4437a);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int read = t1Var.read(bArr, 0, 4096);
            if (read < 0) {
                return new b1(byteArrayOutputStream.toByteArray(), t1Var.c);
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    @Override // com.geetest.gtc4.f
    public final w d() {
        try {
            t1 t1Var = new t1(this.f4437a);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            while (true) {
                int read = t1Var.read(bArr, 0, 4096);
                if (read < 0) {
                    return new b1(byteArrayOutputStream.toByteArray(), t1Var.c);
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } catch (IOException e) {
            throw new v("IOException converting stream to byte array: " + e.getMessage(), e);
        }
    }

    @Override // com.geetest.gtc4.c
    public final int e() {
        return this.b.c;
    }
}

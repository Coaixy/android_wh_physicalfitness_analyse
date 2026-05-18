package com.geetest.gtc4;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class f1 implements t {

    /* renamed from: a, reason: collision with root package name */
    public final c0 f4452a;

    public f1(c0 c0Var) {
        this.f4452a = c0Var;
    }

    @Override // com.geetest.gtc4.i5
    public final w b() {
        u1 u1Var = new u1(this.f4452a);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int read = u1Var.read(bArr, 0, 4096);
            if (read < 0) {
                return new e1(byteArrayOutputStream.toByteArray());
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    @Override // com.geetest.gtc4.t
    public final InputStream c() {
        return new u1(this.f4452a);
    }

    @Override // com.geetest.gtc4.f
    public final w d() {
        try {
            u1 u1Var = new u1(this.f4452a);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            while (true) {
                int read = u1Var.read(bArr, 0, 4096);
                if (read < 0) {
                    return new e1(byteArrayOutputStream.toByteArray());
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } catch (IOException e) {
            throw new v("IOException converting stream to byte array: " + e.getMessage(), e);
        }
    }
}

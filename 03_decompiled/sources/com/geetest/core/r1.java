package com.geetest.core;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class r1 extends InputStream {

    /* renamed from: a, reason: collision with root package name */
    public final w0 f4368a;
    public boolean b = true;
    public InputStream c;

    public r1(w0 w0Var) {
        this.f4368a = w0Var;
    }

    public final l0 a() throws IOException {
        u a2 = this.f4368a.a();
        if (a2 == null) {
            return null;
        }
        if (a2 instanceof l0) {
            return (l0) a2;
        }
        throw new IOException("unknown object encountered: " + a2.getClass());
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        l0 a2;
        int i3 = 0;
        if (this.c == null) {
            if (!this.b || (a2 = a()) == null) {
                return -1;
            }
            this.b = false;
            this.c = a2.c();
        }
        while (true) {
            int read = this.c.read(bArr, i + i3, i2 - i3);
            if (read >= 0) {
                i3 += read;
                if (i3 == i2) {
                    return i3;
                }
            } else {
                l0 a3 = a();
                if (a3 == null) {
                    this.c = null;
                    if (i3 < 1) {
                        return -1;
                    }
                    return i3;
                }
                this.c = a3.c();
            }
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        l0 a2;
        if (this.c == null) {
            if (!this.b || (a2 = a()) == null) {
                return -1;
            }
            this.b = false;
            this.c = a2.c();
        }
        while (true) {
            int read = this.c.read();
            if (read >= 0) {
                return read;
            }
            l0 a3 = a();
            if (a3 == null) {
                this.c = null;
                return -1;
            }
            this.c = a3.c();
        }
    }
}

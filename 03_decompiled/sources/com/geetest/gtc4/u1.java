package com.geetest.gtc4;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class u1 extends InputStream {

    /* renamed from: a, reason: collision with root package name */
    public final c0 f4525a;
    public boolean b = true;
    public InputStream c;

    public u1(c0 c0Var) {
        this.f4525a = c0Var;
    }

    public final t a() {
        c0 c0Var = this.f4525a;
        int read = c0Var.f4436a.read();
        f a2 = read < 0 ? null : c0Var.a(read);
        if (a2 == null) {
            return null;
        }
        if (a2 instanceof t) {
            return (t) a2;
        }
        throw new IOException("unknown object encountered: " + a2.getClass());
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        t a2;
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
                t a3 = a();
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
    public final int read() {
        t a2;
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
            t a3 = a();
            if (a3 == null) {
                this.c = null;
                return -1;
            }
            this.c = a3.c();
        }
    }
}

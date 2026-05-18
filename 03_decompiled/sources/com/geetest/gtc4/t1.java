package com.geetest.gtc4;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class t1 extends InputStream {

    /* renamed from: a, reason: collision with root package name */
    public final c0 f4520a;
    public boolean b = true;
    public int c = 0;
    public c d;
    public InputStream e;

    public t1(c0 c0Var) {
        this.f4520a = c0Var;
    }

    public final c a() {
        c0 c0Var = this.f4520a;
        int read = c0Var.f4436a.read();
        f a2 = read < 0 ? null : c0Var.a(read);
        if (a2 == null) {
            return null;
        }
        if (a2 instanceof c) {
            if (this.c == 0) {
                return (c) a2;
            }
            throw new IOException("only the last nested bitstring can have padding");
        }
        throw new IOException("unknown object encountered: " + a2.getClass());
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = 0;
        if (this.e == null) {
            if (!this.b) {
                return -1;
            }
            c a2 = a();
            this.d = a2;
            if (a2 == null) {
                return -1;
            }
            this.b = false;
            this.e = a2.a();
        }
        while (true) {
            int read = this.e.read(bArr, i + i3, i2 - i3);
            if (read >= 0) {
                i3 += read;
                if (i3 == i2) {
                    return i3;
                }
            } else {
                this.c = this.d.e();
                c a3 = a();
                this.d = a3;
                if (a3 == null) {
                    this.e = null;
                    if (i3 < 1) {
                        return -1;
                    }
                    return i3;
                }
                this.e = a3.a();
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.e == null) {
            if (!this.b) {
                return -1;
            }
            c a2 = a();
            this.d = a2;
            if (a2 == null) {
                return -1;
            }
            this.b = false;
            this.e = a2.a();
        }
        while (true) {
            int read = this.e.read();
            if (read >= 0) {
                return read;
            }
            this.c = this.d.e();
            c a3 = a();
            this.d = a3;
            if (a3 == null) {
                this.e = null;
                return -1;
            }
            this.e = a3.a();
        }
    }
}

package com.geetest.core;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class q1 extends InputStream {

    /* renamed from: a, reason: collision with root package name */
    public final w0 f4360a;
    public final boolean b;
    public boolean c = true;
    public int d = 0;
    public s e;
    public InputStream f;

    public q1(w0 w0Var, boolean z) {
        this.f4360a = w0Var;
        this.b = z;
    }

    public final s a() throws IOException {
        u a2 = this.f4360a.a();
        if (a2 == null) {
            if (!this.b || this.d == 0) {
                return null;
            }
            throw new IOException("expected octet-aligned bitstring, but found padBits: " + this.d);
        }
        if (a2 instanceof s) {
            if (this.d == 0) {
                return (s) a2;
            }
            throw new IOException("only the last nested bitstring can have padding");
        }
        throw new IOException("unknown object encountered: " + a2.getClass());
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        if (this.f == null) {
            if (!this.c) {
                return -1;
            }
            s a2 = a();
            this.e = a2;
            if (a2 == null) {
                return -1;
            }
            this.c = false;
            this.f = a2.a();
        }
        while (true) {
            int read = this.f.read(bArr, i + i3, i2 - i3);
            if (read >= 0) {
                i3 += read;
                if (i3 == i2) {
                    return i3;
                }
            } else {
                this.d = this.e.e();
                s a3 = a();
                this.e = a3;
                if (a3 == null) {
                    this.f = null;
                    if (i3 < 1) {
                        return -1;
                    }
                    return i3;
                }
                this.f = a3.a();
            }
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f == null) {
            if (!this.c) {
                return -1;
            }
            s a2 = a();
            this.e = a2;
            if (a2 == null) {
                return -1;
            }
            this.c = false;
            this.f = a2.a();
        }
        while (true) {
            int read = this.f.read();
            if (read >= 0) {
                return read;
            }
            this.d = this.e.e();
            s a3 = a();
            this.e = a3;
            if (a3 == null) {
                this.f = null;
                return -1;
            }
            this.f = a3.a();
        }
    }
}

package com.tianmu.e.r.p;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.io.OutputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class c extends OutputStream {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    private final OutputStream f10884a;
    private byte[] b;
    private com.tianmu.e.r.q.a0.b c;
    private int d;

    public c(@NonNull OutputStream outputStream, @NonNull com.tianmu.e.r.q.a0.b bVar) {
        this(outputStream, bVar, 65536);
    }

    private void a() {
        int i = this.d;
        if (i > 0) {
            this.f10884a.write(this.b, 0, i);
            this.d = 0;
        }
    }

    private void b() {
        if (this.d == this.b.length) {
            a();
        }
    }

    private void c() {
        byte[] bArr = this.b;
        if (bArr != null) {
            this.c.a((com.tianmu.e.r.q.a0.b) bArr);
            this.b = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            flush();
            c();
        } finally {
            this.f10884a.close();
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        a();
        this.f10884a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        byte[] bArr = this.b;
        int i2 = this.d;
        this.d = i2 + 1;
        bArr[i2] = (byte) i;
        b();
    }

    @VisibleForTesting
    public c(@NonNull OutputStream outputStream, com.tianmu.e.r.q.a0.b bVar, int i) {
        this.f10884a = outputStream;
        this.c = bVar;
        this.b = (byte[]) bVar.a(i, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr, int i, int i2) {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            int i6 = this.d;
            if (i6 == 0 && i4 >= this.b.length) {
                this.f10884a.write(bArr, i5, i4);
                return;
            }
            int min = Math.min(i4, this.b.length - i6);
            System.arraycopy(bArr, i5, this.b, this.d, min);
            this.d += min;
            i3 += min;
            b();
        } while (i3 < i2);
    }
}

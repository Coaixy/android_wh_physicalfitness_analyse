package com.tianmu.e.w;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class c extends FilterInputStream {

    /* renamed from: a, reason: collision with root package name */
    private final long f11110a;
    private int b;

    private c(@NonNull InputStream inputStream, long j) {
        super(inputStream);
        this.f11110a = j;
    }

    private int a(int i) {
        if (i >= 0) {
            this.b += i;
        } else if (this.f11110a - this.b > 0) {
            throw new IOException("Failed to read all expected data, expected: " + this.f11110a + ", but read: " + this.b);
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        int max;
        synchronized (this) {
            max = (int) Math.max(this.f11110a - this.b, ((FilterInputStream) this).in.available());
        }
        return max;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        int read;
        synchronized (this) {
            read = super.read();
            a(read >= 0 ? 1 : -1);
        }
        return read;
    }

    @NonNull
    public static InputStream a(@NonNull InputStream inputStream, long j) {
        return new c(inputStream, j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int a2;
        synchronized (this) {
            a2 = a(super.read(bArr, i, i2));
        }
        return a2;
    }
}

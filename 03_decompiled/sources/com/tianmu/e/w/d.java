package com.tianmu.e.w;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class d extends InputStream {

    @GuardedBy("POOL")
    private static final Queue<d> c = l.a(0);

    /* renamed from: a, reason: collision with root package name */
    private InputStream f11111a;
    private IOException b;

    @NonNull
    public static d b(@NonNull InputStream inputStream) {
        d poll;
        Queue<d> queue = c;
        synchronized (queue) {
            poll = queue.poll();
        }
        if (poll == null) {
            poll = new d();
        }
        poll.a(inputStream);
        return poll;
    }

    @Nullable
    public IOException a() {
        return this.b;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f11111a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f11111a.close();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f11111a.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f11111a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f11111a.read();
        } catch (IOException e) {
            this.b = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public void reset() {
        synchronized (this) {
            this.f11111a.reset();
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        try {
            return this.f11111a.skip(j);
        } catch (IOException e) {
            this.b = e;
            throw e;
        }
    }

    public void a(@NonNull InputStream inputStream) {
        this.f11111a = inputStream;
    }

    public void b() {
        this.b = null;
        this.f11111a = null;
        Queue<d> queue = c;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f11111a.read(bArr);
        } catch (IOException e) {
            this.b = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        try {
            return this.f11111a.read(bArr, i, i2);
        } catch (IOException e) {
            this.b = e;
            throw e;
        }
    }
}

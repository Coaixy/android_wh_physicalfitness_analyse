package com.kwad.components.core.q;

import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends InputStream {
    private InputStream ajU;
    private int ajV;
    private volatile float ajX;
    private volatile long ajY;
    private int ajR = -1;
    private int ajS = 10000;
    private long ajT = -1;
    private long ajW = -1;
    private int ajZ = CacheDataSink.DEFAULT_BUFFER_SIZE;

    public c(@NonNull InputStream inputStream, int i) {
        i = i < 20480 ? 20480 : i;
        this.ajU = inputStream;
        this.ajX = i / 1000.0f;
    }

    @WorkerThread
    private static void Q(long j) {
        try {
            Thread.sleep(j);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private static long g(long j, long j2) {
        if (j <= 0) {
            return 0L;
        }
        if (j2 <= 0) {
            return -1L;
        }
        return j / j2;
    }

    private void wj() {
        this.ajR = 0;
        this.ajT = System.currentTimeMillis();
    }

    private void wk() {
        if (this.ajR < this.ajS) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.ajT;
        float f = this.ajR / this.ajX;
        this.ajY = g(this.ajV, currentTimeMillis - this.ajW);
        float f2 = j;
        if (f > f2) {
            Q((long) (f - f2));
        }
        wj();
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.ajU.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.ajU.close();
        b.a(this);
        this.ajW = -1L;
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int i) {
        this.ajU.mark(i);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.ajU.markSupported();
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.ajW <= 0) {
            this.ajW = System.currentTimeMillis();
        }
        this.ajV++;
        if (!b.ajP || !b.ajO) {
            return this.ajU.read();
        }
        if (this.ajR < 0) {
            wj();
        }
        int read = this.ajU.read();
        this.ajR++;
        wk();
        return read;
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        this.ajU.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        return this.ajU.skip(j);
    }

    public final long wi() {
        return this.ajY;
    }
}

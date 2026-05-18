package com.obs.services.internal.io;

import com.obs.services.exception.ObsException;
import com.obs.services.internal.ProgressManager;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class ProgressInputStream extends FilterInputStream {
    private boolean endFlag;
    private ProgressManager progressManager;
    private boolean readFlag;

    public ProgressInputStream(InputStream inputStream, ProgressManager progressManager) {
        this(inputStream, progressManager, true);
    }

    public final void abortWhileThreadIsInterrupted() {
        if (Thread.interrupted()) {
            throw new ObsException("Abort io due to thread interrupted");
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        abortWhileThreadIsInterrupted();
        return super.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            super.close();
            abortWhileThreadIsInterrupted();
        } finally {
            if (this.endFlag) {
                this.progressManager.progressEnd();
            }
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i) {
        abortWhileThreadIsInterrupted();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        abortWhileThreadIsInterrupted();
        return super.read();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        throw new UnrecoverableIOException("UnRepeatable");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        abortWhileThreadIsInterrupted();
        return super.skip(j);
    }

    public ProgressInputStream(InputStream inputStream, ProgressManager progressManager, boolean z) {
        super(inputStream);
        this.progressManager = progressManager;
        this.endFlag = z;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        abortWhileThreadIsInterrupted();
        if (!this.readFlag) {
            this.readFlag = true;
            this.progressManager.progressStart();
        }
        int read = super.read(bArr, i, i2);
        this.progressManager.progressChanged(read);
        return read;
    }
}

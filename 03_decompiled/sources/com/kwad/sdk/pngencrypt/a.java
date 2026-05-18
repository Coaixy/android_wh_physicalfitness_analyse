package com.kwad.sdk.pngencrypt;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a implements Closeable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private int bir;
    private boolean bis;
    private long bit;
    private byte[] buf;
    private boolean eof;
    private int offset;
    private InputStream stream;

    public a(InputStream inputStream) {
        this(inputStream, 16384);
    }

    private void Ss() {
        if (this.bir > 0 || this.eof) {
            return;
        }
        try {
            this.offset = 0;
            int read = this.stream.read(this.buf);
            this.bir = read;
            if (read == 0) {
                new PngjException("This should not happen: stream.read(buf) returned 0");
            } else if (read < 0) {
                close();
            } else {
                this.bit += read;
            }
        } catch (IOException e) {
            new PngjException(e);
        }
    }

    public final int a(f fVar) {
        return a(fVar, Integer.MAX_VALUE);
    }

    public final int b(f fVar, int i) {
        int i2 = 36;
        while (i2 > 0) {
            int a2 = a(fVar, i2);
            if (a2 <= 0) {
                return a2;
            }
            i2 -= a2;
        }
        return 36;
    }

    public final void cg(boolean z) {
        this.bis = z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.eof = true;
        this.buf = null;
        this.bir = 0;
        this.offset = 0;
        InputStream inputStream = this.stream;
        if (inputStream != null && this.bis) {
            com.kwad.sdk.pngencrypt.a.a.closeQuietly(inputStream);
        }
        this.stream = null;
    }

    private a(InputStream inputStream, int i) {
        this.eof = false;
        this.bis = true;
        this.bit = 0L;
        this.stream = inputStream;
        this.buf = new byte[16384];
    }

    private int a(f fVar, int i) {
        Ss();
        if (i <= 0 || i >= this.bir) {
            i = this.bir;
        }
        if (i <= 0) {
            if (!this.eof) {
                new PngjException("This should not happen");
            }
            return fVar.isDone() ? -1 : 0;
        }
        int a2 = fVar.a(this.buf, this.offset, i);
        if (a2 > 0) {
            this.offset += a2;
            this.bir -= a2;
        }
        if (a2 > 0) {
            return a2;
        }
        if (!fVar.isDone()) {
            new PngjException("This should not happen!");
        }
        return -1;
    }
}

package com.byazt.sb;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

@com.byazt.od.st(st = {0, 1, 1435, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements Closeable {
    public int eb;
    public final Charset ix;
    public int k;
    public byte[] l;
    public final InputStream st;

    public l(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    private void l() throws IOException {
        InputStream inputStream = this.st;
        byte[] bArr = this.l;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read == -1) {
            throw new EOFException();
        }
        this.k = 0;
        this.eb = read;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.st) {
            try {
                if (this.l != null) {
                    this.l = null;
                    this.st.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean ix() {
        return this.eb == -1;
    }

    public l(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(k.st)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.st = inputStream;
        this.ix = charset;
        this.l = new byte[i];
    }

    public String st() throws IOException {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.st) {
            try {
                if (this.l == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.k >= this.eb) {
                    l();
                }
                for (int i3 = this.k; i3 != this.eb; i3++) {
                    byte[] bArr2 = this.l;
                    if (bArr2[i3] == 10) {
                        int i4 = this.k;
                        if (i3 != i4) {
                            i2 = i3 - 1;
                            if (bArr2[i2] == 13) {
                                String str = new String(bArr2, i4, i2 - i4, this.ix.name());
                                this.k = i3 + 1;
                                return str;
                            }
                        }
                        i2 = i3;
                        String str2 = new String(bArr2, i4, i2 - i4, this.ix.name());
                        this.k = i3 + 1;
                        return str2;
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((this.eb - this.k) + 80) { // from class: com.byazt.sb.l.1
                    @Override // java.io.ByteArrayOutputStream
                    public String toString() {
                        int i5 = ((ByteArrayOutputStream) this).count;
                        if (i5 > 0 && ((ByteArrayOutputStream) this).buf[i5 - 1] == 13) {
                            i5--;
                        }
                        try {
                            return new String(((ByteArrayOutputStream) this).buf, 0, i5, l.this.ix.name());
                        } catch (UnsupportedEncodingException e) {
                            throw new AssertionError(e);
                        }
                    }
                };
                loop1: while (true) {
                    byte[] bArr3 = this.l;
                    int i5 = this.k;
                    byteArrayOutputStream.write(bArr3, i5, this.eb - i5);
                    this.eb = -1;
                    l();
                    i = this.k;
                    while (i != this.eb) {
                        bArr = this.l;
                        if (bArr[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                int i6 = this.k;
                if (i != i6) {
                    byteArrayOutputStream.write(bArr, i6, i - i6);
                }
                this.k = i + 1;
                return byteArrayOutputStream.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

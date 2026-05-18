package com.tianmu.e.r.s.d;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class w extends FilterInputStream {

    /* renamed from: a, reason: collision with root package name */
    private volatile byte[] f11055a;
    private int b;
    private int c;
    private int d;
    private int e;
    private final com.tianmu.e.r.q.a0.b f;

    public static class a extends IOException {
        public a(String str) {
            super(str);
        }
    }

    public w(@NonNull InputStream inputStream, @NonNull com.tianmu.e.r.q.a0.b bVar) {
        this(inputStream, bVar, 65536);
    }

    private int a(InputStream inputStream, byte[] bArr) {
        int read;
        int i = this.d;
        if (i != -1) {
            int i2 = this.e;
            int i3 = this.c;
            if (i2 - i < i3) {
                if (i == 0 && i3 > bArr.length && this.b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i3) {
                        i3 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f.a(i3, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f11055a = bArr2;
                    this.f.a((com.tianmu.e.r.q.a0.b) bArr2);
                    bArr = bArr2;
                } else if (i > 0) {
                    System.arraycopy(bArr, i, bArr, 0, bArr.length - i);
                }
                int i4 = this.e - this.d;
                this.e = i4;
                this.d = 0;
                this.b = 0;
                read = inputStream.read(bArr, i4, bArr.length - i4);
                int i5 = this.e;
                if (read > 0) {
                    i5 += read;
                }
                this.b = i5;
                return read;
            }
        }
        read = inputStream.read(bArr);
        if (read > 0) {
            this.d = -1;
            this.e = 0;
            this.b = read;
        }
        return read;
    }

    private static IOException c() {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        int i;
        int i2;
        int available;
        synchronized (this) {
            InputStream inputStream = ((FilterInputStream) this).in;
            if (this.f11055a == null || inputStream == null) {
                c();
                throw null;
            }
            i = this.b;
            i2 = this.e;
            available = inputStream.available();
        }
        return available + (i - i2);
    }

    public void b() {
        synchronized (this) {
            if (this.f11055a != null) {
                this.f.a((com.tianmu.e.r.q.a0.b) this.f11055a);
                this.f11055a = null;
            }
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f11055a != null) {
            this.f.a((com.tianmu.e.r.q.a0.b) this.f11055a);
            this.f11055a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i) {
        synchronized (this) {
            this.c = Math.max(this.c, i);
            this.d = this.e;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        int i;
        synchronized (this) {
            try {
                byte[] bArr = this.f11055a;
                InputStream inputStream = ((FilterInputStream) this).in;
                if (bArr == null || inputStream == null) {
                    c();
                    throw null;
                }
                i = -1;
                if (this.e < this.b || a(inputStream, bArr) != -1) {
                    if (bArr != this.f11055a && (bArr = this.f11055a) == null) {
                        c();
                        throw null;
                    }
                    int i2 = this.b;
                    int i3 = this.e;
                    if (i2 - i3 > 0) {
                        this.e = i3 + 1;
                        i = bArr[i3] & 255;
                    }
                }
            } finally {
            }
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        synchronized (this) {
            if (this.f11055a == null) {
                throw new IOException("Stream is closed");
            }
            int i = this.d;
            if (-1 == i) {
                throw new a("Mark has been invalidated, pos: " + this.e + " markLimit: " + this.c);
            }
            this.e = i;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) {
        synchronized (this) {
            if (j < 1) {
                j = 0;
            } else {
                try {
                    byte[] bArr = this.f11055a;
                    if (bArr == null) {
                        c();
                        throw null;
                    }
                    InputStream inputStream = ((FilterInputStream) this).in;
                    if (inputStream == null) {
                        c();
                        throw null;
                    }
                    int i = this.b;
                    int i2 = this.e;
                    long j2 = i - i2;
                    if (j2 >= j) {
                        this.e = (int) (i2 + j);
                    } else {
                        this.e = i;
                        if (this.d == -1 || j > this.c) {
                            long skip = inputStream.skip(j - j2);
                            if (skip > 0) {
                                this.d = -1;
                            }
                            j = skip + j2;
                        } else if (a(inputStream, bArr) == -1) {
                            j = j2;
                        } else {
                            int i3 = this.b;
                            int i4 = this.e;
                            if (i3 - i4 >= j - j2) {
                                this.e = (int) ((i4 + j) - j2);
                            } else {
                                j = (j2 + i3) - i4;
                                this.e = i3;
                            }
                        }
                    }
                } finally {
                }
            }
        }
        return j;
    }

    @VisibleForTesting
    public w(@NonNull InputStream inputStream, @NonNull com.tianmu.e.r.q.a0.b bVar, int i) {
        super(inputStream);
        this.d = -1;
        this.f = bVar;
        this.f11055a = (byte[]) bVar.a(i, byte[].class);
    }

    public void a() {
        synchronized (this) {
            this.c = this.f11055a.length;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0045, code lost:
    
        r9 = r9 - r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0041, code lost:
    
        if (r3 == r9) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0070 A[Catch: all -> 0x002e, TRY_LEAVE, TryCatch #0 {all -> 0x002e, blocks: (B:3:0x0001, B:10:0x000b, B:12:0x000f, B:14:0x0015, B:17:0x0019, B:19:0x0023, B:22:0x002a, B:24:0x0033, B:26:0x0038, B:28:0x003b, B:36:0x0045, B:30:0x006d, B:32:0x0070, B:41:0x0047, B:43:0x0050, B:45:0x0054, B:49:0x0059, B:50:0x005c, B:51:0x005d, B:54:0x0065, B:60:0x007b, B:61:0x007e, B:62:0x007f, B:63:0x0082), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0079 A[EDGE_INSN: B:37:0x0079->B:7:0x0079 BREAK  A[LOOP:0: B:24:0x0033->B:34:0x0077], SYNTHETIC] */
    @Override // java.io.FilterInputStream, java.io.InputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int read(@androidx.annotation.NonNull byte[] r7, int r8, int r9) {
        /*
            r6 = this;
            monitor-enter(r6)
            byte[] r0 = r6.f11055a     // Catch: java.lang.Throwable -> L2e
            r1 = 0
            if (r0 == 0) goto L7f
            if (r9 != 0) goto Lb
            r9 = 0
            goto L79
        Lb:
            java.io.InputStream r2 = r6.in     // Catch: java.lang.Throwable -> L2e
            if (r2 == 0) goto L7b
            int r3 = r6.e     // Catch: java.lang.Throwable -> L2e
            int r4 = r6.b     // Catch: java.lang.Throwable -> L2e
            if (r3 >= r4) goto L32
            int r4 = r4 - r3
            if (r4 < r9) goto L19
            r4 = r9
        L19:
            java.lang.System.arraycopy(r0, r3, r7, r8, r4)     // Catch: java.lang.Throwable -> L2e
            int r3 = r6.e     // Catch: java.lang.Throwable -> L2e
            int r3 = r3 + r4
            r6.e = r3     // Catch: java.lang.Throwable -> L2e
            if (r4 == r9) goto L30
            int r3 = r2.available()     // Catch: java.lang.Throwable -> L2e
            if (r3 != 0) goto L2a
            goto L30
        L2a:
            int r8 = r8 + r4
            int r3 = r9 - r4
            goto L33
        L2e:
            r7 = move-exception
            goto L83
        L30:
            r9 = r4
            goto L79
        L32:
            r3 = r9
        L33:
            int r4 = r6.d     // Catch: java.lang.Throwable -> L2e
            r5 = -1
            if (r4 != r5) goto L47
            int r4 = r0.length     // Catch: java.lang.Throwable -> L2e
            if (r3 < r4) goto L47
            int r4 = r2.read(r7, r8, r3)     // Catch: java.lang.Throwable -> L2e
            if (r4 != r5) goto L6d
            if (r3 != r9) goto L45
        L43:
            r9 = r5
            goto L79
        L45:
            int r9 = r9 - r3
            goto L79
        L47:
            int r4 = r6.a(r2, r0)     // Catch: java.lang.Throwable -> L2e
            if (r4 != r5) goto L50
            if (r3 != r9) goto L45
            goto L43
        L50:
            byte[] r4 = r6.f11055a     // Catch: java.lang.Throwable -> L2e
            if (r0 == r4) goto L5d
            byte[] r0 = r6.f11055a     // Catch: java.lang.Throwable -> L2e
            if (r0 == 0) goto L59
            goto L5d
        L59:
            c()     // Catch: java.lang.Throwable -> L2e
            throw r1     // Catch: java.lang.Throwable -> L2e
        L5d:
            int r4 = r6.b     // Catch: java.lang.Throwable -> L2e
            int r5 = r6.e     // Catch: java.lang.Throwable -> L2e
            int r4 = r4 - r5
            if (r4 < r3) goto L65
            r4 = r3
        L65:
            java.lang.System.arraycopy(r0, r5, r7, r8, r4)     // Catch: java.lang.Throwable -> L2e
            int r5 = r6.e     // Catch: java.lang.Throwable -> L2e
            int r5 = r5 + r4
            r6.e = r5     // Catch: java.lang.Throwable -> L2e
        L6d:
            int r3 = r3 - r4
            if (r3 == 0) goto L79
            int r5 = r2.available()     // Catch: java.lang.Throwable -> L2e
            if (r5 != 0) goto L77
            goto L45
        L77:
            int r8 = r8 + r4
            goto L33
        L79:
            monitor-exit(r6)
            return r9
        L7b:
            c()     // Catch: java.lang.Throwable -> L2e
            throw r1     // Catch: java.lang.Throwable -> L2e
        L7f:
            c()     // Catch: java.lang.Throwable -> L2e
            throw r1     // Catch: java.lang.Throwable -> L2e
        L83:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.e.r.s.d.w.read(byte[], int, int):int");
    }
}

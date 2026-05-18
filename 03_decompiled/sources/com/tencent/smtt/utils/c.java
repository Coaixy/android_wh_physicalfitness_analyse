package com.tencent.smtt.utils;

import com.kuaishou.weapon.p0.t;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    private final RandomAccessFile f10263a;
    private final File b;
    private final byte[] c;
    private boolean d;

    public c(File file) throws FileNotFoundException {
        this.c = new byte[8];
        this.b = file;
        this.f10263a = new RandomAccessFile(file, t.k);
    }

    public final int a(byte[] bArr) throws IOException {
        return this.f10263a.read(bArr);
    }

    public final int b() throws IOException {
        int readInt = this.f10263a.readInt();
        if (!this.d) {
            return readInt;
        }
        return ((readInt & (-16777216)) >>> 24) | ((readInt & 255) << 24) | ((65280 & readInt) << 8) | ((16711680 & readInt) >>> 8);
    }

    public final long c() throws IOException {
        if (!this.d) {
            return this.f10263a.readLong();
        }
        this.f10263a.readFully(this.c, 0, 8);
        byte[] bArr = this.c;
        return (bArr[0] & 255) | (bArr[7] << 56) | ((bArr[6] & 255) << 48) | ((bArr[5] & 255) << 40) | ((bArr[4] & 255) << 32) | ((bArr[3] & 255) << 24) | ((bArr[2] & 255) << 16) | ((bArr[1] & 255) << 8);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f10263a.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public c(String str) throws FileNotFoundException {
        this(new File(str));
    }

    public final int a(char[] cArr) throws IOException {
        byte[] bArr = new byte[cArr.length];
        int read = this.f10263a.read(bArr);
        for (int i = 0; i < cArr.length; i++) {
            cArr[i] = (char) bArr[i];
        }
        return read;
    }

    public final short a() throws IOException {
        short readShort = this.f10263a.readShort();
        if (!this.d) {
            return readShort;
        }
        return (short) (((readShort & 65280) >>> 8) | ((readShort & 255) << 8));
    }

    public void a(long j) throws IOException {
        this.f10263a.seek(j);
    }

    public void a(boolean z) {
        this.d = z;
    }
}

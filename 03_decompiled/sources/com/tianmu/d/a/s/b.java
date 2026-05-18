package com.tianmu.d.a.s;

import com.kuaishou.weapon.p0.t;
import com.tianmu.d.a.n;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b implements com.tianmu.d.a.a {

    /* renamed from: a, reason: collision with root package name */
    private final a f10838a;
    public File b;
    private RandomAccessFile c;

    public b(File file, a aVar) {
        File file2;
        try {
            if (aVar == null) {
                throw new NullPointerException();
            }
            this.f10838a = aVar;
            d.b(file.getParentFile());
            boolean exists = file.exists();
            if (exists) {
                file2 = file;
            } else {
                file2 = new File(file.getParentFile(), file.getName() + ".download");
            }
            this.b = file2;
            this.c = new RandomAccessFile(this.b, exists ? t.k : "rw");
        } catch (IOException e) {
            throw new n("Error using file " + file + " as disc cache", e);
        }
    }

    @Override // com.tianmu.d.a.a
    public int a(byte[] bArr, long j, int i) {
        int read;
        synchronized (this) {
            try {
                this.c.seek(j);
                read = this.c.read(bArr, 0, i);
            } catch (IOException e) {
                throw new n(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(b()), Integer.valueOf(bArr.length)), e);
            }
        }
        return read;
    }

    @Override // com.tianmu.d.a.a
    public long b() {
        long length;
        synchronized (this) {
            try {
                length = (int) this.c.length();
            } catch (IOException e) {
                throw new n("Error reading length of file " + this.b, e);
            }
        }
        return length;
    }

    @Override // com.tianmu.d.a.a
    public boolean c() {
        boolean a2;
        synchronized (this) {
            a2 = a(this.b);
        }
        return !a2;
    }

    @Override // com.tianmu.d.a.a
    public void close() {
        synchronized (this) {
            try {
                this.c.close();
                this.f10838a.a(this.b);
            } catch (IOException e) {
                throw new n("Error closing file " + this.b, e);
            }
        }
    }

    @Override // com.tianmu.d.a.a
    public void a() {
        synchronized (this) {
            if (!c()) {
                close();
                File file = new File(this.b.getParentFile(), this.b.getName().substring(0, this.b.getName().length() - 9));
                if (!this.b.renameTo(file)) {
                    throw new n("Error renaming file " + this.b + " to " + file + " for completion!");
                }
                this.b = file;
                try {
                    this.c = new RandomAccessFile(this.b, t.k);
                    this.f10838a.a(this.b);
                } catch (IOException e) {
                    throw new n("Error opening " + this.b + " as disc cache", e);
                }
            }
        }
    }

    @Override // com.tianmu.d.a.a
    public void a(byte[] bArr, int i) {
        synchronized (this) {
            try {
                if (c()) {
                    throw new n("Error append cache: cache file " + this.b + " is completed!");
                }
                this.c.seek(b());
                this.c.write(bArr, 0, i);
            } catch (IOException e) {
                throw new n(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.c, Integer.valueOf(bArr.length)), e);
            }
        }
    }

    private boolean a(File file) {
        return file.getName().endsWith(".download");
    }
}

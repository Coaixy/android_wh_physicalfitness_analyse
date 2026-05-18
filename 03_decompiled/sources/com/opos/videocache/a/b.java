package com.opos.videocache.a;

import com.kuaishou.weapon.p0.t;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b implements com.opos.videocache.a {

    /* renamed from: a, reason: collision with root package name */
    public File f9756a;
    private final a b;
    private RandomAccessFile c;

    public b(File file, a aVar) {
        File file2;
        try {
            if (aVar == null) {
                throw new NullPointerException();
            }
            this.b = aVar;
            h.a(file.getParentFile());
            boolean exists = file.exists();
            if (exists) {
                file2 = file;
            } else {
                file2 = new File(file.getParentFile(), file.getName() + ".download");
            }
            this.f9756a = file2;
            this.c = new RandomAccessFile(this.f9756a, exists ? t.k : "rw");
        } catch (IOException e) {
            throw new com.opos.videocache.g("Error using file " + file + " as disc cache", e);
        }
    }

    @Override // com.opos.videocache.a
    public synchronized int a(byte[] bArr, long j, int i) {
        try {
            this.c.seek(j);
        } catch (IOException e) {
            throw new com.opos.videocache.g(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(a()), Integer.valueOf(bArr.length)), e);
        }
        return this.c.read(bArr, 0, i);
    }

    @Override // com.opos.videocache.a
    public synchronized void b() {
        try {
            this.c.close();
            this.b.a(this.f9756a);
        } catch (IOException e) {
            throw new com.opos.videocache.g("Error closing file " + this.f9756a, e);
        }
    }

    @Override // com.opos.videocache.a
    public synchronized void c() {
        try {
            if (d()) {
                return;
            }
            b();
            File file = new File(this.f9756a.getParentFile(), this.f9756a.getName().substring(0, this.f9756a.getName().length() - 9));
            if (!this.f9756a.renameTo(file)) {
                com.opos.cmn.an.f.a.a("FileCache", "Error renaming file " + this.f9756a + " to " + file + " for completion!");
                throw new com.opos.videocache.g("Error renaming file " + this.f9756a + " to " + file + " for completion!");
            }
            if (!this.f9756a.delete()) {
                com.opos.cmn.an.f.a.a("FileCache", "delete .download cache file fail!");
            }
            this.f9756a = file;
            try {
                this.c = new RandomAccessFile(this.f9756a, t.k);
                this.b.a(this.f9756a);
            } catch (IOException e) {
                com.opos.cmn.an.f.a.a("FileCache", "Error opening " + this.f9756a + " as disc cache", (Throwable) e);
                throw new com.opos.videocache.g("Error opening " + this.f9756a + " as disc cache", e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.opos.videocache.a
    public synchronized boolean d() {
        return !a(this.f9756a);
    }

    @Override // com.opos.videocache.a
    public synchronized long a() {
        try {
        } catch (IOException e) {
            throw new com.opos.videocache.g("Error reading length of file " + this.f9756a, e);
        }
        return (int) this.c.length();
    }

    @Override // com.opos.videocache.a
    public synchronized void a(byte[] bArr, int i) {
        try {
            if (d()) {
                throw new com.opos.videocache.g("Error append cache: cache file " + this.f9756a + " is completed!");
            }
            this.c.seek(a());
            this.c.write(bArr, 0, i);
        } catch (IOException e) {
            throw new com.opos.videocache.g(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.c, Integer.valueOf(bArr.length)), e);
        }
    }

    private boolean a(File file) {
        return file.getName().endsWith(".download");
    }
}

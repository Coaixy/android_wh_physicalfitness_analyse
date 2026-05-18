package com.amap.api.col.p0003nsl;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
final class bp {

    /* renamed from: a, reason: collision with root package name */
    RandomAccessFile f2494a;

    public bp() throws IOException {
        this("", 0L);
    }

    public final synchronized int a(byte[] bArr) throws IOException {
        this.f2494a.write(bArr);
        return bArr.length;
    }

    public bp(String str, long j) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            try {
                if (!file.exists()) {
                    file.createNewFile();
                }
            } catch (IOException e) {
                nv.c(e, "FileAccessI", "create");
                e.printStackTrace();
            }
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "rw");
        this.f2494a = randomAccessFile;
        randomAccessFile.seek(j);
    }

    public final void a() {
        RandomAccessFile randomAccessFile = this.f2494a;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.f2494a = null;
        }
    }
}

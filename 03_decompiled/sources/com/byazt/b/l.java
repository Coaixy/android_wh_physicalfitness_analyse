package com.byazt.b;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

@com.byazt.od.st(st = {0, 1, 187, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public static File ix(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str2 + ".temp");
    }

    public static File l(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str2);
    }

    public static long st(String str, String str2) {
        File l = l(str, str2);
        if (l.exists()) {
            return l.length();
        }
        File ix = ix(str, str2);
        if (ix.exists()) {
            return ix.length();
        }
        return 0L;
    }

    public static boolean st(RandomAccessFile randomAccessFile, byte[] bArr, long j, int i) throws IOException {
        try {
            randomAccessFile.seek(j);
            randomAccessFile.write(bArr, 0, i);
            return true;
        } catch (Throwable th) {
            com.byazt.k.l.st("VideoFilesUtils", "append failed", th);
            return false;
        }
    }
}

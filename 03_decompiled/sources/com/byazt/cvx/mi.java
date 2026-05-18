package com.byazt.cvx;

import java.io.File;

@com.byazt.od.st(st = {0, 1, 294, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi {
    public static long st(File file) {
        if (file == null || !file.exists()) {
            return 0L;
        }
        return st(file, file.lastModified(), 0);
    }

    private static long st(File file, long j, int i) {
        File[] listFiles;
        if (file != null && file.exists()) {
            j = Math.max(j, file.lastModified());
            int i2 = i + 1;
            if (i2 >= 50) {
                return j;
            }
            if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
                for (File file2 : listFiles) {
                    j = Math.max(j, st(file2, j, i2));
                }
            }
        }
        return j;
    }
}

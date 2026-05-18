package com.byazt.sb;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

@com.byazt.od.st(st = {0, 1, 1435, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class k {
    public static final Charset st = Charset.forName("US-ASCII");
    public static final Charset ix = Charset.forName("UTF-8");

    public static void st(File file) throws IOException {
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            throw new IOException("not a readable directory: ".concat(String.valueOf(file)));
        }
        for (File file2 : listFiles) {
            if (file2.isDirectory()) {
                st(file2);
            }
            if (!file2.delete()) {
                throw new IOException("failed to delete file: ".concat(String.valueOf(file2)));
            }
        }
    }
}

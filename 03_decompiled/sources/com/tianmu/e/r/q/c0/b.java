package com.tianmu.e.r.q.c0;

import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class b {

    public class a implements FilenameFilter {

        /* renamed from: a, reason: collision with root package name */
        final Pattern f10930a;

        public a(Pattern pattern) {
            this.f10930a = pattern;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return this.f10930a.matcher(str).matches();
        }
    }

    public static int a() {
        return Runtime.getRuntime().availableProcessors();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0036 A[Catch: all -> 0x002f, TryCatch #1 {all -> 0x002f, blocks: (B:5:0x0036, B:6:0x0039, B:14:0x0023, B:16:0x0029, B:17:0x0031, B:3:0x0007), top: B:2:0x0007, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int b() {
        /*
            java.lang.String r0 = "GlideRuntimeCompat"
            android.os.StrictMode$ThreadPolicy r1 = android.os.StrictMode.allowThreadDiskReads()
            r2 = 0
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L21
            java.lang.String r4 = "/sys/devices/system/cpu/"
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L21
            java.lang.String r4 = "cpu[0-9]+"
            java.util.regex.Pattern r4 = java.util.regex.Pattern.compile(r4)     // Catch: java.lang.Throwable -> L21
            com.tianmu.e.r.q.c0.b$a r5 = new com.tianmu.e.r.q.c0.b$a     // Catch: java.lang.Throwable -> L21
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L21
            java.io.File[] r2 = r3.listFiles(r5)     // Catch: java.lang.Throwable -> L21
            android.os.StrictMode.setThreadPolicy(r1)     // Catch: java.lang.Throwable -> L21
            goto L34
        L21:
            r3 = move-exception
            r4 = 6
            boolean r4 = android.util.Log.isLoggable(r0, r4)     // Catch: java.lang.Throwable -> L2f
            if (r4 == 0) goto L31
            java.lang.String r4 = "Failed to calculate accurate cpu count"
            android.util.Log.e(r0, r4, r3)     // Catch: java.lang.Throwable -> L2f
            goto L31
        L2f:
            r0 = move-exception
            goto L3f
        L31:
            android.os.StrictMode.setThreadPolicy(r1)     // Catch: java.lang.Throwable -> L2f
        L34:
            if (r2 == 0) goto L38
            int r0 = r2.length     // Catch: java.lang.Throwable -> L2f
            goto L39
        L38:
            r0 = 0
        L39:
            r2 = 1
            int r0 = java.lang.Math.max(r2, r0)     // Catch: java.lang.Throwable -> L2f
            return r0
        L3f:
            android.os.StrictMode.setThreadPolicy(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.e.r.q.c0.b.b():int");
    }
}

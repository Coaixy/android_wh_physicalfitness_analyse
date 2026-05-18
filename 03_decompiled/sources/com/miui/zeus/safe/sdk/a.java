package com.miui.zeus.safe.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;
import java.io.BufferedInputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static Context f7003a;

    public static Context a() {
        Context context = f7003a;
        if (context != null) {
            return context;
        }
        throw new IllegalStateException(s.d(new byte[]{47, 101, 5, 83, 82, 112, 13, 10, 80, 81, 91, 46, 13, 90, 0, 80, 69, Ascii.ETB, 12, 16, 65, 68, Ascii.ETB, 15, 12, 95, 16, Ascii.NAK, 85, 82, 7, 10, SignedBytes.MAX_POWER_OF_TWO, 85, Ascii.ETB, 19, 17, 95, 10, 82}, "b6d577"));
    }

    public static String a(BufferedInputStream bufferedInputStream) {
        int read;
        byte[] bArr = new byte[512];
        StringBuilder sb = new StringBuilder();
        do {
            try {
                read = bufferedInputStream.read(bArr);
                if (read > 0) {
                    sb.append(new String(bArr, 0, read));
                }
            } catch (Exception unused) {
            }
        } while (read >= 512);
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0059 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(java.lang.String r5) {
        /*
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L67
            r2 = 2
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L67
            r2 = {x007a: FILL_ARRAY_DATA , data: [23, 95} // fill-array     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L67
            java.lang.String r3 = "d7c6b8"
            java.lang.String r2 = ijiami_1011.s.s.s.d(r2, r3)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L67
            java.lang.Process r1 = r1.exec(r2)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L67
            java.io.BufferedOutputStream r2 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L68
            java.io.OutputStream r3 = r1.getOutputStream()     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L68
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L68
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L50
            java.io.InputStream r4 = r1.getInputStream()     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L50
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L50
            byte[] r5 = r5.getBytes()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L6a
            r2.write(r5)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L6a
            r5 = 10
            r2.write(r5)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L6a
            r2.flush()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L6a
            r2.close()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L6a
            r1.waitFor()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L6a
            java.lang.String r5 = a(r3)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L6a
            r2.close()     // Catch: java.io.IOException -> L43
        L43:
            r3.close()     // Catch: java.io.IOException -> L46
        L46:
            r1.destroy()
            return r5
        L4a:
            r5 = move-exception
        L4b:
            r0 = r2
            goto L57
        L4d:
            r5 = move-exception
            r3 = r0
            goto L4b
        L50:
            r3 = r0
            goto L6a
        L52:
            r5 = move-exception
            goto L56
        L54:
            r5 = move-exception
            r1 = r0
        L56:
            r3 = r0
        L57:
            if (r0 == 0) goto L5c
            r0.close()     // Catch: java.io.IOException -> L5c
        L5c:
            if (r3 == 0) goto L61
            r3.close()     // Catch: java.io.IOException -> L61
        L61:
            if (r1 == 0) goto L66
            r1.destroy()
        L66:
            throw r5
        L67:
            r1 = r0
        L68:
            r2 = r0
            r3 = r2
        L6a:
            if (r2 == 0) goto L6f
            r2.close()     // Catch: java.io.IOException -> L6f
        L6f:
            if (r3 == 0) goto L74
            r3.close()     // Catch: java.io.IOException -> L74
        L74:
            if (r1 == 0) goto L79
            r1.destroy()
        L79:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miui.zeus.safe.sdk.a.a(java.lang.String):java.lang.String");
    }

    public static boolean a(Context context, String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 0);
        } catch (Exception unused) {
            packageInfo = null;
        }
        return (packageInfo == null || packageInfo.applicationInfo == null) ? false : true;
    }
}

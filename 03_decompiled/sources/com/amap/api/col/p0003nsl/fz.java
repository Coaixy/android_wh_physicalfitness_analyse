package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class fz {

    /* renamed from: a, reason: collision with root package name */
    private static SharedPreferences f2631a;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String a(com.amap.api.col.p0003nsl.fq r4) {
        /*
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            r1 = 0
            java.io.ObjectOutputStream r2 = new java.io.ObjectOutputStream     // Catch: java.lang.Throwable -> L2c java.io.IOException -> L2e
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L2c java.io.IOException -> L2e
            r2.writeObject(r4)     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L2a
            java.lang.String r4 = new java.lang.String     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L2a
            byte[] r0 = r0.toByteArray()     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L2a
            r3 = 0
            byte[] r0 = android.util.Base64.encode(r0, r3)     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L2a
            java.lang.String r3 = "utf-8"
            r4.<init>(r0, r3)     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L2a
            r2.close()     // Catch: java.io.IOException -> L22
            goto L26
        L22:
            r0 = move-exception
            r0.printStackTrace()
        L26:
            return r4
        L27:
            r4 = move-exception
            r1 = r2
            goto L3e
        L2a:
            r4 = move-exception
            goto L30
        L2c:
            r4 = move-exception
            goto L3e
        L2e:
            r4 = move-exception
            r2 = r1
        L30:
            r4.printStackTrace()     // Catch: java.lang.Throwable -> L27
            if (r2 == 0) goto L3d
            r2.close()     // Catch: java.io.IOException -> L39
            goto L3d
        L39:
            r4 = move-exception
            r4.printStackTrace()
        L3d:
            return r1
        L3e:
            if (r1 == 0) goto L48
            r1.close()     // Catch: java.io.IOException -> L44
            goto L48
        L44:
            r0 = move-exception
            r0.printStackTrace()
        L48:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.fz.a(com.amap.api.col.3nsl.fq):java.lang.String");
    }

    private static SharedPreferences b(Context context) {
        if (f2631a == null) {
            f2631a = context.getSharedPreferences("tts_config", 0);
        }
        return f2631a;
    }

    public static boolean b(Context context, String str, boolean z) {
        return b(context).getBoolean(str, z);
    }

    public static String b(Context context, String str, String str2) {
        return b(context).getString(str, str2);
    }

    public static int b(Context context, String str, int i) {
        return b(context).getInt(str, i);
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0026: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:25:0x0026 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.amap.api.col.p0003nsl.fq a(java.lang.String r3) {
        /*
            r0 = 0
            java.lang.String r1 = "utf-8"
            byte[] r3 = r3.getBytes(r1)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            r1 = 0
            byte[] r3 = android.util.Base64.decode(r3, r1)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            java.io.ObjectInputStream r1 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            java.lang.Object r3 = r1.readObject()     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L28
            com.amap.api.col.3nsl.fq r3 = (com.amap.api.col.p0003nsl.fq) r3     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L28
            r1.close()     // Catch: java.io.IOException -> L20
            goto L24
        L20:
            r0 = move-exception
            r0.printStackTrace()
        L24:
            return r3
        L25:
            r3 = move-exception
            r0 = r1
            goto L3c
        L28:
            r3 = move-exception
            goto L2e
        L2a:
            r3 = move-exception
            goto L3c
        L2c:
            r3 = move-exception
            r1 = r0
        L2e:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L25
            if (r1 == 0) goto L3b
            r1.close()     // Catch: java.io.IOException -> L37
            goto L3b
        L37:
            r3 = move-exception
            r3.printStackTrace()
        L3b:
            return r0
        L3c:
            if (r0 == 0) goto L46
            r0.close()     // Catch: java.io.IOException -> L42
            goto L46
        L42:
            r0 = move-exception
            r0.printStackTrace()
        L46:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.fz.a(java.lang.String):com.amap.api.col.3nsl.fq");
    }

    public static void a(Context context, fq fqVar) {
        try {
            context.getSharedPreferences("search_history", 0).edit().putString("search_history", a(fqVar)).apply();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static fq a(Context context) {
        try {
            String string = context.getSharedPreferences("search_history", 0).getString("search_history", null);
            if (string != null) {
                return a(string);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return null;
    }

    public static void a(Context context, String str, boolean z) {
        b(context).edit().putBoolean(str, z).apply();
    }

    public static void a(Context context, String str, String str2) {
        b(context).edit().putString(str, str2).apply();
    }

    public static void a(Context context, String str, int i) {
        b(context).edit().putInt(str, i).apply();
    }

    public static void a(Context context, String str, long j) {
        b(context).edit().putLong(str, j).apply();
    }

    public static long a(Context context, String str) {
        return b(context).getLong(str, 0L);
    }
}

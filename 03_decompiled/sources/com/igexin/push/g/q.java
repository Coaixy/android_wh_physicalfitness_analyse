package com.igexin.push.g;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public static final String f6303a = "us";
    public static final String b = "ups";
    public static final String c = "uis";
    public static final String d = "ua";
    public static final String e = "sc";
    public static final String f = "it";
    public static final String g = "logkey2";
    public static final String h = "hwBadgeNum";
    public static final String i = "vivoBadgeNum";
    public static final String j = "oppoBadgeNum";
    public static String k = "idvph";
    public static final String l = "lkm";
    public static final String m = "emgph";
    public static final String n = "secnph";
    private static final String o = "SpUtils";
    private static final String p = "getui_sp";

    /* JADX WARN: Removed duplicated region for block: B:17:0x0083 A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:3:0x000a, B:49:0x002e, B:5:0x0054, B:7:0x005a, B:9:0x0068, B:11:0x0070, B:13:0x0076, B:14:0x007a, B:15:0x007d, B:17:0x0083, B:19:0x0097, B:21:0x009f, B:23:0x00a5, B:24:0x00a9, B:25:0x00ac, B:27:0x00b2, B:29:0x00c6, B:30:0x00c9, B:32:0x00cf, B:34:0x00e4), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b2 A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:3:0x000a, B:49:0x002e, B:5:0x0054, B:7:0x005a, B:9:0x0068, B:11:0x0070, B:13:0x0076, B:14:0x007a, B:15:0x007d, B:17:0x0083, B:19:0x0097, B:21:0x009f, B:23:0x00a5, B:24:0x00a9, B:25:0x00ac, B:27:0x00b2, B:29:0x00c6, B:30:0x00c9, B:32:0x00cf, B:34:0x00e4), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cf A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:3:0x000a, B:49:0x002e, B:5:0x0054, B:7:0x005a, B:9:0x0068, B:11:0x0070, B:13:0x0076, B:14:0x007a, B:15:0x007d, B:17:0x0083, B:19:0x0097, B:21:0x009f, B:23:0x00a5, B:24:0x00a9, B:25:0x00ac, B:27:0x00b2, B:29:0x00c6, B:30:0x00c9, B:32:0x00cf, B:34:0x00e4), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x005a A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:3:0x000a, B:49:0x002e, B:5:0x0054, B:7:0x005a, B:9:0x0068, B:11:0x0070, B:13:0x0076, B:14:0x007a, B:15:0x007d, B:17:0x0083, B:19:0x0097, B:21:0x009f, B:23:0x00a5, B:24:0x00a9, B:25:0x00ac, B:27:0x00b2, B:29:0x00c6, B:30:0x00c9, B:32:0x00cf, B:34:0x00e4), top: B:2:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.content.Context r10, android.content.Intent r11) {
        /*
            java.lang.String r0 = "ua"
            java.lang.String r1 = "uis"
            java.lang.String r2 = "ups"
            java.lang.String r3 = "us"
            java.lang.String r4 = ""
            java.lang.Object r5 = b(r10, r3, r4)     // Catch: java.lang.Throwable -> L51
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L51
            boolean r6 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L51
            if (r6 != 0) goto L54
            java.lang.Class r6 = java.lang.Class.forName(r5)     // Catch: java.lang.Throwable -> L2a
            java.lang.Class<com.igexin.sdk.PushService> r7 = com.igexin.sdk.PushService.class
            boolean r6 = r7.isAssignableFrom(r6)     // Catch: java.lang.Throwable -> L2a
            if (r6 == 0) goto L54
            a(r10, r3, r4)     // Catch: java.lang.Throwable -> L27
            r5 = r4
            goto L54
        L27:
            r5 = move-exception
            r6 = r4
            goto L2e
        L2a:
            r6 = move-exception
            r9 = r6
            r6 = r5
            r5 = r9
        L2e:
            java.lang.String r7 = "SpUtils"
            java.lang.String r8 = r5.toString()     // Catch: java.lang.Throwable -> L51
            com.igexin.c.a.c.a.a(r7, r8)     // Catch: java.lang.Throwable -> L51
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L51
            java.lang.String r8 = "SpUtils|"
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L51
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L51
            r7.append(r5)     // Catch: java.lang.Throwable -> L51
            java.lang.String r5 = r7.toString()     // Catch: java.lang.Throwable -> L51
            r7 = 0
            java.lang.Object[] r7 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> L51
            com.igexin.c.a.c.a.a(r5, r7)     // Catch: java.lang.Throwable -> L51
            r5 = r6
            goto L54
        L51:
            r10 = move-exception
            goto Le8
        L54:
            boolean r6 = r11.hasExtra(r3)     // Catch: java.lang.Throwable -> L51
            if (r6 == 0) goto L7d
            java.lang.String r6 = r11.getStringExtra(r3)     // Catch: java.lang.Throwable -> L51
            java.lang.String r6 = com.igexin.c.b.a.b(r6, r4)     // Catch: java.lang.Throwable -> L51
            boolean r7 = r5.equals(r6)     // Catch: java.lang.Throwable -> L51
            if (r7 != 0) goto L7d
            java.lang.String r7 = com.igexin.push.core.b.ao     // Catch: java.lang.Throwable -> L51
            boolean r7 = r7.equals(r6)     // Catch: java.lang.Throwable -> L51
            if (r7 == 0) goto L7a
            boolean r5 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L51
            if (r5 != 0) goto L7d
            a(r10, r3, r4)     // Catch: java.lang.Throwable -> L51
            goto L7d
        L7a:
            a(r10, r3, r6)     // Catch: java.lang.Throwable -> L51
        L7d:
            boolean r3 = r11.hasExtra(r2)     // Catch: java.lang.Throwable -> L51
            if (r3 == 0) goto Lac
            java.lang.String r3 = r11.getStringExtra(r2)     // Catch: java.lang.Throwable -> L51
            java.lang.String r3 = com.igexin.c.b.a.b(r3, r4)     // Catch: java.lang.Throwable -> L51
            java.lang.Object r5 = b(r10, r2, r4)     // Catch: java.lang.Throwable -> L51
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L51
            boolean r6 = r5.equals(r3)     // Catch: java.lang.Throwable -> L51
            if (r6 != 0) goto Lac
            java.lang.String r6 = com.igexin.push.core.b.ao     // Catch: java.lang.Throwable -> L51
            boolean r6 = r6.equals(r3)     // Catch: java.lang.Throwable -> L51
            if (r6 == 0) goto La9
            boolean r3 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L51
            if (r3 != 0) goto Lac
            a(r10, r2, r4)     // Catch: java.lang.Throwable -> L51
            goto Lac
        La9:
            a(r10, r2, r3)     // Catch: java.lang.Throwable -> L51
        Lac:
            boolean r2 = r11.hasExtra(r1)     // Catch: java.lang.Throwable -> L51
            if (r2 == 0) goto Lc9
            java.lang.Object r2 = b(r10, r1, r4)     // Catch: java.lang.Throwable -> L51
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L51
            java.lang.String r3 = r11.getStringExtra(r1)     // Catch: java.lang.Throwable -> L51
            java.lang.String r3 = com.igexin.c.b.a.b(r3, r4)     // Catch: java.lang.Throwable -> L51
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Throwable -> L51
            if (r2 != 0) goto Lc9
            a(r10, r1, r3)     // Catch: java.lang.Throwable -> L51
        Lc9:
            boolean r1 = r11.hasExtra(r0)     // Catch: java.lang.Throwable -> L51
            if (r1 == 0) goto Le7
            com.igexin.push.core.ServiceManager.getInstance()     // Catch: java.lang.Throwable -> L51
            java.lang.String r1 = com.igexin.push.core.ServiceManager.d(r10)     // Catch: java.lang.Throwable -> L51
            java.lang.String r11 = r11.getStringExtra(r0)     // Catch: java.lang.Throwable -> L51
            java.lang.String r11 = com.igexin.c.b.a.b(r11, r4)     // Catch: java.lang.Throwable -> L51
            boolean r1 = r1.equals(r11)     // Catch: java.lang.Throwable -> L51
            if (r1 != 0) goto Le7
            a(r10, r0, r11)     // Catch: java.lang.Throwable -> L51
        Le7:
            return
        Le8:
            com.igexin.c.a.c.a.a(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.g.q.a(android.content.Context, android.content.Intent):void");
    }

    public static Object b(Context context, String str, Object obj) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(p, 0);
        return obj instanceof String ? sharedPreferences.getString(str, (String) obj) : obj instanceof Integer ? Integer.valueOf(sharedPreferences.getInt(str, ((Integer) obj).intValue())) : obj instanceof Boolean ? Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) obj).booleanValue())) : obj instanceof Float ? Float.valueOf(sharedPreferences.getFloat(str, ((Float) obj).floatValue())) : obj instanceof Long ? Long.valueOf(sharedPreferences.getLong(str, ((Long) obj).longValue())) : obj;
    }

    public static void a(Context context, String str, Object obj) {
        SharedPreferences.Editor edit = context.getApplicationContext().getSharedPreferences(p, 0).edit();
        if (obj instanceof String) {
            edit.putString(str, (String) obj);
        } else if (obj instanceof Integer) {
            edit.putInt(str, ((Integer) obj).intValue());
        } else if (obj instanceof Boolean) {
            edit.putBoolean(str, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Float) {
            edit.putFloat(str, ((Float) obj).floatValue());
        } else if (obj instanceof Long) {
            edit.putLong(str, ((Long) obj).longValue());
        }
        edit.apply();
    }

    public static boolean a(Context context) {
        try {
            String str = (String) b(context, f6303a, "");
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Class.forName(str);
            return true;
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(o, e2.toString());
            com.igexin.c.a.c.a.a("SpUtils|" + e2.toString(), new Object[0]);
            return false;
        }
    }
}

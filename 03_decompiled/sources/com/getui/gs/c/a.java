package com.getui.gs.c;

import android.content.Context;
import com.getui.gs.a.d;
import com.getui.gs.c.a.a;
import com.getui.gs.h.b;
import com.getui.gtc.server.ServerManager;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static final Map<String, String> f4573a = new HashMap();

    public static int a(String str, int i) {
        try {
            Map<String, String> map = f4573a;
            if (map.containsKey(str)) {
                return Integer.parseInt(map.get(str));
            }
        } catch (Throwable th) {
            b.a.f4600a.f4599a.e(th);
        }
        return i;
    }

    public static long a(String str, long j) {
        try {
            Map<String, String> map = f4573a;
            if (map.containsKey(str)) {
                return Long.parseLong(map.get(str)) * 1000;
            }
        } catch (Throwable th) {
            b.a.f4600a.f4599a.e(th);
        }
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> T a(java.lang.String r2, T r3) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L13
            if (r0 != 0) goto L3c
            boolean r0 = r3 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L15
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.Throwable -> L13
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L13
            goto L3d
        L13:
            r2 = move-exception
            goto L41
        L15:
            boolean r0 = r3 instanceof java.lang.Long     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L22
            long r0 = java.lang.Long.parseLong(r2)     // Catch: java.lang.Throwable -> L13
            java.lang.Long r2 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L13
            goto L3d
        L22:
            boolean r0 = r3 instanceof java.lang.Float     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L2f
            float r2 = java.lang.Float.parseFloat(r2)     // Catch: java.lang.Throwable -> L13
            java.lang.Float r2 = java.lang.Float.valueOf(r2)     // Catch: java.lang.Throwable -> L13
            goto L3d
        L2f:
            boolean r0 = r3 instanceof java.lang.Double     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L3c
            double r0 = java.lang.Double.parseDouble(r2)     // Catch: java.lang.Throwable -> L13
            java.lang.Double r2 = java.lang.Double.valueOf(r0)     // Catch: java.lang.Throwable -> L13
            goto L3d
        L3c:
            r2 = 0
        L3d:
            if (r2 != 0) goto L40
            return r3
        L40:
            return r2
        L41:
            r2.printStackTrace()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gs.c.a.a(java.lang.String, java.lang.Object):java.lang.Object");
    }

    public static String a(String str, String str2) {
        try {
            Map<String, String> map = f4573a;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        } catch (Throwable th) {
            b.a.f4600a.f4599a.e(th);
        }
        return str2;
    }

    public static void a(Context context) {
        final String server = ServerManager.getServer("ido.cs");
        a.C0388a c0388a = new a.C0388a();
        c0388a.f4576a.b("GS-IDO");
        c0388a.f4576a.a(String.format("%s/api.php?format=json&t=1", server));
        c0388a.f4576a.c(d.d());
        c0388a.f4576a.f("GSIDO-1.4.12.0");
        c0388a.f4576a.d(d.f());
        com.getui.gs.c.a.a aVar = new com.getui.gs.c.a.a(c0388a, (byte) 0);
        aVar.f4575a.i(new com.getui.gs.c.a.b() { // from class: com.getui.gs.c.a.1
            @Override // com.getui.gs.c.a.b
            public final void a(Exception exc) {
                if ((exc.getCause() instanceof IOException) && ServerManager.switchServer("ido.cs", server)) {
                    a.a(d.a());
                }
            }

            @Override // com.getui.gs.c.a.b
            public final void a(Map<String, String> map) {
                if (map != null) {
                    a.f4573a.clear();
                    a.f4573a.putAll(map);
                }
            }
        }.b);
        Map<String, String> a2 = com.getui.gtc.dyc.b.a.a(context, aVar.f4575a);
        if (a2 != null) {
            Map<String, String> map = f4573a;
            map.clear();
            map.putAll(a2);
        }
    }

    public static boolean a(String str, boolean z) {
        try {
            Map<String, String> map = f4573a;
            if (map.containsKey(str)) {
                return Boolean.parseBoolean(map.get(str));
            }
        } catch (Throwable th) {
            b.a.f4600a.f4599a.e(th);
        }
        return z;
    }
}

package cn.fly.verify.pure.core;

import android.text.TextUtils;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class b {
    public static int a(String str) {
        if ("CMCC".equals(str)) {
            return 1;
        }
        if ("CUCC".equals(str)) {
            return 2;
        }
        return "CTCC".equals(str) ? 4 : 5;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static cn.fly.verify.pure.core.a b(java.lang.String r11) {
        /*
            java.util.HashMap r0 = cn.fly.verify.util.f.a()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "appId_"
            r2.append(r3)
            int r3 = a(r11)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.Object r2 = r0.get(r2)
            r5 = r2
            java.lang.String r5 = (java.lang.String) r5
            boolean r2 = android.text.TextUtils.isEmpty(r5)
            if (r2 == 0) goto L2b
            return r1
        L2b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "secret_"
            r2.append(r3)
            int r3 = a(r11)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.Object r2 = r0.get(r2)
            r6 = r2
            java.lang.String r6 = (java.lang.String) r6
            boolean r2 = android.text.TextUtils.isEmpty(r6)
            if (r2 == 0) goto L4e
            return r1
        L4e:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "multiFlag_"
            r2.append(r3)
            int r4 = a(r11)
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            boolean r2 = r0.containsKey(r2)
            if (r2 == 0) goto L8a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8a
            r2.<init>()     // Catch: java.lang.Throwable -> L8a
            r2.append(r3)     // Catch: java.lang.Throwable -> L8a
            int r3 = a(r11)     // Catch: java.lang.Throwable -> L8a
            r2.append(r3)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L8a
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.Throwable -> L8a
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.Throwable -> L8a
        L88:
            r8 = r2
            goto L8c
        L8a:
            r2 = 0
            goto L88
        L8c:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "channel_"
            r2.append(r3)
            int r4 = a(r11)
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            boolean r2 = r0.containsKey(r2)
            if (r2 == 0) goto Lcc
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lcc
            r2.<init>()     // Catch: java.lang.Throwable -> Lcc
            r2.append(r3)     // Catch: java.lang.Throwable -> Lcc
            int r3 = a(r11)     // Catch: java.lang.Throwable -> Lcc
            r2.append(r3)     // Catch: java.lang.Throwable -> Lcc
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> Lcc
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> Lcc
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.Throwable -> Lcc
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.Throwable -> Lcc
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> Lcc
            r9 = r2
            goto Lcd
        Lcc:
            r9 = r1
        Lcd:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "channelAccount_"
            r2.append(r3)
            int r4 = a(r11)
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            boolean r2 = r0.containsKey(r2)
            if (r2 == 0) goto L103
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L103
            r2.<init>()     // Catch: java.lang.Throwable -> L103
            r2.append(r3)     // Catch: java.lang.Throwable -> L103
            int r3 = a(r11)     // Catch: java.lang.Throwable -> L103
            r2.append(r3)     // Catch: java.lang.Throwable -> L103
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L103
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L103
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L103
            r10 = r0
            goto L104
        L103:
            r10 = r1
        L104:
            cn.fly.verify.pure.core.a r0 = new cn.fly.verify.pure.core.a
            r7 = 0
            r3 = r0
            r4 = r11
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.verify.pure.core.b.b(java.lang.String):cn.fly.verify.pure.core.a");
    }

    public static String a(int i) {
        return i == 1 ? "CMCC" : i == 2 ? "CUCC" : i == 4 ? "CTCC" : "UNKNOWN";
    }

    public static HashMap<String, a> a() {
        if (!new File(cn.fly.verify.util.a.c().getFilesDir(), ".preverfy_xhs").exists()) {
            return null;
        }
        long f = cn.fly.verify.util.f.f();
        if (System.currentTimeMillis() > f) {
            cn.fly.verify.util.f.a((HashMap) null);
            if (f > 0) {
                cn.fly.verify.e.a().b("[FlyVerify] ==>%s", "file config expire");
            }
            return null;
        }
        HashMap<String, a> hashMap = new HashMap<>();
        a b = b("CMCC");
        if (b != null) {
            hashMap.put("CMCC", b);
        }
        a b2 = b("CUCC");
        if (b2 != null) {
            hashMap.put("CUCC", b2);
        }
        a b3 = b("CTCC");
        if (b3 != null) {
            hashMap.put("CTCC", b3);
        }
        return hashMap;
    }

    public static void a(HashMap<String, a> hashMap) {
        HashMap hashMap2 = new HashMap();
        Iterator<Map.Entry<String, a>> it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            a value = it.next().getValue();
            hashMap2.put("appId_" + a(value.f1619a), value.b);
            hashMap2.put("secret_" + a(value.f1619a), value.c);
            hashMap2.put("multiFlag_" + a(value.f1619a), String.valueOf(value.f()));
            if (value.g() != null) {
                hashMap2.put("channel_" + a(value.f1619a), String.valueOf(value.g()));
            }
            if (!TextUtils.isEmpty(value.h())) {
                hashMap2.put("channelAccount_" + a(value.f1619a), String.valueOf(value.h()));
            }
        }
        cn.fly.verify.util.f.a(hashMap2);
        cn.fly.verify.util.f.a(System.currentTimeMillis() + 600000);
    }
}

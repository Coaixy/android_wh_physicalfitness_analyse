package com.geetest.mobinfo;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    private static String[] f4553a = {"com.bly.dkplat", "com.lbe.parallel", "com.excelliance.dualaid", "com.lody.virtual", "com.qihoo.magic"};

    public static JSONObject a(Context context, String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, a(context) + "");
            jSONObject.put(str2, a() + "");
            jSONObject.put(str3, "false");
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static boolean a(Context context) {
        try {
            String path = context.getFilesDir().getPath();
            for (String str : f4553a) {
                if (path.contains(str)) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(3:4|5|(4:7|8|(2:10|(3:14|15|16)(2:12|13))|21))|22|23) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean a() {
        /*
            r0 = 0
            r1 = 0
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L36
            java.io.FileReader r3 = new java.io.FileReader     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L36
            java.lang.String r4 = "/proc/self/maps"
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L36
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L36
        Le:
            java.lang.String r1 = r2.readLine()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2d
            if (r1 == 0) goto L39
            java.lang.String[] r3 = com.geetest.mobinfo.q.f4553a     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2d
            int r4 = r3.length     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2d
            r5 = r0
        L18:
            if (r5 >= r4) goto Le
            r6 = r3[r5]     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2d
            boolean r6 = r1.contains(r6)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2d
            if (r6 == 0) goto L27
            r2.close()     // Catch: java.io.IOException -> L25
        L25:
            r0 = 1
            return r0
        L27:
            int r5 = r5 + 1
            goto L18
        L2a:
            r0 = move-exception
            r1 = r2
            goto L30
        L2d:
            r1 = r2
            goto L36
        L2f:
            r0 = move-exception
        L30:
            if (r1 == 0) goto L35
            r1.close()     // Catch: java.io.IOException -> L35
        L35:
            throw r0
        L36:
            if (r1 == 0) goto L3c
            r2 = r1
        L39:
            r2.close()     // Catch: java.io.IOException -> L3c
        L3c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geetest.mobinfo.q.a():boolean");
    }
}

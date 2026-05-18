package com.byazt.fa;

import android.content.Context;
import com.byazt.jt.mi;
import java.util.LinkedHashMap;

@com.byazt.od.st(st = {0, 1, 1205, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public static void st(Context context, int i, String str, int i2) {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (i == 1) {
                linkedHashMap.put(st(i2), str);
            }
            l.ix("MultiProcessFileUtils", "saveData = ".concat(String.valueOf(str)));
            if (mi.st().st(i2).k() != null) {
                mi.st().st(i2).k().st(context, linkedHashMap);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String st(android.content.Context r2, int r3, int r4) {
        /*
            java.lang.String r0 = ""
            r1 = 1
            if (r3 == r1) goto L6
            goto L29
        L6:
            com.byazt.jt.mi r3 = com.byazt.jt.mi.st()     // Catch: java.lang.Exception -> L29
            com.byazt.jt.eb r3 = r3.st(r4)     // Catch: java.lang.Exception -> L29
            com.byazt.jt.ix r3 = r3.k()     // Catch: java.lang.Exception -> L29
            if (r3 == 0) goto L29
            com.byazt.jt.mi r3 = com.byazt.jt.mi.st()     // Catch: java.lang.Exception -> L29
            com.byazt.jt.eb r3 = r3.st(r4)     // Catch: java.lang.Exception -> L29
            com.byazt.jt.ix r3 = r3.k()     // Catch: java.lang.Exception -> L29
            java.lang.String r4 = st(r4)     // Catch: java.lang.Exception -> L29
            java.lang.String r2 = r3.st(r2, r4, r0)     // Catch: java.lang.Exception -> L29
            goto L2a
        L29:
            r2 = r0
        L2a:
            boolean r3 = r2 instanceof java.lang.String
            if (r3 == 0) goto L32
            java.lang.String r0 = java.lang.String.valueOf(r2)
        L32:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.fa.k.st(android.content.Context, int, int):java.lang.String");
    }

    private static String st(int i) {
        return "tnc_config".concat(String.valueOf(i));
    }
}

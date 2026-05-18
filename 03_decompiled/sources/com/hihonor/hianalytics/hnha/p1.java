package com.hihonor.hianalytics.hnha;

import android.text.TextUtils;
import android.util.Pair;
import com.hihonor.hianalytics.util.SystemUtils;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class p1 {

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5111a;

        static {
            int[] iArr = new int[t0.values().length];
            f5111a = iArr;
            try {
                iArr[t0.SN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5111a[t0.IMEI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5111a[t0.UDID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static f1 a(String str, String str2, List<e1> list) {
        f1 f1Var = new f1();
        a(f1Var, str, str2, list);
        return f1Var;
    }

    public static i1 a(String str, String str2, String str3, String str4, JSONObject jSONObject) {
        i1 i1Var = new i1();
        if (SystemUtils.m()) {
            i1Var.a(str);
        }
        i1Var.b(g.a(str2));
        i1Var.e(str2);
        i1Var.c(str4);
        i1Var.a(jSONObject);
        i1Var.d("hi" + str3 + "qrt");
        return i1Var;
    }

    public static j1 a(String str, String str2, String str3) {
        j1 j1Var = new j1();
        if (TextUtils.isEmpty(str3)) {
            str3 = g.d();
        }
        a(j1Var, str2, str, str3);
        return j1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void a(com.hihonor.hianalytics.hnha.f1 r8, java.lang.String r9, java.lang.String r10, java.util.List<com.hihonor.hianalytics.hnha.e1> r11) {
        /*
            if (r8 != 0) goto L3
            return
        L3:
            com.hihonor.hianalytics.hnha.v0 r0 = com.hihonor.hianalytics.hnha.v0.a()
            java.lang.String r0 = r0.a(r9, r10)
            com.hihonor.hianalytics.hnha.v0 r1 = com.hihonor.hianalytics.hnha.v0.a()
            com.hihonor.hianalytics.hnha.s0 r1 = r1.c(r9, r10)
            com.hihonor.hianalytics.hnha.t0 r2 = r1.a()
            int[] r3 = com.hihonor.hianalytics.hnha.p1.a.f5111a
            int r2 = r2.ordinal()
            r2 = r3[r2]
            r3 = 1
            java.lang.String r4 = ""
            if (r2 == r3) goto L3c
            r3 = 2
            if (r2 == r3) goto L36
            r3 = 3
            if (r2 == r3) goto L2e
            r1 = r4
            r2 = r1
        L2c:
            r3 = r2
            goto L43
        L2e:
            java.lang.String r1 = r1.b()
            r2 = r1
            r1 = r4
            r3 = r1
            goto L43
        L36:
            java.lang.String r1 = r1.b()
            r2 = r4
            goto L2c
        L3c:
            java.lang.String r1 = r1.b()
            r3 = r1
            r1 = r4
            r2 = r1
        L43:
            r8.b(r0)
            boolean r0 = com.hihonor.hianalytics.hnha.h.k(r9, r10)
            java.lang.String r5 = com.hihonor.hianalytics.hnha.h.a(r9, r10)
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 == 0) goto Lad
            if (r0 == 0) goto Lb0
            java.lang.String r5 = com.hihonor.hianalytics.hnha.h.f(r9, r10)
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            java.lang.String r7 = "global_v2"
            if (r6 == 0) goto L69
            java.lang.String r5 = com.hihonor.hianalytics.util.p.a(r7, r9, r4)
            com.hihonor.hianalytics.hnha.h.a(r5, r9, r10)
        L69:
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 == 0) goto Lad
            java.lang.String r0 = com.hihonor.hianalytics.hnha.g.a(r0)
            boolean r5 = android.text.TextUtils.isEmpty(r0)
            if (r5 == 0) goto Laf
            java.lang.String r0 = "uuid"
            java.lang.String r5 = com.hihonor.hianalytics.util.p.a(r7, r0, r4)
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 == 0) goto La2
            java.util.UUID r5 = java.util.UUID.randomUUID()
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "-"
            java.lang.String r4 = r5.replace(r6, r4)
            com.hihonor.hianalytics.hnha.x0 r5 = com.hihonor.hianalytics.hnha.x0.c()
            com.hihonor.hianalytics.hnha.b1 r5 = r5.b()
            r5.j(r4)
            com.hihonor.hianalytics.util.p.b(r7, r0, r4)
            goto Lb0
        La2:
            com.hihonor.hianalytics.hnha.x0 r0 = com.hihonor.hianalytics.hnha.x0.c()
            com.hihonor.hianalytics.hnha.b1 r0 = r0.b()
            r0.j(r5)
        Lad:
            r4 = r5
            goto Lb0
        Laf:
            r4 = r0
        Lb0:
            r8.j(r4)
            r8.d(r1)
            com.hihonor.hianalytics.hnha.v0 r0 = com.hihonor.hianalytics.hnha.v0.a()
            java.lang.String r0 = r0.g(r9, r10)
            r8.e(r0)
            com.hihonor.hianalytics.hnha.v0 r0 = com.hihonor.hianalytics.hnha.v0.a()
            java.lang.String r0 = r0.d(r9, r10)
            r8.c(r0)
            java.lang.String r10 = com.hihonor.hianalytics.hnha.h.j(r9, r10)
            r8.h(r2)
            r8.g(r3)
            r8.i(r10)
            java.lang.String r9 = com.hihonor.hianalytics.hnha.h.a(r9)
            r8.a(r9)
            if (r11 != 0) goto Le4
            r9 = 0
            goto Le8
        Le4:
            int r9 = r11.size()
        Le8:
            if (r9 <= 0) goto Lf1
            java.lang.String r9 = com.hihonor.hianalytics.util.SystemUtils.getProcessName()
            r8.f(r9)
        Lf1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.hianalytics.hnha.p1.a(com.hihonor.hianalytics.hnha.f1, java.lang.String, java.lang.String, java.util.List):void");
    }

    private static void a(j1 j1Var, String str, String str2, String str3) {
        j1Var.g(g.m());
        Pair<String, String> f = v0.a().f(str2, str);
        j1Var.k(com.hihonor.hianalytics.util.j.b());
        j1Var.h((String) f.first);
        j1Var.i((String) f.second);
        j1Var.j(g.p());
        j1Var.b(str3);
        j1Var.c(v0.a().b(str2, str));
        j1Var.f(v0.a().e(str2, str));
        j1Var.e(h.f(str2));
        j1Var.a(h.b(str2));
        j1Var.d(h.e(str2));
    }
}

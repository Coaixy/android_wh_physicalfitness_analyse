package com.getui.gs.a;

import android.content.Context;
import android.text.TextUtils;
import com.getui.gs.b.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static int f4569a = 0;
    public static long b = System.currentTimeMillis();
    private static Context c = null;
    private static String d = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQC9PkwyShdEmTYQE+KFGBlkzQLIzZlsHsltb6ROW96w18U+YTBcoQ6cDxKMHc1c1fbqHM2b2LRrC9q78ZaC4MeYXzFRl2MYU3d+0Qz++xiv31Y+idvmHUN2MXrmo5cfvuwI65t6F883fehNstbdCW2QFDS3jXkrY4DinRf4VGokdwIDAQAB";
    private static String e = "6f4f57c3777e3f4364f440e72b26ff2e";
    private static String f = "";
    private static volatile String g = "";
    private static String h = "";
    private static String i = "";
    private static String j = "";
    private static int k = -1;
    private static String l = "";

    public static Context a() {
        return c;
    }

    public static String b() {
        return d;
    }

    public static String c() {
        return e;
    }

    public static String d() {
        String str = f;
        return str == null ? "" : str;
    }

    public static String e() {
        String str = g;
        return str == null ? "" : str;
    }

    public static String f() {
        e eVar;
        eVar = e.a.f4572a;
        String a2 = eVar.f4571a.a(55, "");
        return TextUtils.isEmpty(a2) ? e() : a2;
    }

    public static String g() {
        String str = j;
        return str == null ? "" : str;
    }

    public static String h() {
        String str = i;
        return str == null ? "" : str;
    }

    public static String i() {
        String str = h;
        return str == null ? "" : str;
    }

    public static String j() {
        String str = "GSIDO-1.4.12.0";
        if (!TextUtils.isEmpty(l)) {
            str = "GSIDO-1.4.12.0," + l;
        }
        return str == null ? "" : str;
    }

    public static int k() {
        return k;
    }

    public static String l() {
        e eVar;
        eVar = e.a.f4572a;
        return eVar.f4571a.a(52, "");
    }

    public static String m() {
        return TextUtils.isEmpty(l()) ? "0" : "1";
    }

    public static String n() {
        e eVar;
        eVar = e.a.f4572a;
        return eVar.f4571a.a(53, "");
    }

    public static void a(Context context) {
        c = context.getApplicationContext();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v14 java.lang.String, still in use, count: 2, list:
          (r3v14 java.lang.String) from 0x007a: INVOKE (r3v14 java.lang.String) STATIC call: android.text.TextUtils.isEmpty(java.lang.CharSequence):boolean A[MD:(java.lang.CharSequence):boolean (c), WRAPPED]
          (r3v14 java.lang.String) from 0x0071: PHI (r3v20 java.lang.String) = (r3v14 java.lang.String) binds: [B:47:0x007e] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:125)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public static void b(android.content.Context r6) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gs.a.d.b(android.content.Context):void");
    }

    public static void a(String str) {
        g = str;
    }
}

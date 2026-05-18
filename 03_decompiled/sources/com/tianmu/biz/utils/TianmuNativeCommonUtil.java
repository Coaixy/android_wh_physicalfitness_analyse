package com.tianmu.biz.utils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class TianmuNativeCommonUtil {
    private static boolean isLoad = true;

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private static TianmuNativeCommonUtil f10376a = new TianmuNativeCommonUtil();
    }

    static {
        try {
            System.loadLibrary("native-tianmu-common");
        } catch (Throwable unused) {
            isLoad = false;
        }
    }

    private TianmuNativeCommonUtil() {
    }

    private native String A();

    private native String AA();

    private native String Ab();

    private native String B();

    private native String C();

    private native String Ca();

    public static TianmuNativeCommonUtil J() {
        return b.f10376a;
    }

    private native String a();

    private native String aa();

    private native String aaa();

    private native String aab();

    private native String aac();

    private native String aad();

    private native String aae();

    private native String aaf();

    private native String aag();

    private native String ab();

    private native String ad();

    private native String ae();

    private native String af();

    private native String b();

    private native String bb();

    private native String c();

    private native String d();

    private native String e();

    private native String f();

    private native String g();

    private native String h();

    public String D() {
        if (!isLoad) {
            return "";
        }
        try {
            return aac();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String E() {
        if (!isLoad) {
            return "";
        }
        try {
            return aaa();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String F() {
        if (!isLoad) {
            return "";
        }
        try {
            return A();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String G() {
        if (!isLoad) {
            return "";
        }
        try {
            return Ca();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String H() {
        if (!isLoad) {
            return "";
        }
        try {
            return Ab();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String I() {
        if (!isLoad) {
            return "";
        }
        try {
            return bb();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String i() {
        if (!isLoad) {
            return "";
        }
        try {
            return B();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String j() {
        if (!isLoad) {
            return "";
        }
        try {
            return C();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String k() {
        if (!isLoad) {
            return "";
        }
        try {
            return aag();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String l() {
        if (!isLoad) {
            return "";
        }
        try {
            return aaf();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String m() {
        if (!isLoad) {
            return "";
        }
        try {
            return b();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String n() {
        if (!isLoad) {
            return "";
        }
        try {
            return a();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String o() {
        if (!isLoad) {
            return "";
        }
        try {
            return c();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String p() {
        if (!isLoad) {
            return "";
        }
        try {
            return d();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String q() {
        return !isLoad ? "" : h();
    }

    public String r() {
        return !isLoad ? "" : g();
    }

    public String s() {
        if (!isLoad) {
            return "";
        }
        try {
            return ad();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String t() {
        if (!isLoad) {
            return "";
        }
        try {
            return e();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String u() {
        if (!isLoad) {
            return "";
        }
        try {
            return ae();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String v() {
        if (!isLoad) {
            return "";
        }
        try {
            return f();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String w() {
        if (!isLoad) {
            return "";
        }
        try {
            return af();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String x() {
        if (!isLoad) {
            return "";
        }
        try {
            return aab();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String y() {
        if (!isLoad) {
            return "";
        }
        try {
            return aae();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String z() {
        if (!isLoad) {
            return "";
        }
        try {
            return aad();
        } catch (Throwable unused) {
            return "";
        }
    }
}

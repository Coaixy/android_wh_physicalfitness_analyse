package com.amap.api.col.p0003nsl;

@of(a = "update_item")
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class bm {

    @og(a = "localPath", b = 6)
    protected String h;

    @og(a = "mCompleteCode", b = 2)
    protected int j;

    @og(a = "mState", b = 2)
    public int l;

    /* renamed from: a, reason: collision with root package name */
    @og(a = "title", b = 6)
    protected String f2491a = null;

    @og(a = "url", b = 6)
    protected String b = null;

    @og(a = "mAdcode", b = 6)
    protected String c = null;

    @og(a = "fileName", b = 6)
    protected String d = null;

    @og(a = "version", b = 6)
    protected String e = "";

    @og(a = "lLocalLength", b = 5)
    protected long f = 0;

    @og(a = "lRemoteLength", b = 5)
    protected long g = 0;

    @og(a = "isProvince", b = 2)
    protected int i = 0;

    @og(a = "mCityCode", b = 6)
    protected String k = "";

    @og(a = "mPinyin", b = 6)
    public String m = "";

    public final String c() {
        return this.f2491a;
    }

    public final String d() {
        return this.e;
    }

    public final String e() {
        return this.c;
    }

    public final String f() {
        return this.b;
    }

    public final int g() {
        return this.j;
    }

    public final String h() {
        return this.m;
    }

    public static String e(String str) {
        return "mAdcode='" + str + "'";
    }

    public static String f(String str) {
        return "mPinyin='" + str + "'";
    }

    public final void c(String str) {
        this.c = str;
    }

    public final void d(String str) {
        this.k = str;
    }
}

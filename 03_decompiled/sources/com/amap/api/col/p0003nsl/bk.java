package com.amap.api.col.p0003nsl;

@of(a = "update_item_download_info")
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class bk {

    /* renamed from: a, reason: collision with root package name */
    @og(a = "mAdcode", b = 6)
    private String f2489a;

    @og(a = "fileLength", b = 5)
    private long b;

    @og(a = "splitter", b = 2)
    private int c;

    @og(a = "startPos", b = 5)
    private long d;

    @og(a = "endPos", b = 5)
    private long e;

    public bk() {
        this.f2489a = "";
        this.b = 0L;
        this.c = 0;
        this.d = 0L;
        this.e = 0L;
    }

    public static String a(String str) {
        return "mAdcode='" + str + "'";
    }

    public bk(String str, long j, int i, long j2, long j3) {
        this.f2489a = str;
        this.b = j;
        this.c = i;
        this.d = j2;
        this.e = j3;
    }
}

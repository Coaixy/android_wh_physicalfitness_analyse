package com.opos.mobad.model.c;

import com.opos.mobad.b.a.d;
import com.opos.mobad.model.data.InstantData;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d extends a {

    /* renamed from: a, reason: collision with root package name */
    public static final String f8507a = com.opos.cmn.an.b.b.a("b3Bwb19hZHg=");
    public static final String b = com.opos.cmn.an.b.b.a("b3Bwb19mZWVk");
    public static final String c = com.opos.cmn.an.b.b.a("b3Bwb19jcGQ=");
    private int d;
    private String e;
    private List<com.opos.mobad.b.a.b> f;
    private long g;
    private String h;
    private InstantData i;
    private int j;
    private int k;
    private int l;
    private boolean m;
    private int n;
    private boolean o;
    private com.opos.mobad.b.a.d p;
    private boolean q;
    private int r;
    private int s;
    private int t;
    private String u;
    private String v;
    private String w;

    /* renamed from: com.opos.mobad.model.c.d$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8508a;

        static {
            int[] iArr = new int[d.b.values().length];
            f8508a = iArr;
            try {
                iArr[d.b.NO_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8508a[d.b.GAME_BOX_BANNER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8508a[d.b.GAME_BOX_INTERSTITIAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public d() {
        this.o = true;
        this.q = false;
        this.r = 0;
        this.s = 0;
        this.t = 0;
    }

    private int a(d.b bVar) {
        int i;
        if (bVar == null || (i = AnonymousClass1.f8508a[bVar.ordinal()]) == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }

    public int b() {
        return this.r;
    }

    public com.opos.mobad.b.a.d c() {
        return this.p;
    }

    public boolean d() {
        return this.o;
    }

    public int e() {
        return this.n;
    }

    public int f() {
        return this.d;
    }

    public String g() {
        return this.e;
    }

    public List<com.opos.mobad.b.a.b> h() {
        return this.f;
    }

    public long i() {
        return this.g;
    }

    public String j() {
        return this.h;
    }

    public InstantData k() {
        return this.i;
    }

    public int l() {
        return this.j;
    }

    public int m() {
        return this.k;
    }

    public int n() {
        return this.l;
    }

    public boolean o() {
        return this.m;
    }

    public boolean p() {
        return (this.s & 1) == 1;
    }

    public boolean q() {
        return this.t == 1;
    }

    public String r() {
        return this.u;
    }

    public String s() {
        return this.v;
    }

    public String t() {
        return this.w;
    }

    public String toString() {
        return "FetchAdResponse{code=" + this.d + ", msg='" + this.e + "', requestInterval='" + this.j + "', adEntityList=" + this.f + ", expireTime=" + this.g + ", respId='" + this.h + "', instantIdsEntity=" + this.i + ", dispatchMode=" + this.k + ", gameBoxType=" + this.l + "', customSkip=" + this.m + "', cacheNum=" + this.r + "', recordShowEvent=" + this.o + "', cmType=" + this.s + "', strategyState=" + this.t + "', clkScore='" + this.w + "'}";
    }

    public d(com.opos.mobad.b.a.d dVar) {
        this(dVar, null, 0L);
    }

    public void a(int i) {
        this.d = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public d(com.opos.mobad.b.a.d r7, java.util.List<com.opos.mobad.b.a.b> r8, long r9) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.model.c.d.<init>(com.opos.mobad.b.a.d, java.util.List, long):void");
    }

    public void a(String str) {
        this.e = str;
    }

    public boolean a() {
        return this.q;
    }
}

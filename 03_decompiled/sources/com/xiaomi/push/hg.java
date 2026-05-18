package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class hg implements hr<hg, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public int f720a;

    /* renamed from: a, reason: collision with other field name */
    public long f721a;

    /* renamed from: a, reason: collision with other field name */
    public gu f722a;

    /* renamed from: a, reason: collision with other field name */
    public gv f723a;

    /* renamed from: a, reason: collision with other field name */
    public String f724a;

    /* renamed from: a, reason: collision with other field name */
    public Map<String, String> f726a;

    /* renamed from: b, reason: collision with other field name */
    public int f728b;

    /* renamed from: b, reason: collision with other field name */
    public long f729b;

    /* renamed from: b, reason: collision with other field name */
    public String f730b;

    /* renamed from: c, reason: collision with other field name */
    public int f732c;

    /* renamed from: c, reason: collision with other field name */
    public String f733c;

    /* renamed from: d, reason: collision with other field name */
    public String f735d;

    /* renamed from: e, reason: collision with other field name */
    public String f736e;

    /* renamed from: f, reason: collision with other field name */
    public String f737f;

    /* renamed from: g, reason: collision with other field name */
    public String f738g;

    /* renamed from: h, reason: collision with other field name */
    public String f739h;

    /* renamed from: i, reason: collision with other field name */
    public String f740i;

    /* renamed from: j, reason: collision with other field name */
    public String f741j;

    /* renamed from: k, reason: collision with other field name */
    public String f742k;

    /* renamed from: l, reason: collision with other field name */
    public String f743l;

    /* renamed from: m, reason: collision with other field name */
    public String f744m;

    /* renamed from: n, reason: collision with other field name */
    public String f745n;

    /* renamed from: o, reason: collision with other field name */
    public String f746o;

    /* renamed from: p, reason: collision with other field name */
    public String f747p;

    /* renamed from: q, reason: collision with other field name */
    public String f748q;

    /* renamed from: r, reason: collision with other field name */
    public String f749r;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f719a = new ig("XmPushActionRegistration");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12260a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 12, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 11, 5);
    private static final hy f = new hy("", (byte) 11, 6);
    private static final hy g = new hy("", (byte) 11, 7);
    private static final hy h = new hy("", (byte) 11, 8);
    private static final hy i = new hy("", (byte) 11, 9);
    private static final hy j = new hy("", (byte) 11, 10);
    private static final hy k = new hy("", (byte) 11, 11);
    private static final hy l = new hy("", (byte) 11, 12);
    private static final hy m = new hy("", (byte) 8, 13);
    private static final hy n = new hy("", (byte) 8, 14);
    private static final hy o = new hy("", (byte) 11, 15);
    private static final hy p = new hy("", (byte) 11, 16);
    private static final hy q = new hy("", (byte) 11, 17);
    private static final hy r = new hy("", (byte) 11, 18);
    private static final hy s = new hy("", (byte) 8, 19);
    private static final hy t = new hy("", (byte) 8, 20);
    private static final hy u = new hy("", (byte) 2, 21);
    private static final hy v = new hy("", (byte) 10, 22);
    private static final hy w = new hy("", (byte) 10, 23);
    private static final hy x = new hy("", (byte) 11, 24);
    private static final hy y = new hy("", (byte) 11, 25);
    private static final hy z = new hy("", (byte) 2, 26);
    private static final hy A = new hy("", (byte) 13, 100);
    private static final hy B = new hy("", (byte) 2, 101);
    private static final hy C = new hy("", (byte) 11, 102);

    /* renamed from: a, reason: collision with other field name */
    private BitSet f725a = new BitSet(8);

    /* renamed from: a, reason: collision with other field name */
    public boolean f727a = true;

    /* renamed from: c, reason: collision with other field name */
    public boolean f734c = false;

    /* renamed from: b, reason: collision with other field name */
    public boolean f731b = false;

    public boolean A() {
        return this.f726a != null;
    }

    public boolean B() {
        return this.f725a.get(7);
    }

    public boolean C() {
        return this.f749r != null;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hg hgVar) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        int a10;
        int a11;
        int a12;
        int a13;
        int a14;
        int a15;
        int a16;
        int a17;
        int a18;
        int a19;
        int a20;
        int a21;
        int a22;
        int a23;
        int a24;
        int a25;
        int a26;
        int a27;
        int a28;
        int a29;
        int a30;
        if (!getClass().equals(hgVar.getClass())) {
            return getClass().getName().compareTo(hgVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m637a()).compareTo(Boolean.valueOf(hgVar.m637a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m637a() && (a30 = hs.a(this.f724a, hgVar.f724a)) != 0) {
            return a30;
        }
        int compareTo2 = Boolean.valueOf(m639b()).compareTo(Boolean.valueOf(hgVar.m639b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m639b() && (a29 = hs.a(this.f723a, hgVar.f723a)) != 0) {
            return a29;
        }
        int compareTo3 = Boolean.valueOf(m640c()).compareTo(Boolean.valueOf(hgVar.m640c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m640c() && (a28 = hs.a(this.f730b, hgVar.f730b)) != 0) {
            return a28;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hgVar.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a27 = hs.a(this.f733c, hgVar.f733c)) != 0) {
            return a27;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hgVar.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a26 = hs.a(this.f735d, hgVar.f735d)) != 0) {
            return a26;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hgVar.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a25 = hs.a(this.f736e, hgVar.f736e)) != 0) {
            return a25;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hgVar.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a24 = hs.a(this.f737f, hgVar.f737f)) != 0) {
            return a24;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hgVar.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a23 = hs.a(this.f738g, hgVar.f738g)) != 0) {
            return a23;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hgVar.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a22 = hs.a(this.f739h, hgVar.f739h)) != 0) {
            return a22;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hgVar.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (j() && (a21 = hs.a(this.f740i, hgVar.f740i)) != 0) {
            return a21;
        }
        int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(hgVar.k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (k() && (a20 = hs.a(this.f741j, hgVar.f741j)) != 0) {
            return a20;
        }
        int compareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(hgVar.l()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (l() && (a19 = hs.a(this.f742k, hgVar.f742k)) != 0) {
            return a19;
        }
        int compareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(hgVar.m()));
        if (compareTo13 != 0) {
            return compareTo13;
        }
        if (m() && (a18 = hs.a(this.f720a, hgVar.f720a)) != 0) {
            return a18;
        }
        int compareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(hgVar.n()));
        if (compareTo14 != 0) {
            return compareTo14;
        }
        if (n() && (a17 = hs.a(this.f728b, hgVar.f728b)) != 0) {
            return a17;
        }
        int compareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(hgVar.o()));
        if (compareTo15 != 0) {
            return compareTo15;
        }
        if (o() && (a16 = hs.a(this.f743l, hgVar.f743l)) != 0) {
            return a16;
        }
        int compareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(hgVar.p()));
        if (compareTo16 != 0) {
            return compareTo16;
        }
        if (p() && (a15 = hs.a(this.f744m, hgVar.f744m)) != 0) {
            return a15;
        }
        int compareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(hgVar.q()));
        if (compareTo17 != 0) {
            return compareTo17;
        }
        if (q() && (a14 = hs.a(this.f745n, hgVar.f745n)) != 0) {
            return a14;
        }
        int compareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(hgVar.r()));
        if (compareTo18 != 0) {
            return compareTo18;
        }
        if (r() && (a13 = hs.a(this.f746o, hgVar.f746o)) != 0) {
            return a13;
        }
        int compareTo19 = Boolean.valueOf(s()).compareTo(Boolean.valueOf(hgVar.s()));
        if (compareTo19 != 0) {
            return compareTo19;
        }
        if (s() && (a12 = hs.a(this.f732c, hgVar.f732c)) != 0) {
            return a12;
        }
        int compareTo20 = Boolean.valueOf(t()).compareTo(Boolean.valueOf(hgVar.t()));
        if (compareTo20 != 0) {
            return compareTo20;
        }
        if (t() && (a11 = hs.a(this.f722a, hgVar.f722a)) != 0) {
            return a11;
        }
        int compareTo21 = Boolean.valueOf(u()).compareTo(Boolean.valueOf(hgVar.u()));
        if (compareTo21 != 0) {
            return compareTo21;
        }
        if (u() && (a10 = hs.a(this.f727a, hgVar.f727a)) != 0) {
            return a10;
        }
        int compareTo22 = Boolean.valueOf(v()).compareTo(Boolean.valueOf(hgVar.v()));
        if (compareTo22 != 0) {
            return compareTo22;
        }
        if (v() && (a9 = hs.a(this.f721a, hgVar.f721a)) != 0) {
            return a9;
        }
        int compareTo23 = Boolean.valueOf(w()).compareTo(Boolean.valueOf(hgVar.w()));
        if (compareTo23 != 0) {
            return compareTo23;
        }
        if (w() && (a8 = hs.a(this.f729b, hgVar.f729b)) != 0) {
            return a8;
        }
        int compareTo24 = Boolean.valueOf(x()).compareTo(Boolean.valueOf(hgVar.x()));
        if (compareTo24 != 0) {
            return compareTo24;
        }
        if (x() && (a7 = hs.a(this.f747p, hgVar.f747p)) != 0) {
            return a7;
        }
        int compareTo25 = Boolean.valueOf(y()).compareTo(Boolean.valueOf(hgVar.y()));
        if (compareTo25 != 0) {
            return compareTo25;
        }
        if (y() && (a6 = hs.a(this.f748q, hgVar.f748q)) != 0) {
            return a6;
        }
        int compareTo26 = Boolean.valueOf(z()).compareTo(Boolean.valueOf(hgVar.z()));
        if (compareTo26 != 0) {
            return compareTo26;
        }
        if (z() && (a5 = hs.a(this.f731b, hgVar.f731b)) != 0) {
            return a5;
        }
        int compareTo27 = Boolean.valueOf(A()).compareTo(Boolean.valueOf(hgVar.A()));
        if (compareTo27 != 0) {
            return compareTo27;
        }
        if (A() && (a4 = hs.a(this.f726a, hgVar.f726a)) != 0) {
            return a4;
        }
        int compareTo28 = Boolean.valueOf(B()).compareTo(Boolean.valueOf(hgVar.B()));
        if (compareTo28 != 0) {
            return compareTo28;
        }
        if (B() && (a3 = hs.a(this.f734c, hgVar.f734c)) != 0) {
            return a3;
        }
        int compareTo29 = Boolean.valueOf(C()).compareTo(Boolean.valueOf(hgVar.C()));
        if (compareTo29 != 0) {
            return compareTo29;
        }
        if (!C() || (a2 = hs.a(this.f749r, hgVar.f749r)) == 0) {
            return 0;
        }
        return a2;
    }

    public hg b(int i2) {
        this.f728b = i2;
        b(true);
        return this;
    }

    public hg c(int i2) {
        this.f732c = i2;
        c(true);
        return this;
    }

    public hg d(String str) {
        this.f736e = str;
        return this;
    }

    public hg e(String str) {
        this.f737f = str;
        return this;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hg)) {
            return m638a((hg) obj);
        }
        return false;
    }

    public hg f(String str) {
        this.f738g = str;
        return this;
    }

    public hg g(String str) {
        this.f739h = str;
        return this;
    }

    public hg h(String str) {
        this.f742k = str;
        return this;
    }

    public int hashCode() {
        return 0;
    }

    public hg i(String str) {
        this.f746o = str;
        return this;
    }

    public boolean j() {
        return this.f740i != null;
    }

    public boolean k() {
        return this.f741j != null;
    }

    public boolean l() {
        return this.f742k != null;
    }

    public boolean m() {
        return this.f725a.get(0);
    }

    public boolean n() {
        return this.f725a.get(1);
    }

    public boolean o() {
        return this.f743l != null;
    }

    public boolean p() {
        return this.f744m != null;
    }

    public boolean q() {
        return this.f745n != null;
    }

    public boolean r() {
        return this.f746o != null;
    }

    public boolean s() {
        return this.f725a.get(2);
    }

    public boolean t() {
        return this.f722a != null;
    }

    public String toString() {
        boolean z2;
        StringBuilder sb = new StringBuilder("XmPushActionRegistration(");
        boolean z3 = false;
        if (m637a()) {
            sb.append("debug:");
            String str = this.f724a;
            if (str == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str);
            }
            z2 = false;
        } else {
            z2 = true;
        }
        if (m639b()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append("target:");
            gv gvVar = this.f723a;
            if (gvVar == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(gvVar);
            }
        } else {
            z3 = z2;
        }
        if (!z3) {
            sb.append(", ");
        }
        sb.append("id:");
        String str2 = this.f730b;
        if (str2 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(com.xiaomi.push.service.aj.a(str2));
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f733c;
        if (str3 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("appVersion:");
            String str4 = this.f735d;
            if (str4 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str4);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f736e;
            if (str5 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str5);
            }
        }
        sb.append(", ");
        sb.append("token:");
        String str6 = this.f737f;
        if (str6 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str6);
        }
        if (h()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str7 = this.f738g;
            if (str7 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str7);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str8 = this.f739h;
            if (str8 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str8);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("sdkVersion:");
            String str9 = this.f740i;
            if (str9 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str9);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("regId:");
            String str10 = this.f741j;
            if (str10 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str10);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("pushSdkVersionName:");
            String str11 = this.f742k;
            if (str11 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str11);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("pushSdkVersionCode:");
            sb.append(this.f720a);
        }
        if (n()) {
            sb.append(", ");
            sb.append("appVersionCode:");
            sb.append(this.f728b);
        }
        if (o()) {
            sb.append(", ");
            sb.append("androidId:");
            String str12 = this.f743l;
            if (str12 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str12);
            }
        }
        if (p()) {
            sb.append(", ");
            sb.append("imei:");
            String str13 = this.f744m;
            if (str13 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str13);
            }
        }
        if (q()) {
            sb.append(", ");
            sb.append("serial:");
            String str14 = this.f745n;
            if (str14 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str14);
            }
        }
        if (r()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str15 = this.f746o;
            if (str15 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str15);
            }
        }
        if (s()) {
            sb.append(", ");
            sb.append("spaceId:");
            sb.append(this.f732c);
        }
        if (t()) {
            sb.append(", ");
            sb.append("reason:");
            gu guVar = this.f722a;
            if (guVar == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(guVar);
            }
        }
        if (u()) {
            sb.append(", ");
            sb.append("validateToken:");
            sb.append(this.f727a);
        }
        if (v()) {
            sb.append(", ");
            sb.append("miid:");
            sb.append(this.f721a);
        }
        if (w()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f729b);
        }
        if (x()) {
            sb.append(", ");
            sb.append("subImei:");
            String str16 = this.f747p;
            if (str16 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str16);
            }
        }
        if (y()) {
            sb.append(", ");
            sb.append("subImeiMd5:");
            String str17 = this.f748q;
            if (str17 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str17);
            }
        }
        if (z()) {
            sb.append(", ");
            sb.append("isHybridFrame:");
            sb.append(this.f731b);
        }
        if (A()) {
            sb.append(", ");
            sb.append("connectionAttrs:");
            Map<String, String> map = this.f726a;
            if (map == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(map);
            }
        }
        if (B()) {
            sb.append(", ");
            sb.append("cleanOldRegInfo:");
            sb.append(this.f734c);
        }
        if (C()) {
            sb.append(", ");
            sb.append("oldRegId:");
            String str18 = this.f749r;
            if (str18 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str18);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public boolean u() {
        return this.f725a.get(3);
    }

    public boolean v() {
        return this.f725a.get(4);
    }

    public boolean w() {
        return this.f725a.get(5);
    }

    public boolean x() {
        return this.f747p != null;
    }

    public boolean y() {
        return this.f748q != null;
    }

    public boolean z() {
        return this.f725a.get(6);
    }

    public hg a(int i2) {
        this.f720a = i2;
        a(true);
        return this;
    }

    public hg b(String str) {
        this.f733c = str;
        return this;
    }

    public hg c(String str) {
        this.f735d = str;
        return this;
    }

    public void d(boolean z2) {
        this.f725a.set(3, z2);
    }

    public void e(boolean z2) {
        this.f725a.set(4, z2);
    }

    public void f(boolean z2) {
        this.f725a.set(5, z2);
    }

    public void g(boolean z2) {
        this.f725a.set(6, z2);
    }

    public void h(boolean z2) {
        this.f725a.set(7, z2);
    }

    public boolean i() {
        return this.f739h != null;
    }

    public hg a(gu guVar) {
        this.f722a = guVar;
        return this;
    }

    public String b() {
        return this.f733c;
    }

    public String c() {
        return this.f737f;
    }

    public boolean d() {
        return this.f733c != null;
    }

    public boolean e() {
        return this.f735d != null;
    }

    public boolean f() {
        return this.f736e != null;
    }

    public boolean g() {
        return this.f737f != null;
    }

    public boolean h() {
        return this.f738g != null;
    }

    public hg a(String str) {
        this.f730b = str;
        return this;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m636a();
        ibVar.a(f719a);
        if (this.f724a != null && m637a()) {
            ibVar.a(f12260a);
            ibVar.a(this.f724a);
            ibVar.b();
        }
        if (this.f723a != null && m639b()) {
            ibVar.a(b);
            this.f723a.b(ibVar);
            ibVar.b();
        }
        if (this.f730b != null) {
            ibVar.a(c);
            ibVar.a(this.f730b);
            ibVar.b();
        }
        if (this.f733c != null) {
            ibVar.a(d);
            ibVar.a(this.f733c);
            ibVar.b();
        }
        if (this.f735d != null && e()) {
            ibVar.a(e);
            ibVar.a(this.f735d);
            ibVar.b();
        }
        if (this.f736e != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f736e);
            ibVar.b();
        }
        if (this.f737f != null) {
            ibVar.a(g);
            ibVar.a(this.f737f);
            ibVar.b();
        }
        if (this.f738g != null && h()) {
            ibVar.a(h);
            ibVar.a(this.f738g);
            ibVar.b();
        }
        if (this.f739h != null && i()) {
            ibVar.a(i);
            ibVar.a(this.f739h);
            ibVar.b();
        }
        if (this.f740i != null && j()) {
            ibVar.a(j);
            ibVar.a(this.f740i);
            ibVar.b();
        }
        if (this.f741j != null && k()) {
            ibVar.a(k);
            ibVar.a(this.f741j);
            ibVar.b();
        }
        if (this.f742k != null && l()) {
            ibVar.a(l);
            ibVar.a(this.f742k);
            ibVar.b();
        }
        if (m()) {
            ibVar.a(m);
            ibVar.mo694a(this.f720a);
            ibVar.b();
        }
        if (n()) {
            ibVar.a(n);
            ibVar.mo694a(this.f728b);
            ibVar.b();
        }
        if (this.f743l != null && o()) {
            ibVar.a(o);
            ibVar.a(this.f743l);
            ibVar.b();
        }
        if (this.f744m != null && p()) {
            ibVar.a(p);
            ibVar.a(this.f744m);
            ibVar.b();
        }
        if (this.f745n != null && q()) {
            ibVar.a(q);
            ibVar.a(this.f745n);
            ibVar.b();
        }
        if (this.f746o != null && r()) {
            ibVar.a(r);
            ibVar.a(this.f746o);
            ibVar.b();
        }
        if (s()) {
            ibVar.a(s);
            ibVar.mo694a(this.f732c);
            ibVar.b();
        }
        if (this.f722a != null && t()) {
            ibVar.a(t);
            ibVar.mo694a(this.f722a.a());
            ibVar.b();
        }
        if (u()) {
            ibVar.a(u);
            ibVar.a(this.f727a);
            ibVar.b();
        }
        if (v()) {
            ibVar.a(v);
            ibVar.a(this.f721a);
            ibVar.b();
        }
        if (w()) {
            ibVar.a(w);
            ibVar.a(this.f729b);
            ibVar.b();
        }
        if (this.f747p != null && x()) {
            ibVar.a(x);
            ibVar.a(this.f747p);
            ibVar.b();
        }
        if (this.f748q != null && y()) {
            ibVar.a(y);
            ibVar.a(this.f748q);
            ibVar.b();
        }
        if (z()) {
            ibVar.a(z);
            ibVar.a(this.f731b);
            ibVar.b();
        }
        if (this.f726a != null && A()) {
            ibVar.a(A);
            ibVar.a(new ia((byte) 11, (byte) 11, this.f726a.size()));
            for (Map.Entry<String, String> entry : this.f726a.entrySet()) {
                ibVar.a(entry.getKey());
                ibVar.a(entry.getValue());
            }
            ibVar.d();
            ibVar.b();
        }
        if (B()) {
            ibVar.a(B);
            ibVar.a(this.f734c);
            ibVar.b();
        }
        if (this.f749r != null && C()) {
            ibVar.a(C);
            ibVar.a(this.f749r);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    public void c(boolean z2) {
        this.f725a.set(2, z2);
    }

    public String a() {
        return this.f730b;
    }

    public void b(boolean z2) {
        this.f725a.set(1, z2);
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m640c() {
        return this.f730b != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m636a() {
        if (this.f730b == null) {
            throw new ic("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f733c == null) {
            throw new ic("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f737f != null) {
            return;
        }
        throw new ic("Required field 'token' was not present! Struct: " + toString());
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m639b() {
        return this.f723a != null;
    }

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo689a();
        while (true) {
            hy mo685a = ibVar.mo685a();
            byte b2 = mo685a.f12275a;
            if (b2 == 0) {
                ibVar.f();
                m636a();
                return;
            }
            short s2 = mo685a.f870a;
            switch (s2) {
                case 1:
                    if (b2 == 11) {
                        this.f724a = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        gv gvVar = new gv();
                        this.f723a = gvVar;
                        gvVar.a(ibVar);
                        break;
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f730b = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f733c = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f735d = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f736e = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f737f = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f738g = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f739h = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f740i = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 11:
                    if (b2 == 11) {
                        this.f741j = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 12:
                    if (b2 == 11) {
                        this.f742k = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 13:
                    if (b2 == 8) {
                        this.f720a = ibVar.mo683a();
                        a(true);
                        continue;
                    }
                    break;
                case 14:
                    if (b2 == 8) {
                        this.f728b = ibVar.mo683a();
                        b(true);
                        continue;
                    }
                    break;
                case 15:
                    if (b2 == 11) {
                        this.f743l = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 16:
                    if (b2 == 11) {
                        this.f744m = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 17:
                    if (b2 == 11) {
                        this.f745n = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 18:
                    if (b2 == 11) {
                        this.f746o = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 19:
                    if (b2 == 8) {
                        this.f732c = ibVar.mo683a();
                        c(true);
                        continue;
                    }
                    break;
                case 20:
                    if (b2 == 8) {
                        this.f722a = gu.a(ibVar.mo683a());
                        continue;
                    }
                    break;
                case 21:
                    if (b2 == 2) {
                        this.f727a = ibVar.mo695a();
                        d(true);
                        continue;
                    }
                    break;
                case 22:
                    if (b2 == 10) {
                        this.f721a = ibVar.mo684a();
                        e(true);
                        continue;
                    }
                    break;
                case 23:
                    if (b2 == 10) {
                        this.f729b = ibVar.mo684a();
                        f(true);
                        continue;
                    }
                    break;
                case 24:
                    if (b2 == 11) {
                        this.f747p = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 25:
                    if (b2 == 11) {
                        this.f748q = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 26:
                    if (b2 == 2) {
                        this.f731b = ibVar.mo695a();
                        g(true);
                        continue;
                    }
                    break;
                default:
                    switch (s2) {
                        case 100:
                            if (b2 == 13) {
                                ia mo687a = ibVar.mo687a();
                                this.f726a = new HashMap(mo687a.f874a * 2);
                                for (int i2 = 0; i2 < mo687a.f874a; i2++) {
                                    this.f726a.put(ibVar.mo690a(), ibVar.mo690a());
                                }
                                ibVar.h();
                                break;
                            }
                            break;
                        case 101:
                            if (b2 == 2) {
                                this.f734c = ibVar.mo695a();
                                h(true);
                                continue;
                            }
                            break;
                        case 102:
                            if (b2 == 11) {
                                this.f749r = ibVar.mo690a();
                                continue;
                            }
                            break;
                    }
            }
            ie.a(ibVar, b2);
            ibVar.g();
        }
    }

    public void a(boolean z2) {
        this.f725a.set(0, z2);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m637a() {
        return this.f724a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m638a(hg hgVar) {
        if (hgVar == null) {
            return false;
        }
        boolean m637a = m637a();
        boolean m637a2 = hgVar.m637a();
        if ((m637a || m637a2) && !(m637a && m637a2 && this.f724a.equals(hgVar.f724a))) {
            return false;
        }
        boolean m639b = m639b();
        boolean m639b2 = hgVar.m639b();
        if ((m639b || m639b2) && !(m639b && m639b2 && this.f723a.m589a(hgVar.f723a))) {
            return false;
        }
        boolean m640c = m640c();
        boolean m640c2 = hgVar.m640c();
        if ((m640c || m640c2) && !(m640c && m640c2 && this.f730b.equals(hgVar.f730b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = hgVar.d();
        if ((d2 || d3) && !(d2 && d3 && this.f733c.equals(hgVar.f733c))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = hgVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f735d.equals(hgVar.f735d))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = hgVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f736e.equals(hgVar.f736e))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hgVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f737f.equals(hgVar.f737f))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = hgVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f738g.equals(hgVar.f738g))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = hgVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f739h.equals(hgVar.f739h))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = hgVar.j();
        if ((j2 || j3) && !(j2 && j3 && this.f740i.equals(hgVar.f740i))) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = hgVar.k();
        if ((k2 || k3) && !(k2 && k3 && this.f741j.equals(hgVar.f741j))) {
            return false;
        }
        boolean l2 = l();
        boolean l3 = hgVar.l();
        if ((l2 || l3) && !(l2 && l3 && this.f742k.equals(hgVar.f742k))) {
            return false;
        }
        boolean m2 = m();
        boolean m3 = hgVar.m();
        if ((m2 || m3) && !(m2 && m3 && this.f720a == hgVar.f720a)) {
            return false;
        }
        boolean n2 = n();
        boolean n3 = hgVar.n();
        if ((n2 || n3) && !(n2 && n3 && this.f728b == hgVar.f728b)) {
            return false;
        }
        boolean o2 = o();
        boolean o3 = hgVar.o();
        if ((o2 || o3) && !(o2 && o3 && this.f743l.equals(hgVar.f743l))) {
            return false;
        }
        boolean p2 = p();
        boolean p3 = hgVar.p();
        if ((p2 || p3) && !(p2 && p3 && this.f744m.equals(hgVar.f744m))) {
            return false;
        }
        boolean q2 = q();
        boolean q3 = hgVar.q();
        if ((q2 || q3) && !(q2 && q3 && this.f745n.equals(hgVar.f745n))) {
            return false;
        }
        boolean r2 = r();
        boolean r3 = hgVar.r();
        if ((r2 || r3) && !(r2 && r3 && this.f746o.equals(hgVar.f746o))) {
            return false;
        }
        boolean s2 = s();
        boolean s3 = hgVar.s();
        if ((s2 || s3) && !(s2 && s3 && this.f732c == hgVar.f732c)) {
            return false;
        }
        boolean t2 = t();
        boolean t3 = hgVar.t();
        if ((t2 || t3) && !(t2 && t3 && this.f722a.equals(hgVar.f722a))) {
            return false;
        }
        boolean u2 = u();
        boolean u3 = hgVar.u();
        if ((u2 || u3) && !(u2 && u3 && this.f727a == hgVar.f727a)) {
            return false;
        }
        boolean v2 = v();
        boolean v3 = hgVar.v();
        if ((v2 || v3) && !(v2 && v3 && this.f721a == hgVar.f721a)) {
            return false;
        }
        boolean w2 = w();
        boolean w3 = hgVar.w();
        if ((w2 || w3) && !(w2 && w3 && this.f729b == hgVar.f729b)) {
            return false;
        }
        boolean x2 = x();
        boolean x3 = hgVar.x();
        if ((x2 || x3) && !(x2 && x3 && this.f747p.equals(hgVar.f747p))) {
            return false;
        }
        boolean y2 = y();
        boolean y3 = hgVar.y();
        if ((y2 || y3) && !(y2 && y3 && this.f748q.equals(hgVar.f748q))) {
            return false;
        }
        boolean z2 = z();
        boolean z3 = hgVar.z();
        if ((z2 || z3) && !(z2 && z3 && this.f731b == hgVar.f731b)) {
            return false;
        }
        boolean A2 = A();
        boolean A3 = hgVar.A();
        if ((A2 || A3) && !(A2 && A3 && this.f726a.equals(hgVar.f726a))) {
            return false;
        }
        boolean B2 = B();
        boolean B3 = hgVar.B();
        if ((B2 || B3) && !(B2 && B3 && this.f734c == hgVar.f734c)) {
            return false;
        }
        boolean C2 = C();
        boolean C3 = hgVar.C();
        if (C2 || C3) {
            return C2 && C3 && this.f749r.equals(hgVar.f749r);
        }
        return true;
    }
}

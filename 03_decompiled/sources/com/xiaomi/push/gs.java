package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class gs implements hr<gs, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public long f580a;

    /* renamed from: a, reason: collision with other field name */
    public gt f581a;

    /* renamed from: a, reason: collision with other field name */
    public gv f582a;

    /* renamed from: a, reason: collision with other field name */
    public String f583a;

    /* renamed from: a, reason: collision with other field name */
    private BitSet f584a = new BitSet(4);

    /* renamed from: a, reason: collision with other field name */
    public boolean f585a = false;

    /* renamed from: b, reason: collision with other field name */
    public long f586b;

    /* renamed from: b, reason: collision with other field name */
    public String f587b;

    /* renamed from: c, reason: collision with other field name */
    public long f588c;

    /* renamed from: c, reason: collision with other field name */
    public String f589c;

    /* renamed from: d, reason: collision with other field name */
    public String f590d;

    /* renamed from: e, reason: collision with other field name */
    public String f591e;

    /* renamed from: f, reason: collision with other field name */
    public String f592f;

    /* renamed from: g, reason: collision with other field name */
    public String f593g;

    /* renamed from: h, reason: collision with other field name */
    public String f594h;

    /* renamed from: i, reason: collision with other field name */
    public String f595i;

    /* renamed from: j, reason: collision with other field name */
    public String f596j;

    /* renamed from: k, reason: collision with other field name */
    public String f597k;

    /* renamed from: l, reason: collision with other field name */
    public String f598l;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f579a = new ig("PushMessage");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12245a = new hy("", (byte) 12, 1);
    private static final hy b = new hy("", (byte) 11, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 10, 5);
    private static final hy f = new hy("", (byte) 10, 6);
    private static final hy g = new hy("", (byte) 11, 7);
    private static final hy h = new hy("", (byte) 11, 8);
    private static final hy i = new hy("", (byte) 11, 9);
    private static final hy j = new hy("", (byte) 11, 10);
    private static final hy k = new hy("", (byte) 11, 11);
    private static final hy l = new hy("", (byte) 12, 12);
    private static final hy m = new hy("", (byte) 11, 13);
    private static final hy n = new hy("", (byte) 2, 14);
    private static final hy o = new hy("", (byte) 11, 15);
    private static final hy p = new hy("", (byte) 10, 16);
    private static final hy q = new hy("", (byte) 11, 20);
    private static final hy r = new hy("", (byte) 11, 21);

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gs gsVar) {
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
        if (!getClass().equals(gsVar.getClass())) {
            return getClass().getName().compareTo(gsVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m571a()).compareTo(Boolean.valueOf(gsVar.m571a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m571a() && (a19 = hs.a(this.f582a, gsVar.f582a)) != 0) {
            return a19;
        }
        int compareTo2 = Boolean.valueOf(m573b()).compareTo(Boolean.valueOf(gsVar.m573b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m573b() && (a18 = hs.a(this.f583a, gsVar.f583a)) != 0) {
            return a18;
        }
        int compareTo3 = Boolean.valueOf(m574c()).compareTo(Boolean.valueOf(gsVar.m574c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m574c() && (a17 = hs.a(this.f587b, gsVar.f587b)) != 0) {
            return a17;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(gsVar.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a16 = hs.a(this.f589c, gsVar.f589c)) != 0) {
            return a16;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(gsVar.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a15 = hs.a(this.f580a, gsVar.f580a)) != 0) {
            return a15;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(gsVar.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a14 = hs.a(this.f586b, gsVar.f586b)) != 0) {
            return a14;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(gsVar.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a13 = hs.a(this.f590d, gsVar.f590d)) != 0) {
            return a13;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(gsVar.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a12 = hs.a(this.f591e, gsVar.f591e)) != 0) {
            return a12;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(gsVar.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a11 = hs.a(this.f592f, gsVar.f592f)) != 0) {
            return a11;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(gsVar.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (j() && (a10 = hs.a(this.f593g, gsVar.f593g)) != 0) {
            return a10;
        }
        int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(gsVar.k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (k() && (a9 = hs.a(this.f594h, gsVar.f594h)) != 0) {
            return a9;
        }
        int compareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(gsVar.l()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (l() && (a8 = hs.a(this.f581a, gsVar.f581a)) != 0) {
            return a8;
        }
        int compareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(gsVar.m()));
        if (compareTo13 != 0) {
            return compareTo13;
        }
        if (m() && (a7 = hs.a(this.f595i, gsVar.f595i)) != 0) {
            return a7;
        }
        int compareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(gsVar.n()));
        if (compareTo14 != 0) {
            return compareTo14;
        }
        if (n() && (a6 = hs.a(this.f585a, gsVar.f585a)) != 0) {
            return a6;
        }
        int compareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(gsVar.o()));
        if (compareTo15 != 0) {
            return compareTo15;
        }
        if (o() && (a5 = hs.a(this.f596j, gsVar.f596j)) != 0) {
            return a5;
        }
        int compareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(gsVar.p()));
        if (compareTo16 != 0) {
            return compareTo16;
        }
        if (p() && (a4 = hs.a(this.f588c, gsVar.f588c)) != 0) {
            return a4;
        }
        int compareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(gsVar.q()));
        if (compareTo17 != 0) {
            return compareTo17;
        }
        if (q() && (a3 = hs.a(this.f597k, gsVar.f597k)) != 0) {
            return a3;
        }
        int compareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(gsVar.r()));
        if (compareTo18 != 0) {
            return compareTo18;
        }
        if (!r() || (a2 = hs.a(this.f598l, gsVar.f598l)) == 0) {
            return 0;
        }
        return a2;
    }

    public String b() {
        return this.f587b;
    }

    public String c() {
        return this.f589c;
    }

    public void d(boolean z) {
        this.f584a.set(3, z);
    }

    public boolean e() {
        return this.f584a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof gs)) {
            return m572a((gs) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f584a.get(1);
    }

    public boolean g() {
        return this.f590d != null;
    }

    public boolean h() {
        return this.f591e != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f592f != null;
    }

    public boolean j() {
        return this.f593g != null;
    }

    public boolean k() {
        return this.f594h != null;
    }

    public boolean l() {
        return this.f581a != null;
    }

    public boolean m() {
        return this.f595i != null;
    }

    public boolean n() {
        return this.f584a.get(2);
    }

    public boolean o() {
        return this.f596j != null;
    }

    public boolean p() {
        return this.f584a.get(3);
    }

    public boolean q() {
        return this.f597k != null;
    }

    public boolean r() {
        return this.f598l != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PushMessage(");
        if (m571a()) {
            sb.append("to:");
            gv gvVar = this.f582a;
            if (gvVar == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(gvVar);
            }
            sb.append(", ");
        }
        sb.append("id:");
        String str = this.f583a;
        if (str == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f587b;
        if (str2 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("payload:");
        String str3 = this.f589c;
        if (str3 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("createAt:");
            sb.append(this.f580a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("ttl:");
            sb.append(this.f586b);
        }
        if (g()) {
            sb.append(", ");
            sb.append("collapseKey:");
            String str4 = this.f590d;
            if (str4 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str4);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f591e;
            if (str5 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str5);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("regId:");
            String str6 = this.f592f;
            if (str6 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f593g;
            if (str7 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str7);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("topic:");
            String str8 = this.f594h;
            if (str8 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str8);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("metaInfo:");
            gt gtVar = this.f581a;
            if (gtVar == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(gtVar);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f595i;
            if (str9 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str9);
            }
        }
        if (n()) {
            sb.append(", ");
            sb.append("isOnline:");
            sb.append(this.f585a);
        }
        if (o()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str10 = this.f596j;
            if (str10 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str10);
            }
        }
        if (p()) {
            sb.append(", ");
            sb.append("miid:");
            sb.append(this.f588c);
        }
        if (q()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str11 = this.f597k;
            if (str11 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str11);
            }
        }
        if (r()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str12 = this.f598l;
            if (str12 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str12);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public long a() {
        return this.f580a;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m570a();
        ibVar.a(f579a);
        if (this.f582a != null && m571a()) {
            ibVar.a(f12245a);
            this.f582a.b(ibVar);
            ibVar.b();
        }
        if (this.f583a != null) {
            ibVar.a(b);
            ibVar.a(this.f583a);
            ibVar.b();
        }
        if (this.f587b != null) {
            ibVar.a(c);
            ibVar.a(this.f587b);
            ibVar.b();
        }
        if (this.f589c != null) {
            ibVar.a(d);
            ibVar.a(this.f589c);
            ibVar.b();
        }
        if (e()) {
            ibVar.a(e);
            ibVar.a(this.f580a);
            ibVar.b();
        }
        if (f()) {
            ibVar.a(f);
            ibVar.a(this.f586b);
            ibVar.b();
        }
        if (this.f590d != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f590d);
            ibVar.b();
        }
        if (this.f591e != null && h()) {
            ibVar.a(h);
            ibVar.a(this.f591e);
            ibVar.b();
        }
        if (this.f592f != null && i()) {
            ibVar.a(i);
            ibVar.a(this.f592f);
            ibVar.b();
        }
        if (this.f593g != null && j()) {
            ibVar.a(j);
            ibVar.a(this.f593g);
            ibVar.b();
        }
        if (this.f594h != null && k()) {
            ibVar.a(k);
            ibVar.a(this.f594h);
            ibVar.b();
        }
        if (this.f581a != null && l()) {
            ibVar.a(l);
            this.f581a.b(ibVar);
            ibVar.b();
        }
        if (this.f595i != null && m()) {
            ibVar.a(m);
            ibVar.a(this.f595i);
            ibVar.b();
        }
        if (n()) {
            ibVar.a(n);
            ibVar.a(this.f585a);
            ibVar.b();
        }
        if (this.f596j != null && o()) {
            ibVar.a(o);
            ibVar.a(this.f596j);
            ibVar.b();
        }
        if (p()) {
            ibVar.a(p);
            ibVar.a(this.f588c);
            ibVar.b();
        }
        if (this.f597k != null && q()) {
            ibVar.a(q);
            ibVar.a(this.f597k);
            ibVar.b();
        }
        if (this.f598l != null && r()) {
            ibVar.a(r);
            ibVar.a(this.f598l);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    public void c(boolean z) {
        this.f584a.set(2, z);
    }

    public boolean d() {
        return this.f589c != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m569a() {
        return this.f583a;
    }

    public void b(boolean z) {
        this.f584a.set(1, z);
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m574c() {
        return this.f587b != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m570a() {
        if (this.f583a == null) {
            throw new ic("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f587b == null) {
            throw new ic("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f589c != null) {
            return;
        }
        throw new ic("Required field 'payload' was not present! Struct: " + toString());
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m573b() {
        return this.f583a != null;
    }

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo689a();
        while (true) {
            hy mo685a = ibVar.mo685a();
            byte b2 = mo685a.f12275a;
            if (b2 == 0) {
                ibVar.f();
                m570a();
                return;
            }
            short s = mo685a.f870a;
            if (s == 20) {
                if (b2 == 11) {
                    this.f597k = ibVar.mo690a();
                    ibVar.g();
                }
                ie.a(ibVar, b2);
                ibVar.g();
            } else if (s != 21) {
                switch (s) {
                    case 1:
                        if (b2 == 12) {
                            gv gvVar = new gv();
                            this.f582a = gvVar;
                            gvVar.a(ibVar);
                            continue;
                        }
                        break;
                    case 2:
                        if (b2 == 11) {
                            this.f583a = ibVar.mo690a();
                            continue;
                        }
                        break;
                    case 3:
                        if (b2 == 11) {
                            this.f587b = ibVar.mo690a();
                            continue;
                        }
                        break;
                    case 4:
                        if (b2 == 11) {
                            this.f589c = ibVar.mo690a();
                            continue;
                        }
                        break;
                    case 5:
                        if (b2 == 10) {
                            this.f580a = ibVar.mo684a();
                            a(true);
                            continue;
                        }
                        break;
                    case 6:
                        if (b2 == 10) {
                            this.f586b = ibVar.mo684a();
                            b(true);
                            continue;
                        }
                        break;
                    case 7:
                        if (b2 == 11) {
                            this.f590d = ibVar.mo690a();
                            continue;
                        }
                        break;
                    case 8:
                        if (b2 == 11) {
                            this.f591e = ibVar.mo690a();
                            continue;
                        }
                        break;
                    case 9:
                        if (b2 == 11) {
                            this.f592f = ibVar.mo690a();
                            continue;
                        }
                        break;
                    case 10:
                        if (b2 == 11) {
                            this.f593g = ibVar.mo690a();
                            continue;
                        }
                        break;
                    case 11:
                        if (b2 == 11) {
                            this.f594h = ibVar.mo690a();
                            continue;
                        }
                        break;
                    case 12:
                        if (b2 == 12) {
                            gt gtVar = new gt();
                            this.f581a = gtVar;
                            gtVar.a(ibVar);
                            continue;
                        }
                        break;
                    case 13:
                        if (b2 == 11) {
                            this.f595i = ibVar.mo690a();
                            continue;
                        }
                        break;
                    case 14:
                        if (b2 == 2) {
                            this.f585a = ibVar.mo695a();
                            c(true);
                            break;
                        }
                        break;
                    case 15:
                        if (b2 == 11) {
                            this.f596j = ibVar.mo690a();
                            continue;
                        }
                        break;
                    case 16:
                        if (b2 == 10) {
                            this.f588c = ibVar.mo684a();
                            d(true);
                            continue;
                        }
                        break;
                }
                ie.a(ibVar, b2);
                ibVar.g();
            } else {
                if (b2 == 11) {
                    this.f598l = ibVar.mo690a();
                    ibVar.g();
                }
                ie.a(ibVar, b2);
                ibVar.g();
            }
        }
    }

    public void a(boolean z) {
        this.f584a.set(0, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m571a() {
        return this.f582a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m572a(gs gsVar) {
        if (gsVar == null) {
            return false;
        }
        boolean m571a = m571a();
        boolean m571a2 = gsVar.m571a();
        if ((m571a || m571a2) && !(m571a && m571a2 && this.f582a.m589a(gsVar.f582a))) {
            return false;
        }
        boolean m573b = m573b();
        boolean m573b2 = gsVar.m573b();
        if ((m573b || m573b2) && !(m573b && m573b2 && this.f583a.equals(gsVar.f583a))) {
            return false;
        }
        boolean m574c = m574c();
        boolean m574c2 = gsVar.m574c();
        if ((m574c || m574c2) && !(m574c && m574c2 && this.f587b.equals(gsVar.f587b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = gsVar.d();
        if ((d2 || d3) && !(d2 && d3 && this.f589c.equals(gsVar.f589c))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = gsVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f580a == gsVar.f580a)) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = gsVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f586b == gsVar.f586b)) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = gsVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f590d.equals(gsVar.f590d))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = gsVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f591e.equals(gsVar.f591e))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = gsVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f592f.equals(gsVar.f592f))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = gsVar.j();
        if ((j2 || j3) && !(j2 && j3 && this.f593g.equals(gsVar.f593g))) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = gsVar.k();
        if ((k2 || k3) && !(k2 && k3 && this.f594h.equals(gsVar.f594h))) {
            return false;
        }
        boolean l2 = l();
        boolean l3 = gsVar.l();
        if ((l2 || l3) && !(l2 && l3 && this.f581a.m581a(gsVar.f581a))) {
            return false;
        }
        boolean m2 = m();
        boolean m3 = gsVar.m();
        if ((m2 || m3) && !(m2 && m3 && this.f595i.equals(gsVar.f595i))) {
            return false;
        }
        boolean n2 = n();
        boolean n3 = gsVar.n();
        if ((n2 || n3) && !(n2 && n3 && this.f585a == gsVar.f585a)) {
            return false;
        }
        boolean o2 = o();
        boolean o3 = gsVar.o();
        if ((o2 || o3) && !(o2 && o3 && this.f596j.equals(gsVar.f596j))) {
            return false;
        }
        boolean p2 = p();
        boolean p3 = gsVar.p();
        if ((p2 || p3) && !(p2 && p3 && this.f588c == gsVar.f588c)) {
            return false;
        }
        boolean q2 = q();
        boolean q3 = gsVar.q();
        if ((q2 || q3) && !(q2 && q3 && this.f597k.equals(gsVar.f597k))) {
            return false;
        }
        boolean r2 = r();
        boolean r3 = gsVar.r();
        if (r2 || r3) {
            return r2 && r3 && this.f598l.equals(gsVar.f598l);
        }
        return true;
    }
}

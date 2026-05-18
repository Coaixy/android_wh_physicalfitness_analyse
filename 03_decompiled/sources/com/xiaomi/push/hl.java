package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class hl implements hr<hl, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public long f805a;

    /* renamed from: a, reason: collision with other field name */
    public gv f806a;

    /* renamed from: a, reason: collision with other field name */
    public String f807a;

    /* renamed from: a, reason: collision with other field name */
    private BitSet f808a = new BitSet(1);

    /* renamed from: b, reason: collision with other field name */
    public String f809b;

    /* renamed from: c, reason: collision with other field name */
    public String f810c;

    /* renamed from: d, reason: collision with other field name */
    public String f811d;

    /* renamed from: e, reason: collision with other field name */
    public String f812e;

    /* renamed from: f, reason: collision with other field name */
    public String f813f;

    /* renamed from: g, reason: collision with other field name */
    public String f814g;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f804a = new ig("XmPushActionSubscriptionResult");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12265a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 12, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 10, 6);
    private static final hy f = new hy("", (byte) 11, 7);
    private static final hy g = new hy("", (byte) 11, 8);
    private static final hy h = new hy("", (byte) 11, 9);
    private static final hy i = new hy("", (byte) 11, 10);

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hl hlVar) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        int a10;
        if (!getClass().equals(hlVar.getClass())) {
            return getClass().getName().compareTo(hlVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m662a()).compareTo(Boolean.valueOf(hlVar.m662a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m662a() && (a10 = hs.a(this.f807a, hlVar.f807a)) != 0) {
            return a10;
        }
        int compareTo2 = Boolean.valueOf(m664b()).compareTo(Boolean.valueOf(hlVar.m664b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m664b() && (a9 = hs.a(this.f806a, hlVar.f806a)) != 0) {
            return a9;
        }
        int compareTo3 = Boolean.valueOf(m665c()).compareTo(Boolean.valueOf(hlVar.m665c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m665c() && (a8 = hs.a(this.f809b, hlVar.f809b)) != 0) {
            return a8;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hlVar.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a7 = hs.a(this.f810c, hlVar.f810c)) != 0) {
            return a7;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hlVar.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a6 = hs.a(this.f805a, hlVar.f805a)) != 0) {
            return a6;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hlVar.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a5 = hs.a(this.f811d, hlVar.f811d)) != 0) {
            return a5;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hlVar.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a4 = hs.a(this.f812e, hlVar.f812e)) != 0) {
            return a4;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hlVar.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a3 = hs.a(this.f813f, hlVar.f813f)) != 0) {
            return a3;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hlVar.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (!i() || (a2 = hs.a(this.f814g, hlVar.f814g)) == 0) {
            return 0;
        }
        return a2;
    }

    public String b() {
        return this.f812e;
    }

    public String c() {
        return this.f814g;
    }

    public boolean d() {
        return this.f810c != null;
    }

    public boolean e() {
        return this.f808a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hl)) {
            return m663a((hl) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f811d != null;
    }

    public boolean g() {
        return this.f812e != null;
    }

    public boolean h() {
        return this.f813f != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f814g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSubscriptionResult(");
        boolean z2 = false;
        if (m662a()) {
            sb.append("debug:");
            String str = this.f807a;
            if (str == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m664b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            gv gvVar = this.f806a;
            if (gvVar == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(gvVar);
            }
        } else {
            z2 = z;
        }
        if (!z2) {
            sb.append(", ");
        }
        sb.append("id:");
        String str2 = this.f809b;
        if (str2 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str2);
        }
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f810c;
            if (str3 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f805a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f811d;
            if (str4 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f812e;
            if (str5 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f813f;
            if (str6 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str6);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f814g;
            if (str7 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str7);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public String a() {
        return this.f809b;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m661a();
        ibVar.a(f804a);
        if (this.f807a != null && m662a()) {
            ibVar.a(f12265a);
            ibVar.a(this.f807a);
            ibVar.b();
        }
        if (this.f806a != null && m664b()) {
            ibVar.a(b);
            this.f806a.b(ibVar);
            ibVar.b();
        }
        if (this.f809b != null) {
            ibVar.a(c);
            ibVar.a(this.f809b);
            ibVar.b();
        }
        if (this.f810c != null && d()) {
            ibVar.a(d);
            ibVar.a(this.f810c);
            ibVar.b();
        }
        if (e()) {
            ibVar.a(e);
            ibVar.a(this.f805a);
            ibVar.b();
        }
        if (this.f811d != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f811d);
            ibVar.b();
        }
        if (this.f812e != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f812e);
            ibVar.b();
        }
        if (this.f813f != null && h()) {
            ibVar.a(h);
            ibVar.a(this.f813f);
            ibVar.b();
        }
        if (this.f814g != null && i()) {
            ibVar.a(i);
            ibVar.a(this.f814g);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m665c() {
        return this.f809b != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m661a() {
        if (this.f809b != null) {
            return;
        }
        throw new ic("Required field 'id' was not present! Struct: " + toString());
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m664b() {
        return this.f806a != null;
    }

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo689a();
        while (true) {
            hy mo685a = ibVar.mo685a();
            byte b2 = mo685a.f12275a;
            if (b2 == 0) {
                ibVar.f();
                m661a();
                return;
            }
            switch (mo685a.f870a) {
                case 1:
                    if (b2 == 11) {
                        this.f807a = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        gv gvVar = new gv();
                        this.f806a = gvVar;
                        gvVar.a(ibVar);
                        break;
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f809b = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f810c = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 6:
                    if (b2 == 10) {
                        this.f805a = ibVar.mo684a();
                        a(true);
                        break;
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f811d = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f812e = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f813f = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f814g = ibVar.mo690a();
                        continue;
                    }
                    break;
            }
            ie.a(ibVar, b2);
            ibVar.g();
        }
    }

    public void a(boolean z) {
        this.f808a.set(0, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m662a() {
        return this.f807a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m663a(hl hlVar) {
        if (hlVar == null) {
            return false;
        }
        boolean m662a = m662a();
        boolean m662a2 = hlVar.m662a();
        if ((m662a || m662a2) && !(m662a && m662a2 && this.f807a.equals(hlVar.f807a))) {
            return false;
        }
        boolean m664b = m664b();
        boolean m664b2 = hlVar.m664b();
        if ((m664b || m664b2) && !(m664b && m664b2 && this.f806a.m589a(hlVar.f806a))) {
            return false;
        }
        boolean m665c = m665c();
        boolean m665c2 = hlVar.m665c();
        if ((m665c || m665c2) && !(m665c && m665c2 && this.f809b.equals(hlVar.f809b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = hlVar.d();
        if ((d2 || d3) && !(d2 && d3 && this.f810c.equals(hlVar.f810c))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = hlVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f805a == hlVar.f805a)) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = hlVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f811d.equals(hlVar.f811d))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hlVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f812e.equals(hlVar.f812e))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = hlVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f813f.equals(hlVar.f813f))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = hlVar.i();
        if (i2 || i3) {
            return i2 && i3 && this.f814g.equals(hlVar.f814g);
        }
        return true;
    }
}

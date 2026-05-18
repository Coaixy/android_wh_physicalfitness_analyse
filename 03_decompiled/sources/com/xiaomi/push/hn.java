package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class hn implements hr<hn, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public long f830a;

    /* renamed from: a, reason: collision with other field name */
    public gv f831a;

    /* renamed from: a, reason: collision with other field name */
    public String f832a;

    /* renamed from: a, reason: collision with other field name */
    private BitSet f833a = new BitSet(3);

    /* renamed from: b, reason: collision with other field name */
    public long f834b;

    /* renamed from: b, reason: collision with other field name */
    public String f835b;

    /* renamed from: c, reason: collision with other field name */
    public long f836c;

    /* renamed from: c, reason: collision with other field name */
    public String f837c;

    /* renamed from: d, reason: collision with other field name */
    public String f838d;

    /* renamed from: e, reason: collision with other field name */
    public String f839e;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f829a = new ig("XmPushActionUnRegistrationResult");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12267a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 12, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 10, 6);
    private static final hy f = new hy("", (byte) 11, 7);
    private static final hy g = new hy("", (byte) 11, 8);
    private static final hy h = new hy("", (byte) 10, 9);
    private static final hy i = new hy("", (byte) 10, 10);

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hn hnVar) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        int a10;
        if (!getClass().equals(hnVar.getClass())) {
            return getClass().getName().compareTo(hnVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m669a()).compareTo(Boolean.valueOf(hnVar.m669a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m669a() && (a10 = hs.a(this.f832a, hnVar.f832a)) != 0) {
            return a10;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hnVar.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a9 = hs.a(this.f831a, hnVar.f831a)) != 0) {
            return a9;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hnVar.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (c() && (a8 = hs.a(this.f835b, hnVar.f835b)) != 0) {
            return a8;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hnVar.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a7 = hs.a(this.f837c, hnVar.f837c)) != 0) {
            return a7;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hnVar.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a6 = hs.a(this.f830a, hnVar.f830a)) != 0) {
            return a6;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hnVar.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a5 = hs.a(this.f838d, hnVar.f838d)) != 0) {
            return a5;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hnVar.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a4 = hs.a(this.f839e, hnVar.f839e)) != 0) {
            return a4;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hnVar.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a3 = hs.a(this.f834b, hnVar.f834b)) != 0) {
            return a3;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hnVar.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (!i() || (a2 = hs.a(this.f836c, hnVar.f836c)) == 0) {
            return 0;
        }
        return a2;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m668a();
        ibVar.a(f829a);
        if (this.f832a != null && m669a()) {
            ibVar.a(f12267a);
            ibVar.a(this.f832a);
            ibVar.b();
        }
        if (this.f831a != null && b()) {
            ibVar.a(b);
            this.f831a.b(ibVar);
            ibVar.b();
        }
        if (this.f835b != null) {
            ibVar.a(c);
            ibVar.a(this.f835b);
            ibVar.b();
        }
        if (this.f837c != null) {
            ibVar.a(d);
            ibVar.a(this.f837c);
            ibVar.b();
        }
        ibVar.a(e);
        ibVar.a(this.f830a);
        ibVar.b();
        if (this.f838d != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f838d);
            ibVar.b();
        }
        if (this.f839e != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f839e);
            ibVar.b();
        }
        if (h()) {
            ibVar.a(h);
            ibVar.a(this.f834b);
            ibVar.b();
        }
        if (i()) {
            ibVar.a(i);
            ibVar.a(this.f836c);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    public void c(boolean z) {
        this.f833a.set(2, z);
    }

    public boolean d() {
        return this.f837c != null;
    }

    public boolean e() {
        return this.f833a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hn)) {
            return m670a((hn) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f838d != null;
    }

    public boolean g() {
        return this.f839e != null;
    }

    public boolean h() {
        return this.f833a.get(1);
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f833a.get(2);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnRegistrationResult(");
        boolean z2 = false;
        if (m669a()) {
            sb.append("debug:");
            String str = this.f832a;
            if (str == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            gv gvVar = this.f831a;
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
        String str2 = this.f835b;
        if (str2 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f837c;
        if (str3 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f830a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f838d;
            if (str4 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f839e;
            if (str5 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("unRegisteredAt:");
            sb.append(this.f834b);
        }
        if (i()) {
            sb.append(", ");
            sb.append("costTime:");
            sb.append(this.f836c);
        }
        sb.append(")");
        return sb.toString();
    }

    public String a() {
        return this.f839e;
    }

    public void b(boolean z) {
        this.f833a.set(1, z);
    }

    public boolean c() {
        return this.f835b != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m668a() {
        if (this.f835b == null) {
            throw new ic("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f837c != null) {
            return;
        }
        throw new ic("Required field 'appId' was not present! Struct: " + toString());
    }

    public boolean b() {
        return this.f831a != null;
    }

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo689a();
        while (true) {
            hy mo685a = ibVar.mo685a();
            byte b2 = mo685a.f12275a;
            if (b2 == 0) {
                ibVar.f();
                if (e()) {
                    m668a();
                    return;
                } else {
                    throw new ic("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
                }
            }
            switch (mo685a.f870a) {
                case 1:
                    if (b2 == 11) {
                        this.f832a = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        gv gvVar = new gv();
                        this.f831a = gvVar;
                        gvVar.a(ibVar);
                        break;
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f835b = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f837c = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 6:
                    if (b2 == 10) {
                        this.f830a = ibVar.mo684a();
                        a(true);
                        continue;
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f838d = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f839e = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 9:
                    if (b2 == 10) {
                        this.f834b = ibVar.mo684a();
                        b(true);
                        continue;
                    }
                    break;
                case 10:
                    if (b2 == 10) {
                        this.f836c = ibVar.mo684a();
                        c(true);
                        continue;
                    }
                    break;
            }
            ie.a(ibVar, b2);
            ibVar.g();
        }
    }

    public void a(boolean z) {
        this.f833a.set(0, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m669a() {
        return this.f832a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m670a(hn hnVar) {
        if (hnVar == null) {
            return false;
        }
        boolean m669a = m669a();
        boolean m669a2 = hnVar.m669a();
        if ((m669a || m669a2) && !(m669a && m669a2 && this.f832a.equals(hnVar.f832a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = hnVar.b();
        if ((b2 || b3) && !(b2 && b3 && this.f831a.m589a(hnVar.f831a))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = hnVar.c();
        if ((c2 || c3) && !(c2 && c3 && this.f835b.equals(hnVar.f835b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = hnVar.d();
        if (((d2 || d3) && !(d2 && d3 && this.f837c.equals(hnVar.f837c))) || this.f830a != hnVar.f830a) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = hnVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f838d.equals(hnVar.f838d))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hnVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f839e.equals(hnVar.f839e))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = hnVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f834b == hnVar.f834b)) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = hnVar.i();
        if (i2 || i3) {
            return i2 && i3 && this.f836c == hnVar.f836c;
        }
        return true;
    }
}

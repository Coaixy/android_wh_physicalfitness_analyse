package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class hp implements hr<hp, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public long f850a;

    /* renamed from: a, reason: collision with other field name */
    public gv f851a;

    /* renamed from: a, reason: collision with other field name */
    public String f852a;

    /* renamed from: a, reason: collision with other field name */
    private BitSet f853a = new BitSet(1);

    /* renamed from: b, reason: collision with other field name */
    public String f854b;

    /* renamed from: c, reason: collision with other field name */
    public String f855c;

    /* renamed from: d, reason: collision with other field name */
    public String f856d;

    /* renamed from: e, reason: collision with other field name */
    public String f857e;

    /* renamed from: f, reason: collision with other field name */
    public String f858f;

    /* renamed from: g, reason: collision with other field name */
    public String f859g;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f849a = new ig("XmPushActionUnSubscriptionResult");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12269a = new hy("", (byte) 11, 1);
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
    public int compareTo(hp hpVar) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        int a10;
        if (!getClass().equals(hpVar.getClass())) {
            return getClass().getName().compareTo(hpVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m674a()).compareTo(Boolean.valueOf(hpVar.m674a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m674a() && (a10 = hs.a(this.f852a, hpVar.f852a)) != 0) {
            return a10;
        }
        int compareTo2 = Boolean.valueOf(m676b()).compareTo(Boolean.valueOf(hpVar.m676b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m676b() && (a9 = hs.a(this.f851a, hpVar.f851a)) != 0) {
            return a9;
        }
        int compareTo3 = Boolean.valueOf(m677c()).compareTo(Boolean.valueOf(hpVar.m677c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m677c() && (a8 = hs.a(this.f854b, hpVar.f854b)) != 0) {
            return a8;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hpVar.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a7 = hs.a(this.f855c, hpVar.f855c)) != 0) {
            return a7;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hpVar.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a6 = hs.a(this.f850a, hpVar.f850a)) != 0) {
            return a6;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hpVar.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a5 = hs.a(this.f856d, hpVar.f856d)) != 0) {
            return a5;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hpVar.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a4 = hs.a(this.f857e, hpVar.f857e)) != 0) {
            return a4;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hpVar.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a3 = hs.a(this.f858f, hpVar.f858f)) != 0) {
            return a3;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hpVar.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (!i() || (a2 = hs.a(this.f859g, hpVar.f859g)) == 0) {
            return 0;
        }
        return a2;
    }

    public String b() {
        return this.f857e;
    }

    public String c() {
        return this.f859g;
    }

    public boolean d() {
        return this.f855c != null;
    }

    public boolean e() {
        return this.f853a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hp)) {
            return m675a((hp) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f856d != null;
    }

    public boolean g() {
        return this.f857e != null;
    }

    public boolean h() {
        return this.f858f != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f859g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnSubscriptionResult(");
        boolean z2 = false;
        if (m674a()) {
            sb.append("debug:");
            String str = this.f852a;
            if (str == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m676b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            gv gvVar = this.f851a;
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
        String str2 = this.f854b;
        if (str2 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str2);
        }
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f855c;
            if (str3 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f850a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f856d;
            if (str4 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f857e;
            if (str5 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f858f;
            if (str6 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str6);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f859g;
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
        return this.f854b;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m673a();
        ibVar.a(f849a);
        if (this.f852a != null && m674a()) {
            ibVar.a(f12269a);
            ibVar.a(this.f852a);
            ibVar.b();
        }
        if (this.f851a != null && m676b()) {
            ibVar.a(b);
            this.f851a.b(ibVar);
            ibVar.b();
        }
        if (this.f854b != null) {
            ibVar.a(c);
            ibVar.a(this.f854b);
            ibVar.b();
        }
        if (this.f855c != null && d()) {
            ibVar.a(d);
            ibVar.a(this.f855c);
            ibVar.b();
        }
        if (e()) {
            ibVar.a(e);
            ibVar.a(this.f850a);
            ibVar.b();
        }
        if (this.f856d != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f856d);
            ibVar.b();
        }
        if (this.f857e != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f857e);
            ibVar.b();
        }
        if (this.f858f != null && h()) {
            ibVar.a(h);
            ibVar.a(this.f858f);
            ibVar.b();
        }
        if (this.f859g != null && i()) {
            ibVar.a(i);
            ibVar.a(this.f859g);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m677c() {
        return this.f854b != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m673a() {
        if (this.f854b != null) {
            return;
        }
        throw new ic("Required field 'id' was not present! Struct: " + toString());
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m676b() {
        return this.f851a != null;
    }

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo689a();
        while (true) {
            hy mo685a = ibVar.mo685a();
            byte b2 = mo685a.f12275a;
            if (b2 == 0) {
                ibVar.f();
                m673a();
                return;
            }
            switch (mo685a.f870a) {
                case 1:
                    if (b2 == 11) {
                        this.f852a = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        gv gvVar = new gv();
                        this.f851a = gvVar;
                        gvVar.a(ibVar);
                        break;
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f854b = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f855c = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 6:
                    if (b2 == 10) {
                        this.f850a = ibVar.mo684a();
                        a(true);
                        break;
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f856d = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f857e = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f858f = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f859g = ibVar.mo690a();
                        continue;
                    }
                    break;
            }
            ie.a(ibVar, b2);
            ibVar.g();
        }
    }

    public void a(boolean z) {
        this.f853a.set(0, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m674a() {
        return this.f852a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m675a(hp hpVar) {
        if (hpVar == null) {
            return false;
        }
        boolean m674a = m674a();
        boolean m674a2 = hpVar.m674a();
        if ((m674a || m674a2) && !(m674a && m674a2 && this.f852a.equals(hpVar.f852a))) {
            return false;
        }
        boolean m676b = m676b();
        boolean m676b2 = hpVar.m676b();
        if ((m676b || m676b2) && !(m676b && m676b2 && this.f851a.m589a(hpVar.f851a))) {
            return false;
        }
        boolean m677c = m677c();
        boolean m677c2 = hpVar.m677c();
        if ((m677c || m677c2) && !(m677c && m677c2 && this.f854b.equals(hpVar.f854b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = hpVar.d();
        if ((d2 || d3) && !(d2 && d3 && this.f855c.equals(hpVar.f855c))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = hpVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f850a == hpVar.f850a)) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = hpVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f856d.equals(hpVar.f856d))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hpVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f857e.equals(hpVar.f857e))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = hpVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f858f.equals(hpVar.f858f))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = hpVar.i();
        if (i2 || i3) {
            return i2 && i3 && this.f859g.equals(hpVar.f859g);
        }
        return true;
    }
}

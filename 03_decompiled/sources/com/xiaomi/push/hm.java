package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class hm implements hr<hm, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public long f816a;

    /* renamed from: a, reason: collision with other field name */
    public gv f817a;

    /* renamed from: a, reason: collision with other field name */
    public String f818a;

    /* renamed from: a, reason: collision with other field name */
    private BitSet f819a = new BitSet(2);

    /* renamed from: a, reason: collision with other field name */
    public boolean f820a = true;

    /* renamed from: b, reason: collision with other field name */
    public String f821b;

    /* renamed from: c, reason: collision with other field name */
    public String f822c;

    /* renamed from: d, reason: collision with other field name */
    public String f823d;

    /* renamed from: e, reason: collision with other field name */
    public String f824e;

    /* renamed from: f, reason: collision with other field name */
    public String f825f;

    /* renamed from: g, reason: collision with other field name */
    public String f826g;

    /* renamed from: h, reason: collision with other field name */
    public String f827h;

    /* renamed from: i, reason: collision with other field name */
    public String f828i;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f815a = new ig("XmPushActionUnRegistration");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12266a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 12, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 11, 5);
    private static final hy f = new hy("", (byte) 11, 6);
    private static final hy g = new hy("", (byte) 11, 7);
    private static final hy h = new hy("", (byte) 11, 8);
    private static final hy i = new hy("", (byte) 11, 9);
    private static final hy j = new hy("", (byte) 11, 10);
    private static final hy k = new hy("", (byte) 2, 11);
    private static final hy l = new hy("", (byte) 10, 12);

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hm hmVar) {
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
        if (!getClass().equals(hmVar.getClass())) {
            return getClass().getName().compareTo(hmVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m666a()).compareTo(Boolean.valueOf(hmVar.m666a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m666a() && (a13 = hs.a(this.f818a, hmVar.f818a)) != 0) {
            return a13;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hmVar.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a12 = hs.a(this.f817a, hmVar.f817a)) != 0) {
            return a12;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hmVar.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (c() && (a11 = hs.a(this.f821b, hmVar.f821b)) != 0) {
            return a11;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hmVar.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a10 = hs.a(this.f822c, hmVar.f822c)) != 0) {
            return a10;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hmVar.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a9 = hs.a(this.f823d, hmVar.f823d)) != 0) {
            return a9;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hmVar.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a8 = hs.a(this.f824e, hmVar.f824e)) != 0) {
            return a8;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hmVar.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a7 = hs.a(this.f825f, hmVar.f825f)) != 0) {
            return a7;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hmVar.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a6 = hs.a(this.f826g, hmVar.f826g)) != 0) {
            return a6;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hmVar.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a5 = hs.a(this.f827h, hmVar.f827h)) != 0) {
            return a5;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hmVar.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (j() && (a4 = hs.a(this.f828i, hmVar.f828i)) != 0) {
            return a4;
        }
        int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(hmVar.k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (k() && (a3 = hs.a(this.f820a, hmVar.f820a)) != 0) {
            return a3;
        }
        int compareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(hmVar.l()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (!l() || (a2 = hs.a(this.f816a, hmVar.f816a)) == 0) {
            return 0;
        }
        return a2;
    }

    public hm b(String str) {
        this.f822c = str;
        return this;
    }

    public hm c(String str) {
        this.f823d = str;
        return this;
    }

    public hm d(String str) {
        this.f825f = str;
        return this;
    }

    public hm e(String str) {
        this.f826g = str;
        return this;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hm)) {
            return m667a((hm) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f824e != null;
    }

    public boolean g() {
        return this.f825f != null;
    }

    public boolean h() {
        return this.f826g != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f827h != null;
    }

    public boolean j() {
        return this.f828i != null;
    }

    public boolean k() {
        return this.f819a.get(0);
    }

    public boolean l() {
        return this.f819a.get(1);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnRegistration(");
        boolean z2 = false;
        if (m666a()) {
            sb.append("debug:");
            String str = this.f818a;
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
            gv gvVar = this.f817a;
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
        String str2 = this.f821b;
        if (str2 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f822c;
        if (str3 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("regId:");
            String str4 = this.f823d;
            if (str4 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str4);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("appVersion:");
            String str5 = this.f824e;
            if (str5 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f825f;
            if (str6 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("token:");
            String str7 = this.f826g;
            if (str7 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str7);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str8 = this.f827h;
            if (str8 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str8);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f828i;
            if (str9 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str9);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("needAck:");
            sb.append(this.f820a);
        }
        if (l()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f816a);
        }
        sb.append(")");
        return sb.toString();
    }

    public hm a(String str) {
        this.f821b = str;
        return this;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        a();
        ibVar.a(f815a);
        if (this.f818a != null && m666a()) {
            ibVar.a(f12266a);
            ibVar.a(this.f818a);
            ibVar.b();
        }
        if (this.f817a != null && b()) {
            ibVar.a(b);
            this.f817a.b(ibVar);
            ibVar.b();
        }
        if (this.f821b != null) {
            ibVar.a(c);
            ibVar.a(this.f821b);
            ibVar.b();
        }
        if (this.f822c != null) {
            ibVar.a(d);
            ibVar.a(this.f822c);
            ibVar.b();
        }
        if (this.f823d != null && e()) {
            ibVar.a(e);
            ibVar.a(this.f823d);
            ibVar.b();
        }
        if (this.f824e != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f824e);
            ibVar.b();
        }
        if (this.f825f != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f825f);
            ibVar.b();
        }
        if (this.f826g != null && h()) {
            ibVar.a(h);
            ibVar.a(this.f826g);
            ibVar.b();
        }
        if (this.f827h != null && i()) {
            ibVar.a(i);
            ibVar.a(this.f827h);
            ibVar.b();
        }
        if (this.f828i != null && j()) {
            ibVar.a(j);
            ibVar.a(this.f828i);
            ibVar.b();
        }
        if (k()) {
            ibVar.a(k);
            ibVar.a(this.f820a);
            ibVar.b();
        }
        if (l()) {
            ibVar.a(l);
            ibVar.a(this.f816a);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    public boolean c() {
        return this.f821b != null;
    }

    public boolean d() {
        return this.f822c != null;
    }

    public boolean e() {
        return this.f823d != null;
    }

    public void a() {
        if (this.f821b == null) {
            throw new ic("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f822c != null) {
            return;
        }
        throw new ic("Required field 'appId' was not present! Struct: " + toString());
    }

    public void b(boolean z) {
        this.f819a.set(1, z);
    }

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo689a();
        while (true) {
            hy mo685a = ibVar.mo685a();
            byte b2 = mo685a.f12275a;
            if (b2 == 0) {
                ibVar.f();
                a();
                return;
            }
            switch (mo685a.f870a) {
                case 1:
                    if (b2 == 11) {
                        this.f818a = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        gv gvVar = new gv();
                        this.f817a = gvVar;
                        gvVar.a(ibVar);
                        break;
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f821b = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f822c = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f823d = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f824e = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f825f = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f826g = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f827h = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f828i = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 11:
                    if (b2 == 2) {
                        this.f820a = ibVar.mo695a();
                        a(true);
                        break;
                    }
                    break;
                case 12:
                    if (b2 == 10) {
                        this.f816a = ibVar.mo684a();
                        b(true);
                        break;
                    }
                    break;
            }
            ie.a(ibVar, b2);
            ibVar.g();
        }
    }

    public boolean b() {
        return this.f817a != null;
    }

    public void a(boolean z) {
        this.f819a.set(0, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m666a() {
        return this.f818a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m667a(hm hmVar) {
        if (hmVar == null) {
            return false;
        }
        boolean m666a = m666a();
        boolean m666a2 = hmVar.m666a();
        if ((m666a || m666a2) && !(m666a && m666a2 && this.f818a.equals(hmVar.f818a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = hmVar.b();
        if ((b2 || b3) && !(b2 && b3 && this.f817a.m589a(hmVar.f817a))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = hmVar.c();
        if ((c2 || c3) && !(c2 && c3 && this.f821b.equals(hmVar.f821b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = hmVar.d();
        if ((d2 || d3) && !(d2 && d3 && this.f822c.equals(hmVar.f822c))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = hmVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f823d.equals(hmVar.f823d))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = hmVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f824e.equals(hmVar.f824e))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hmVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f825f.equals(hmVar.f825f))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = hmVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f826g.equals(hmVar.f826g))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = hmVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f827h.equals(hmVar.f827h))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = hmVar.j();
        if ((j2 || j3) && !(j2 && j3 && this.f828i.equals(hmVar.f828i))) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = hmVar.k();
        if ((k2 || k3) && !(k2 && k3 && this.f820a == hmVar.f820a)) {
            return false;
        }
        boolean l2 = l();
        boolean l3 = hmVar.l();
        if (l2 || l3) {
            return l2 && l3 && this.f816a == hmVar.f816a;
        }
        return true;
    }
}

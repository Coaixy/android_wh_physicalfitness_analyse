package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ho implements hr<ho, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public gv f841a;

    /* renamed from: a, reason: collision with other field name */
    public String f842a;

    /* renamed from: a, reason: collision with other field name */
    public List<String> f843a;

    /* renamed from: b, reason: collision with other field name */
    public String f844b;

    /* renamed from: c, reason: collision with other field name */
    public String f845c;

    /* renamed from: d, reason: collision with other field name */
    public String f846d;

    /* renamed from: e, reason: collision with other field name */
    public String f847e;

    /* renamed from: f, reason: collision with other field name */
    public String f848f;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f840a = new ig("XmPushActionUnSubscription");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12268a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 12, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 11, 5);
    private static final hy f = new hy("", (byte) 11, 6);
    private static final hy g = new hy("", (byte) 11, 7);
    private static final hy h = new hy("", (byte) 15, 8);

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ho hoVar) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        if (!getClass().equals(hoVar.getClass())) {
            return getClass().getName().compareTo(hoVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m671a()).compareTo(Boolean.valueOf(hoVar.m671a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m671a() && (a9 = hs.a(this.f842a, hoVar.f842a)) != 0) {
            return a9;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hoVar.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a8 = hs.a(this.f841a, hoVar.f841a)) != 0) {
            return a8;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hoVar.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (c() && (a7 = hs.a(this.f844b, hoVar.f844b)) != 0) {
            return a7;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hoVar.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a6 = hs.a(this.f845c, hoVar.f845c)) != 0) {
            return a6;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hoVar.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a5 = hs.a(this.f846d, hoVar.f846d)) != 0) {
            return a5;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hoVar.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a4 = hs.a(this.f847e, hoVar.f847e)) != 0) {
            return a4;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hoVar.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a3 = hs.a(this.f848f, hoVar.f848f)) != 0) {
            return a3;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hoVar.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (!h() || (a2 = hs.a(this.f843a, hoVar.f843a)) == 0) {
            return 0;
        }
        return a2;
    }

    public ho b(String str) {
        this.f845c = str;
        return this;
    }

    public ho c(String str) {
        this.f846d = str;
        return this;
    }

    public ho d(String str) {
        this.f847e = str;
        return this;
    }

    public ho e(String str) {
        this.f848f = str;
        return this;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ho)) {
            return m672a((ho) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f847e != null;
    }

    public boolean g() {
        return this.f848f != null;
    }

    public boolean h() {
        return this.f843a != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnSubscription(");
        boolean z2 = false;
        if (m671a()) {
            sb.append("debug:");
            String str = this.f842a;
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
            gv gvVar = this.f841a;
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
        String str2 = this.f844b;
        if (str2 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f845c;
        if (str3 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("topic:");
        String str4 = this.f846d;
        if (str4 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str4);
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f847e;
            if (str5 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f848f;
            if (str6 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("aliases:");
            List<String> list = this.f843a;
            if (list == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(list);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public ho a(String str) {
        this.f844b = str;
        return this;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        a();
        ibVar.a(f840a);
        if (this.f842a != null && m671a()) {
            ibVar.a(f12268a);
            ibVar.a(this.f842a);
            ibVar.b();
        }
        if (this.f841a != null && b()) {
            ibVar.a(b);
            this.f841a.b(ibVar);
            ibVar.b();
        }
        if (this.f844b != null) {
            ibVar.a(c);
            ibVar.a(this.f844b);
            ibVar.b();
        }
        if (this.f845c != null) {
            ibVar.a(d);
            ibVar.a(this.f845c);
            ibVar.b();
        }
        if (this.f846d != null) {
            ibVar.a(e);
            ibVar.a(this.f846d);
            ibVar.b();
        }
        if (this.f847e != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f847e);
            ibVar.b();
        }
        if (this.f848f != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f848f);
            ibVar.b();
        }
        if (this.f843a != null && h()) {
            ibVar.a(h);
            ibVar.a(new hz((byte) 11, this.f843a.size()));
            Iterator<String> it = this.f843a.iterator();
            while (it.hasNext()) {
                ibVar.a(it.next());
            }
            ibVar.e();
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    public boolean c() {
        return this.f844b != null;
    }

    public boolean d() {
        return this.f845c != null;
    }

    public boolean e() {
        return this.f846d != null;
    }

    public void a() {
        if (this.f844b == null) {
            throw new ic("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f845c == null) {
            throw new ic("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f846d != null) {
            return;
        }
        throw new ic("Required field 'topic' was not present! Struct: " + toString());
    }

    public boolean b() {
        return this.f841a != null;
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
                        this.f842a = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        gv gvVar = new gv();
                        this.f841a = gvVar;
                        gvVar.a(ibVar);
                        break;
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f844b = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f845c = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f846d = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f847e = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f848f = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 8:
                    if (b2 == 15) {
                        hz mo686a = ibVar.mo686a();
                        this.f843a = new ArrayList(mo686a.f871a);
                        for (int i = 0; i < mo686a.f871a; i++) {
                            this.f843a.add(ibVar.mo690a());
                        }
                        ibVar.i();
                        break;
                    }
                    break;
            }
            ie.a(ibVar, b2);
            ibVar.g();
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m671a() {
        return this.f842a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m672a(ho hoVar) {
        if (hoVar == null) {
            return false;
        }
        boolean m671a = m671a();
        boolean m671a2 = hoVar.m671a();
        if ((m671a || m671a2) && !(m671a && m671a2 && this.f842a.equals(hoVar.f842a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = hoVar.b();
        if ((b2 || b3) && !(b2 && b3 && this.f841a.m589a(hoVar.f841a))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = hoVar.c();
        if ((c2 || c3) && !(c2 && c3 && this.f844b.equals(hoVar.f844b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = hoVar.d();
        if ((d2 || d3) && !(d2 && d3 && this.f845c.equals(hoVar.f845c))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = hoVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f846d.equals(hoVar.f846d))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = hoVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f847e.equals(hoVar.f847e))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hoVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f848f.equals(hoVar.f848f))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = hoVar.h();
        if (h2 || h3) {
            return h2 && h3 && this.f843a.equals(hoVar.f843a);
        }
        return true;
    }
}

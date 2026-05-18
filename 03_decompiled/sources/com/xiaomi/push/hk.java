package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class hk implements hr<hk, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public gv f796a;

    /* renamed from: a, reason: collision with other field name */
    public String f797a;

    /* renamed from: a, reason: collision with other field name */
    public List<String> f798a;

    /* renamed from: b, reason: collision with other field name */
    public String f799b;

    /* renamed from: c, reason: collision with other field name */
    public String f800c;

    /* renamed from: d, reason: collision with other field name */
    public String f801d;

    /* renamed from: e, reason: collision with other field name */
    public String f802e;

    /* renamed from: f, reason: collision with other field name */
    public String f803f;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f795a = new ig("XmPushActionSubscription");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12264a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 12, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 11, 5);
    private static final hy f = new hy("", (byte) 11, 6);
    private static final hy g = new hy("", (byte) 11, 7);
    private static final hy h = new hy("", (byte) 15, 8);

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hk hkVar) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        if (!getClass().equals(hkVar.getClass())) {
            return getClass().getName().compareTo(hkVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m659a()).compareTo(Boolean.valueOf(hkVar.m659a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m659a() && (a9 = hs.a(this.f797a, hkVar.f797a)) != 0) {
            return a9;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hkVar.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a8 = hs.a(this.f796a, hkVar.f796a)) != 0) {
            return a8;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hkVar.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (c() && (a7 = hs.a(this.f799b, hkVar.f799b)) != 0) {
            return a7;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hkVar.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a6 = hs.a(this.f800c, hkVar.f800c)) != 0) {
            return a6;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hkVar.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a5 = hs.a(this.f801d, hkVar.f801d)) != 0) {
            return a5;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hkVar.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a4 = hs.a(this.f802e, hkVar.f802e)) != 0) {
            return a4;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hkVar.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a3 = hs.a(this.f803f, hkVar.f803f)) != 0) {
            return a3;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hkVar.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (!h() || (a2 = hs.a(this.f798a, hkVar.f798a)) == 0) {
            return 0;
        }
        return a2;
    }

    public hk b(String str) {
        this.f800c = str;
        return this;
    }

    public hk c(String str) {
        this.f801d = str;
        return this;
    }

    public hk d(String str) {
        this.f802e = str;
        return this;
    }

    public hk e(String str) {
        this.f803f = str;
        return this;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hk)) {
            return m660a((hk) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f802e != null;
    }

    public boolean g() {
        return this.f803f != null;
    }

    public boolean h() {
        return this.f798a != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSubscription(");
        boolean z2 = false;
        if (m659a()) {
            sb.append("debug:");
            String str = this.f797a;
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
            gv gvVar = this.f796a;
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
        String str2 = this.f799b;
        if (str2 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f800c;
        if (str3 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("topic:");
        String str4 = this.f801d;
        if (str4 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str4);
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f802e;
            if (str5 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f803f;
            if (str6 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("aliases:");
            List<String> list = this.f798a;
            if (list == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(list);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public hk a(String str) {
        this.f799b = str;
        return this;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        a();
        ibVar.a(f795a);
        if (this.f797a != null && m659a()) {
            ibVar.a(f12264a);
            ibVar.a(this.f797a);
            ibVar.b();
        }
        if (this.f796a != null && b()) {
            ibVar.a(b);
            this.f796a.b(ibVar);
            ibVar.b();
        }
        if (this.f799b != null) {
            ibVar.a(c);
            ibVar.a(this.f799b);
            ibVar.b();
        }
        if (this.f800c != null) {
            ibVar.a(d);
            ibVar.a(this.f800c);
            ibVar.b();
        }
        if (this.f801d != null) {
            ibVar.a(e);
            ibVar.a(this.f801d);
            ibVar.b();
        }
        if (this.f802e != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f802e);
            ibVar.b();
        }
        if (this.f803f != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f803f);
            ibVar.b();
        }
        if (this.f798a != null && h()) {
            ibVar.a(h);
            ibVar.a(new hz((byte) 11, this.f798a.size()));
            Iterator<String> it = this.f798a.iterator();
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
        return this.f799b != null;
    }

    public boolean d() {
        return this.f800c != null;
    }

    public boolean e() {
        return this.f801d != null;
    }

    public void a() {
        if (this.f799b == null) {
            throw new ic("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f800c == null) {
            throw new ic("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f801d != null) {
            return;
        }
        throw new ic("Required field 'topic' was not present! Struct: " + toString());
    }

    public boolean b() {
        return this.f796a != null;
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
                        this.f797a = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        gv gvVar = new gv();
                        this.f796a = gvVar;
                        gvVar.a(ibVar);
                        break;
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f799b = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f800c = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f801d = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f802e = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f803f = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 8:
                    if (b2 == 15) {
                        hz mo686a = ibVar.mo686a();
                        this.f798a = new ArrayList(mo686a.f871a);
                        for (int i = 0; i < mo686a.f871a; i++) {
                            this.f798a.add(ibVar.mo690a());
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
    public boolean m659a() {
        return this.f797a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m660a(hk hkVar) {
        if (hkVar == null) {
            return false;
        }
        boolean m659a = m659a();
        boolean m659a2 = hkVar.m659a();
        if ((m659a || m659a2) && !(m659a && m659a2 && this.f797a.equals(hkVar.f797a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = hkVar.b();
        if ((b2 || b3) && !(b2 && b3 && this.f796a.m589a(hkVar.f796a))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = hkVar.c();
        if ((c2 || c3) && !(c2 && c3 && this.f799b.equals(hkVar.f799b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = hkVar.d();
        if ((d2 || d3) && !(d2 && d3 && this.f800c.equals(hkVar.f800c))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = hkVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f801d.equals(hkVar.f801d))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = hkVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f802e.equals(hkVar.f802e))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hkVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f803f.equals(hkVar.f803f))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = hkVar.h();
        if (h2 || h3) {
            return h2 && h3 && this.f798a.equals(hkVar.f798a);
        }
        return true;
    }
}

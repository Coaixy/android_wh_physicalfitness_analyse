package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class gr implements hr<gr, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public int f571a;

    /* renamed from: a, reason: collision with other field name */
    public long f572a;

    /* renamed from: a, reason: collision with other field name */
    public String f573a;

    /* renamed from: a, reason: collision with other field name */
    private BitSet f574a = new BitSet(6);

    /* renamed from: a, reason: collision with other field name */
    public boolean f575a;

    /* renamed from: b, reason: collision with other field name */
    public int f576b;

    /* renamed from: b, reason: collision with other field name */
    public boolean f577b;

    /* renamed from: c, reason: collision with other field name */
    public int f578c;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f570a = new ig("OnlineConfigItem");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12244a = new hy("", (byte) 8, 1);
    private static final hy b = new hy("", (byte) 8, 2);
    private static final hy c = new hy("", (byte) 2, 3);
    private static final hy d = new hy("", (byte) 8, 4);
    private static final hy e = new hy("", (byte) 10, 5);
    private static final hy f = new hy("", (byte) 11, 6);
    private static final hy g = new hy("", (byte) 2, 7);

    public int a() {
        return this.f571a;
    }

    public int b() {
        return this.f576b;
    }

    public int c() {
        return this.f578c;
    }

    public void d(boolean z) {
        this.f574a.set(3, z);
    }

    public void e(boolean z) {
        this.f574a.set(4, z);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof gr)) {
            return m566a((gr) obj);
        }
        return false;
    }

    public void f(boolean z) {
        this.f574a.set(5, z);
    }

    public boolean g() {
        return this.f577b;
    }

    public boolean h() {
        return this.f574a.get(5);
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("OnlineConfigItem(");
        boolean z2 = false;
        if (m565a()) {
            sb.append("key:");
            sb.append(this.f571a);
            z = false;
        } else {
            z = true;
        }
        if (m567b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("type:");
            sb.append(this.f576b);
            z = false;
        }
        if (m568c()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("clear:");
            sb.append(this.f575a);
            z = false;
        }
        if (d()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("intValue:");
            sb.append(this.f578c);
            z = false;
        }
        if (e()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("longValue:");
            sb.append(this.f572a);
            z = false;
        }
        if (f()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("stringValue:");
            String str = this.f573a;
            if (str == null) {
                str = com.igexin.push.core.b.m;
            }
            sb.append(str);
        } else {
            z2 = z;
        }
        if (h()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append("boolValue:");
            sb.append(this.f577b);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gr grVar) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        if (!getClass().equals(grVar.getClass())) {
            return getClass().getName().compareTo(grVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m565a()).compareTo(Boolean.valueOf(grVar.m565a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m565a() && (a8 = hs.a(this.f571a, grVar.f571a)) != 0) {
            return a8;
        }
        int compareTo2 = Boolean.valueOf(m567b()).compareTo(Boolean.valueOf(grVar.m567b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m567b() && (a7 = hs.a(this.f576b, grVar.f576b)) != 0) {
            return a7;
        }
        int compareTo3 = Boolean.valueOf(m568c()).compareTo(Boolean.valueOf(grVar.m568c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m568c() && (a6 = hs.a(this.f575a, grVar.f575a)) != 0) {
            return a6;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(grVar.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a5 = hs.a(this.f578c, grVar.f578c)) != 0) {
            return a5;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(grVar.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a4 = hs.a(this.f572a, grVar.f572a)) != 0) {
            return a4;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(grVar.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a3 = hs.a(this.f573a, grVar.f573a)) != 0) {
            return a3;
        }
        int compareTo7 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(grVar.h()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (!h() || (a2 = hs.a(this.f577b, grVar.f577b)) == 0) {
            return 0;
        }
        return a2;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m564a();
        ibVar.a(f570a);
        if (m565a()) {
            ibVar.a(f12244a);
            ibVar.mo694a(this.f571a);
            ibVar.b();
        }
        if (m567b()) {
            ibVar.a(b);
            ibVar.mo694a(this.f576b);
            ibVar.b();
        }
        if (m568c()) {
            ibVar.a(c);
            ibVar.a(this.f575a);
            ibVar.b();
        }
        if (d()) {
            ibVar.a(d);
            ibVar.mo694a(this.f578c);
            ibVar.b();
        }
        if (e()) {
            ibVar.a(e);
            ibVar.a(this.f572a);
            ibVar.b();
        }
        if (this.f573a != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f573a);
            ibVar.b();
        }
        if (h()) {
            ibVar.a(g);
            ibVar.a(this.f577b);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    public void c(boolean z) {
        this.f574a.set(2, z);
    }

    public boolean d() {
        return this.f574a.get(3);
    }

    public boolean e() {
        return this.f574a.get(4);
    }

    public boolean f() {
        return this.f573a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public long m562a() {
        return this.f572a;
    }

    public void b(boolean z) {
        this.f574a.set(1, z);
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m568c() {
        return this.f574a.get(2);
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m563a() {
        return this.f573a;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m567b() {
        return this.f574a.get(1);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m564a() {
    }

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo689a();
        while (true) {
            hy mo685a = ibVar.mo685a();
            byte b2 = mo685a.f12275a;
            if (b2 == 0) {
                ibVar.f();
                m564a();
                return;
            }
            switch (mo685a.f870a) {
                case 1:
                    if (b2 == 8) {
                        this.f571a = ibVar.mo683a();
                        a(true);
                        continue;
                    }
                    break;
                case 2:
                    if (b2 == 8) {
                        this.f576b = ibVar.mo683a();
                        b(true);
                        continue;
                    }
                    break;
                case 3:
                    if (b2 == 2) {
                        this.f575a = ibVar.mo695a();
                        c(true);
                        continue;
                    }
                    break;
                case 4:
                    if (b2 == 8) {
                        this.f578c = ibVar.mo683a();
                        d(true);
                        continue;
                    }
                    break;
                case 5:
                    if (b2 == 10) {
                        this.f572a = ibVar.mo684a();
                        e(true);
                        break;
                    }
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f573a = ibVar.mo690a();
                        break;
                    }
                    break;
                case 7:
                    if (b2 == 2) {
                        this.f577b = ibVar.mo695a();
                        f(true);
                        continue;
                    }
                    break;
            }
            ie.a(ibVar, b2);
            ibVar.g();
        }
    }

    public void a(boolean z) {
        this.f574a.set(0, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m565a() {
        return this.f574a.get(0);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m566a(gr grVar) {
        if (grVar == null) {
            return false;
        }
        boolean m565a = m565a();
        boolean m565a2 = grVar.m565a();
        if ((m565a || m565a2) && !(m565a && m565a2 && this.f571a == grVar.f571a)) {
            return false;
        }
        boolean m567b = m567b();
        boolean m567b2 = grVar.m567b();
        if ((m567b || m567b2) && !(m567b && m567b2 && this.f576b == grVar.f576b)) {
            return false;
        }
        boolean m568c = m568c();
        boolean m568c2 = grVar.m568c();
        if ((m568c || m568c2) && !(m568c && m568c2 && this.f575a == grVar.f575a)) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = grVar.d();
        if ((d2 || d3) && !(d2 && d3 && this.f578c == grVar.f578c)) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = grVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f572a == grVar.f572a)) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = grVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f573a.equals(grVar.f573a))) {
            return false;
        }
        boolean h = h();
        boolean h2 = grVar.h();
        if (h || h2) {
            return h && h2 && this.f577b == grVar.f577b;
        }
        return true;
    }
}

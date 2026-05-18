package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ek implements hr<ek, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public byte f401a;

    /* renamed from: a, reason: collision with other field name */
    public int f402a;

    /* renamed from: a, reason: collision with other field name */
    public String f403a;

    /* renamed from: a, reason: collision with other field name */
    private BitSet f404a = new BitSet(6);

    /* renamed from: b, reason: collision with other field name */
    public int f405b;

    /* renamed from: b, reason: collision with other field name */
    public String f406b;

    /* renamed from: c, reason: collision with other field name */
    public int f407c;

    /* renamed from: c, reason: collision with other field name */
    public String f408c;

    /* renamed from: d, reason: collision with other field name */
    public int f409d;

    /* renamed from: d, reason: collision with other field name */
    public String f410d;

    /* renamed from: e, reason: collision with other field name */
    public int f411e;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f400a = new ig("StatsEvent");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12174a = new hy("", (byte) 3, 1);
    private static final hy b = new hy("", (byte) 8, 2);
    private static final hy c = new hy("", (byte) 8, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 11, 5);
    private static final hy f = new hy("", (byte) 8, 6);
    private static final hy g = new hy("", (byte) 11, 7);
    private static final hy h = new hy("", (byte) 11, 8);
    private static final hy i = new hy("", (byte) 8, 9);
    private static final hy j = new hy("", (byte) 8, 10);

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ek ekVar) {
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
        if (!getClass().equals(ekVar.getClass())) {
            return getClass().getName().compareTo(ekVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m458a()).compareTo(Boolean.valueOf(ekVar.m458a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m458a() && (a11 = hs.a(this.f401a, ekVar.f401a)) != 0) {
            return a11;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(ekVar.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a10 = hs.a(this.f402a, ekVar.f402a)) != 0) {
            return a10;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(ekVar.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (c() && (a9 = hs.a(this.f405b, ekVar.f405b)) != 0) {
            return a9;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ekVar.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a8 = hs.a(this.f403a, ekVar.f403a)) != 0) {
            return a8;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ekVar.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a7 = hs.a(this.f406b, ekVar.f406b)) != 0) {
            return a7;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ekVar.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a6 = hs.a(this.f407c, ekVar.f407c)) != 0) {
            return a6;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ekVar.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a5 = hs.a(this.f408c, ekVar.f408c)) != 0) {
            return a5;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ekVar.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a4 = hs.a(this.f410d, ekVar.f410d)) != 0) {
            return a4;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(ekVar.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a3 = hs.a(this.f409d, ekVar.f409d)) != 0) {
            return a3;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(ekVar.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (!j() || (a2 = hs.a(this.f411e, ekVar.f411e)) == 0) {
            return 0;
        }
        return a2;
    }

    public ek b(int i2) {
        this.f405b = i2;
        c(true);
        return this;
    }

    public ek c(int i2) {
        this.f407c = i2;
        d(true);
        return this;
    }

    public ek d(int i2) {
        this.f409d = i2;
        e(true);
        return this;
    }

    public void e(boolean z) {
        this.f404a.set(4, z);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ek)) {
            return m459a((ek) obj);
        }
        return false;
    }

    public void f(boolean z) {
        this.f404a.set(5, z);
    }

    public boolean g() {
        return this.f408c != null;
    }

    public boolean h() {
        return this.f410d != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f404a.get(4);
    }

    public boolean j() {
        return this.f404a.get(5);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StatsEvent(");
        sb.append("chid:");
        sb.append((int) this.f401a);
        sb.append(", ");
        sb.append("type:");
        sb.append(this.f402a);
        sb.append(", ");
        sb.append("value:");
        sb.append(this.f405b);
        sb.append(", ");
        sb.append("connpt:");
        String str = this.f403a;
        if (str == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str);
        }
        if (e()) {
            sb.append(", ");
            sb.append("host:");
            String str2 = this.f406b;
            if (str2 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str2);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("subvalue:");
            sb.append(this.f407c);
        }
        if (g()) {
            sb.append(", ");
            sb.append("annotation:");
            String str3 = this.f408c;
            if (str3 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str3);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("user:");
            String str4 = this.f410d;
            if (str4 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str4);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("time:");
            sb.append(this.f409d);
        }
        if (j()) {
            sb.append(", ");
            sb.append("clientIp:");
            sb.append(this.f411e);
        }
        sb.append(")");
        return sb.toString();
    }

    public ek a(byte b2) {
        this.f401a = b2;
        a(true);
        return this;
    }

    public ek b(String str) {
        this.f406b = str;
        return this;
    }

    public ek c(String str) {
        this.f408c = str;
        return this;
    }

    public ek d(String str) {
        this.f410d = str;
        return this;
    }

    public boolean e() {
        return this.f406b != null;
    }

    public boolean f() {
        return this.f404a.get(3);
    }

    public ek a(int i2) {
        this.f402a = i2;
        b(true);
        return this;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        a();
        ibVar.a(f400a);
        ibVar.a(f12174a);
        ibVar.a(this.f401a);
        ibVar.b();
        ibVar.a(b);
        ibVar.mo694a(this.f402a);
        ibVar.b();
        ibVar.a(c);
        ibVar.mo694a(this.f405b);
        ibVar.b();
        if (this.f403a != null) {
            ibVar.a(d);
            ibVar.a(this.f403a);
            ibVar.b();
        }
        if (this.f406b != null && e()) {
            ibVar.a(e);
            ibVar.a(this.f406b);
            ibVar.b();
        }
        if (f()) {
            ibVar.a(f);
            ibVar.mo694a(this.f407c);
            ibVar.b();
        }
        if (this.f408c != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f408c);
            ibVar.b();
        }
        if (this.f410d != null && h()) {
            ibVar.a(h);
            ibVar.a(this.f410d);
            ibVar.b();
        }
        if (i()) {
            ibVar.a(i);
            ibVar.mo694a(this.f409d);
            ibVar.b();
        }
        if (j()) {
            ibVar.a(j);
            ibVar.mo694a(this.f411e);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    public void c(boolean z) {
        this.f404a.set(2, z);
    }

    public void d(boolean z) {
        this.f404a.set(3, z);
    }

    public ek a(String str) {
        this.f403a = str;
        return this;
    }

    public void b(boolean z) {
        this.f404a.set(1, z);
    }

    public boolean c() {
        return this.f404a.get(2);
    }

    public boolean d() {
        return this.f403a != null;
    }

    public void a() {
        if (this.f403a != null) {
            return;
        }
        throw new ic("Required field 'connpt' was not present! Struct: " + toString());
    }

    public boolean b() {
        return this.f404a.get(1);
    }

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo689a();
        while (true) {
            hy mo685a = ibVar.mo685a();
            byte b2 = mo685a.f12275a;
            if (b2 == 0) {
                ibVar.f();
                if (!m458a()) {
                    throw new ic("Required field 'chid' was not found in serialized data! Struct: " + toString());
                }
                if (!b()) {
                    throw new ic("Required field 'type' was not found in serialized data! Struct: " + toString());
                }
                if (c()) {
                    a();
                    return;
                } else {
                    throw new ic("Required field 'value' was not found in serialized data! Struct: " + toString());
                }
            }
            switch (mo685a.f870a) {
                case 1:
                    if (b2 == 3) {
                        this.f401a = ibVar.a();
                        a(true);
                        break;
                    }
                    break;
                case 2:
                    if (b2 == 8) {
                        this.f402a = ibVar.mo683a();
                        b(true);
                        continue;
                    }
                    break;
                case 3:
                    if (b2 == 8) {
                        this.f405b = ibVar.mo683a();
                        c(true);
                        continue;
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f403a = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f406b = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 6:
                    if (b2 == 8) {
                        this.f407c = ibVar.mo683a();
                        d(true);
                        continue;
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f408c = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f410d = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 9:
                    if (b2 == 8) {
                        this.f409d = ibVar.mo683a();
                        e(true);
                        continue;
                    }
                    break;
                case 10:
                    if (b2 == 8) {
                        this.f411e = ibVar.mo683a();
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
        this.f404a.set(0, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m458a() {
        return this.f404a.get(0);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m459a(ek ekVar) {
        if (ekVar == null || this.f401a != ekVar.f401a || this.f402a != ekVar.f402a || this.f405b != ekVar.f405b) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = ekVar.d();
        if ((d2 || d3) && !(d2 && d3 && this.f403a.equals(ekVar.f403a))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = ekVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f406b.equals(ekVar.f406b))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = ekVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f407c == ekVar.f407c)) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = ekVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f408c.equals(ekVar.f408c))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = ekVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f410d.equals(ekVar.f410d))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = ekVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f409d == ekVar.f409d)) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = ekVar.j();
        if (j2 || j3) {
            return j2 && j3 && this.f411e == ekVar.f411e;
        }
        return true;
    }
}

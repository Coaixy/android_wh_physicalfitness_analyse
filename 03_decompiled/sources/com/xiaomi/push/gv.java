package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class gv implements hr<gv, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public String f618a;

    /* renamed from: d, reason: collision with other field name */
    public String f623d;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f616a = new ig("Target");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12248a = new hy("", (byte) 10, 1);
    private static final hy b = new hy("", (byte) 11, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 2, 5);
    private static final hy f = new hy("", (byte) 11, 7);

    /* renamed from: a, reason: collision with other field name */
    private BitSet f619a = new BitSet(2);

    /* renamed from: a, reason: collision with other field name */
    public long f617a = 5;

    /* renamed from: b, reason: collision with other field name */
    public String f621b = "xiaomi.com";

    /* renamed from: c, reason: collision with other field name */
    public String f622c = "";

    /* renamed from: a, reason: collision with other field name */
    public boolean f620a = false;

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gv gvVar) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        if (!getClass().equals(gvVar.getClass())) {
            return getClass().getName().compareTo(gvVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m588a()).compareTo(Boolean.valueOf(gvVar.m588a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m588a() && (a7 = hs.a(this.f617a, gvVar.f617a)) != 0) {
            return a7;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(gvVar.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a6 = hs.a(this.f618a, gvVar.f618a)) != 0) {
            return a6;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(gvVar.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (c() && (a5 = hs.a(this.f621b, gvVar.f621b)) != 0) {
            return a5;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(gvVar.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a4 = hs.a(this.f622c, gvVar.f622c)) != 0) {
            return a4;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(gvVar.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a3 = hs.a(this.f620a, gvVar.f620a)) != 0) {
            return a3;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(gvVar.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (!f() || (a2 = hs.a(this.f623d, gvVar.f623d)) == 0) {
            return 0;
        }
        return a2;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        a();
        ibVar.a(f616a);
        ibVar.a(f12248a);
        ibVar.a(this.f617a);
        ibVar.b();
        if (this.f618a != null) {
            ibVar.a(b);
            ibVar.a(this.f618a);
            ibVar.b();
        }
        if (this.f621b != null && c()) {
            ibVar.a(c);
            ibVar.a(this.f621b);
            ibVar.b();
        }
        if (this.f622c != null && d()) {
            ibVar.a(d);
            ibVar.a(this.f622c);
            ibVar.b();
        }
        if (e()) {
            ibVar.a(e);
            ibVar.a(this.f620a);
            ibVar.b();
        }
        if (this.f623d != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f623d);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    public boolean c() {
        return this.f621b != null;
    }

    public boolean d() {
        return this.f622c != null;
    }

    public boolean e() {
        return this.f619a.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof gv)) {
            return m589a((gv) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f623d != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Target(");
        sb.append("channelId:");
        sb.append(this.f617a);
        sb.append(", ");
        sb.append("userId:");
        String str = this.f618a;
        if (str == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str);
        }
        if (c()) {
            sb.append(", ");
            sb.append("server:");
            String str2 = this.f621b;
            if (str2 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str2);
            }
        }
        if (d()) {
            sb.append(", ");
            sb.append("resource:");
            String str3 = this.f622c;
            if (str3 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("isPreview:");
            sb.append(this.f620a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("token:");
            String str4 = this.f623d;
            if (str4 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str4);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public void a() {
        if (this.f618a != null) {
            return;
        }
        throw new ic("Required field 'userId' was not present! Struct: " + toString());
    }

    public void b(boolean z) {
        this.f619a.set(1, z);
    }

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo689a();
        while (true) {
            hy mo685a = ibVar.mo685a();
            byte b2 = mo685a.f12275a;
            if (b2 == 0) {
                break;
            }
            short s = mo685a.f870a;
            if (s == 1) {
                if (b2 == 10) {
                    this.f617a = ibVar.mo684a();
                    a(true);
                    ibVar.g();
                }
                ie.a(ibVar, b2);
                ibVar.g();
            } else if (s == 2) {
                if (b2 == 11) {
                    this.f618a = ibVar.mo690a();
                    ibVar.g();
                }
                ie.a(ibVar, b2);
                ibVar.g();
            } else if (s == 3) {
                if (b2 == 11) {
                    this.f621b = ibVar.mo690a();
                    ibVar.g();
                }
                ie.a(ibVar, b2);
                ibVar.g();
            } else if (s == 4) {
                if (b2 == 11) {
                    this.f622c = ibVar.mo690a();
                    ibVar.g();
                }
                ie.a(ibVar, b2);
                ibVar.g();
            } else if (s != 5) {
                if (s == 7 && b2 == 11) {
                    this.f623d = ibVar.mo690a();
                    ibVar.g();
                }
                ie.a(ibVar, b2);
                ibVar.g();
            } else {
                if (b2 == 2) {
                    this.f620a = ibVar.mo695a();
                    b(true);
                    ibVar.g();
                }
                ie.a(ibVar, b2);
                ibVar.g();
            }
        }
        ibVar.f();
        if (m588a()) {
            a();
        } else {
            throw new ic("Required field 'channelId' was not found in serialized data! Struct: " + toString());
        }
    }

    public boolean b() {
        return this.f618a != null;
    }

    public void a(boolean z) {
        this.f619a.set(0, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m588a() {
        return this.f619a.get(0);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m589a(gv gvVar) {
        if (gvVar == null || this.f617a != gvVar.f617a) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = gvVar.b();
        if ((b2 || b3) && !(b2 && b3 && this.f618a.equals(gvVar.f618a))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = gvVar.c();
        if ((c2 || c3) && !(c2 && c3 && this.f621b.equals(gvVar.f621b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = gvVar.d();
        if ((d2 || d3) && !(d2 && d3 && this.f622c.equals(gvVar.f622c))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = gvVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f620a == gvVar.f620a)) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = gvVar.f();
        if (f2 || f3) {
            return f2 && f3 && this.f623d.equals(gvVar.f623d);
        }
        return true;
    }
}

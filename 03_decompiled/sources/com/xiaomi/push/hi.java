package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class hi implements hr<hi, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public long f773a;

    /* renamed from: a, reason: collision with other field name */
    public gv f774a;

    /* renamed from: a, reason: collision with other field name */
    public String f775a;

    /* renamed from: a, reason: collision with other field name */
    private BitSet f776a = new BitSet(1);

    /* renamed from: b, reason: collision with other field name */
    public String f777b;

    /* renamed from: c, reason: collision with other field name */
    public String f778c;

    /* renamed from: d, reason: collision with other field name */
    public String f779d;

    /* renamed from: e, reason: collision with other field name */
    public String f780e;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f772a = new ig("XmPushActionSendFeedbackResult");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12262a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 12, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 10, 6);
    private static final hy f = new hy("", (byte) 11, 7);
    private static final hy g = new hy("", (byte) 11, 8);

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hi hiVar) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        if (!getClass().equals(hiVar.getClass())) {
            return getClass().getName().compareTo(hiVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m648a()).compareTo(Boolean.valueOf(hiVar.m648a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m648a() && (a8 = hs.a(this.f775a, hiVar.f775a)) != 0) {
            return a8;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hiVar.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a7 = hs.a(this.f774a, hiVar.f774a)) != 0) {
            return a7;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hiVar.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (c() && (a6 = hs.a(this.f777b, hiVar.f777b)) != 0) {
            return a6;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hiVar.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a5 = hs.a(this.f778c, hiVar.f778c)) != 0) {
            return a5;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hiVar.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a4 = hs.a(this.f773a, hiVar.f773a)) != 0) {
            return a4;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hiVar.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a3 = hs.a(this.f779d, hiVar.f779d)) != 0) {
            return a3;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hiVar.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (!g() || (a2 = hs.a(this.f780e, hiVar.f780e)) == 0) {
            return 0;
        }
        return a2;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        a();
        ibVar.a(f772a);
        if (this.f775a != null && m648a()) {
            ibVar.a(f12262a);
            ibVar.a(this.f775a);
            ibVar.b();
        }
        if (this.f774a != null && b()) {
            ibVar.a(b);
            this.f774a.b(ibVar);
            ibVar.b();
        }
        if (this.f777b != null) {
            ibVar.a(c);
            ibVar.a(this.f777b);
            ibVar.b();
        }
        if (this.f778c != null) {
            ibVar.a(d);
            ibVar.a(this.f778c);
            ibVar.b();
        }
        ibVar.a(e);
        ibVar.a(this.f773a);
        ibVar.b();
        if (this.f779d != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f779d);
            ibVar.b();
        }
        if (this.f780e != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f780e);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    public boolean c() {
        return this.f777b != null;
    }

    public boolean d() {
        return this.f778c != null;
    }

    public boolean e() {
        return this.f776a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hi)) {
            return m649a((hi) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f779d != null;
    }

    public boolean g() {
        return this.f780e != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSendFeedbackResult(");
        boolean z2 = false;
        if (m648a()) {
            sb.append("debug:");
            String str = this.f775a;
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
            gv gvVar = this.f774a;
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
        String str2 = this.f777b;
        if (str2 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f778c;
        if (str3 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f773a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f779d;
            if (str4 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str5 = this.f780e;
            if (str5 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str5);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public void a() {
        if (this.f777b == null) {
            throw new ic("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f778c != null) {
            return;
        }
        throw new ic("Required field 'appId' was not present! Struct: " + toString());
    }

    public boolean b() {
        return this.f774a != null;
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
                    a();
                    return;
                } else {
                    throw new ic("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
                }
            }
            switch (mo685a.f870a) {
                case 1:
                    if (b2 == 11) {
                        this.f775a = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        gv gvVar = new gv();
                        this.f774a = gvVar;
                        gvVar.a(ibVar);
                        break;
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f777b = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f778c = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 6:
                    if (b2 == 10) {
                        this.f773a = ibVar.mo684a();
                        a(true);
                        break;
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f779d = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f780e = ibVar.mo690a();
                        continue;
                    }
                    break;
            }
            ie.a(ibVar, b2);
            ibVar.g();
        }
    }

    public void a(boolean z) {
        this.f776a.set(0, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m648a() {
        return this.f775a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m649a(hi hiVar) {
        if (hiVar == null) {
            return false;
        }
        boolean m648a = m648a();
        boolean m648a2 = hiVar.m648a();
        if ((m648a || m648a2) && !(m648a && m648a2 && this.f775a.equals(hiVar.f775a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = hiVar.b();
        if ((b2 || b3) && !(b2 && b3 && this.f774a.m589a(hiVar.f774a))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = hiVar.c();
        if ((c2 || c3) && !(c2 && c3 && this.f777b.equals(hiVar.f777b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = hiVar.d();
        if (((d2 || d3) && !(d2 && d3 && this.f778c.equals(hiVar.f778c))) || this.f773a != hiVar.f773a) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = hiVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f779d.equals(hiVar.f779d))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hiVar.g();
        if (g2 || g3) {
            return g2 && g3 && this.f780e.equals(hiVar.f780e);
        }
        return true;
    }
}

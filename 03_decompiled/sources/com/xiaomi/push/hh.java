package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class hh implements hr<hh, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public int f751a;

    /* renamed from: a, reason: collision with other field name */
    public long f752a;

    /* renamed from: a, reason: collision with other field name */
    public gv f753a;

    /* renamed from: a, reason: collision with other field name */
    public String f754a;

    /* renamed from: a, reason: collision with other field name */
    public List<String> f756a;

    /* renamed from: b, reason: collision with other field name */
    public int f758b;

    /* renamed from: b, reason: collision with other field name */
    public long f759b;

    /* renamed from: b, reason: collision with other field name */
    public String f760b;

    /* renamed from: c, reason: collision with other field name */
    public long f761c;

    /* renamed from: c, reason: collision with other field name */
    public String f762c;

    /* renamed from: d, reason: collision with other field name */
    public String f763d;

    /* renamed from: e, reason: collision with other field name */
    public String f764e;

    /* renamed from: f, reason: collision with other field name */
    public String f765f;

    /* renamed from: g, reason: collision with other field name */
    public String f766g;

    /* renamed from: h, reason: collision with other field name */
    public String f767h;

    /* renamed from: i, reason: collision with other field name */
    public String f768i;

    /* renamed from: j, reason: collision with other field name */
    public String f769j;

    /* renamed from: k, reason: collision with other field name */
    public String f770k;

    /* renamed from: l, reason: collision with other field name */
    public String f771l;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f750a = new ig("XmPushActionRegistrationResult");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12261a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 12, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 10, 6);
    private static final hy f = new hy("", (byte) 11, 7);
    private static final hy g = new hy("", (byte) 11, 8);
    private static final hy h = new hy("", (byte) 11, 9);
    private static final hy i = new hy("", (byte) 11, 10);
    private static final hy j = new hy("", (byte) 10, 11);
    private static final hy k = new hy("", (byte) 11, 12);
    private static final hy l = new hy("", (byte) 11, 13);
    private static final hy m = new hy("", (byte) 10, 14);
    private static final hy n = new hy("", (byte) 11, 15);
    private static final hy o = new hy("", (byte) 8, 16);
    private static final hy p = new hy("", (byte) 11, 17);
    private static final hy q = new hy("", (byte) 8, 18);
    private static final hy r = new hy("", (byte) 11, 19);
    private static final hy s = new hy("", (byte) 2, 20);
    private static final hy t = new hy("", (byte) 15, 21);

    /* renamed from: a, reason: collision with other field name */
    private BitSet f755a = new BitSet(6);

    /* renamed from: a, reason: collision with other field name */
    public boolean f757a = false;

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hh hhVar) {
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
        int a14;
        int a15;
        int a16;
        int a17;
        int a18;
        int a19;
        int a20;
        int a21;
        if (!getClass().equals(hhVar.getClass())) {
            return getClass().getName().compareTo(hhVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m644a()).compareTo(Boolean.valueOf(hhVar.m644a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m644a() && (a21 = hs.a(this.f754a, hhVar.f754a)) != 0) {
            return a21;
        }
        int compareTo2 = Boolean.valueOf(m646b()).compareTo(Boolean.valueOf(hhVar.m646b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m646b() && (a20 = hs.a(this.f753a, hhVar.f753a)) != 0) {
            return a20;
        }
        int compareTo3 = Boolean.valueOf(m647c()).compareTo(Boolean.valueOf(hhVar.m647c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m647c() && (a19 = hs.a(this.f760b, hhVar.f760b)) != 0) {
            return a19;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hhVar.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a18 = hs.a(this.f762c, hhVar.f762c)) != 0) {
            return a18;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hhVar.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a17 = hs.a(this.f752a, hhVar.f752a)) != 0) {
            return a17;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hhVar.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a16 = hs.a(this.f763d, hhVar.f763d)) != 0) {
            return a16;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hhVar.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a15 = hs.a(this.f764e, hhVar.f764e)) != 0) {
            return a15;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hhVar.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a14 = hs.a(this.f765f, hhVar.f765f)) != 0) {
            return a14;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hhVar.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a13 = hs.a(this.f766g, hhVar.f766g)) != 0) {
            return a13;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hhVar.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (j() && (a12 = hs.a(this.f759b, hhVar.f759b)) != 0) {
            return a12;
        }
        int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(hhVar.k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (k() && (a11 = hs.a(this.f767h, hhVar.f767h)) != 0) {
            return a11;
        }
        int compareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(hhVar.l()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (l() && (a10 = hs.a(this.f768i, hhVar.f768i)) != 0) {
            return a10;
        }
        int compareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(hhVar.m()));
        if (compareTo13 != 0) {
            return compareTo13;
        }
        if (m() && (a9 = hs.a(this.f761c, hhVar.f761c)) != 0) {
            return a9;
        }
        int compareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(hhVar.n()));
        if (compareTo14 != 0) {
            return compareTo14;
        }
        if (n() && (a8 = hs.a(this.f769j, hhVar.f769j)) != 0) {
            return a8;
        }
        int compareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(hhVar.o()));
        if (compareTo15 != 0) {
            return compareTo15;
        }
        if (o() && (a7 = hs.a(this.f751a, hhVar.f751a)) != 0) {
            return a7;
        }
        int compareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(hhVar.p()));
        if (compareTo16 != 0) {
            return compareTo16;
        }
        if (p() && (a6 = hs.a(this.f770k, hhVar.f770k)) != 0) {
            return a6;
        }
        int compareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(hhVar.q()));
        if (compareTo17 != 0) {
            return compareTo17;
        }
        if (q() && (a5 = hs.a(this.f758b, hhVar.f758b)) != 0) {
            return a5;
        }
        int compareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(hhVar.r()));
        if (compareTo18 != 0) {
            return compareTo18;
        }
        if (r() && (a4 = hs.a(this.f771l, hhVar.f771l)) != 0) {
            return a4;
        }
        int compareTo19 = Boolean.valueOf(s()).compareTo(Boolean.valueOf(hhVar.s()));
        if (compareTo19 != 0) {
            return compareTo19;
        }
        if (s() && (a3 = hs.a(this.f757a, hhVar.f757a)) != 0) {
            return a3;
        }
        int compareTo20 = Boolean.valueOf(t()).compareTo(Boolean.valueOf(hhVar.t()));
        if (compareTo20 != 0) {
            return compareTo20;
        }
        if (!t() || (a2 = hs.a(this.f756a, hhVar.f756a)) == 0) {
            return 0;
        }
        return a2;
    }

    public String b() {
        return this.f765f;
    }

    public String c() {
        return this.f766g;
    }

    public void d(boolean z) {
        this.f755a.set(3, z);
    }

    public void e(boolean z) {
        this.f755a.set(4, z);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hh)) {
            return m645a((hh) obj);
        }
        return false;
    }

    public void f(boolean z) {
        this.f755a.set(5, z);
    }

    public boolean g() {
        return this.f764e != null;
    }

    public boolean h() {
        return this.f765f != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f766g != null;
    }

    public boolean j() {
        return this.f755a.get(1);
    }

    public boolean k() {
        return this.f767h != null;
    }

    public boolean l() {
        return this.f768i != null;
    }

    public boolean m() {
        return this.f755a.get(2);
    }

    public boolean n() {
        return this.f769j != null;
    }

    public boolean o() {
        return this.f755a.get(3);
    }

    public boolean p() {
        return this.f770k != null;
    }

    public boolean q() {
        return this.f755a.get(4);
    }

    public boolean r() {
        return this.f771l != null;
    }

    public boolean s() {
        return this.f755a.get(5);
    }

    public boolean t() {
        return this.f756a != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionRegistrationResult(");
        boolean z2 = false;
        if (m644a()) {
            sb.append("debug:");
            String str = this.f754a;
            if (str == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m646b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            gv gvVar = this.f753a;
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
        String str2 = this.f760b;
        if (str2 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(com.xiaomi.push.service.aj.a(str2));
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f762c;
        if (str3 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f752a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f763d;
            if (str4 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("regId:");
            String str5 = this.f764e;
            if (str5 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str5);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f766g;
            if (str6 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("registeredAt:");
            sb.append(this.f759b);
        }
        if (k()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str7 = this.f767h;
            if (str7 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str7);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("clientId:");
            String str8 = this.f768i;
            if (str8 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str8);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("costTime:");
            sb.append(this.f761c);
        }
        if (n()) {
            sb.append(", ");
            sb.append("appVersion:");
            String str9 = this.f769j;
            if (str9 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str9);
            }
        }
        if (o()) {
            sb.append(", ");
            sb.append("pushSdkVersionCode:");
            sb.append(this.f751a);
        }
        if (p()) {
            sb.append(", ");
            sb.append("hybridPushEndpoint:");
            String str10 = this.f770k;
            if (str10 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str10);
            }
        }
        if (q()) {
            sb.append(", ");
            sb.append("appVersionCode:");
            sb.append(this.f758b);
        }
        if (r()) {
            sb.append(", ");
            sb.append("region:");
            String str11 = this.f771l;
            if (str11 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str11);
            }
        }
        if (s()) {
            sb.append(", ");
            sb.append("isHybridFrame:");
            sb.append(this.f757a);
        }
        if (t()) {
            sb.append(", ");
            sb.append("autoMarkPkgs:");
            List<String> list = this.f756a;
            if (list == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(list);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public long a() {
        return this.f752a;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m643a();
        ibVar.a(f750a);
        if (this.f754a != null && m644a()) {
            ibVar.a(f12261a);
            ibVar.a(this.f754a);
            ibVar.b();
        }
        if (this.f753a != null && m646b()) {
            ibVar.a(b);
            this.f753a.b(ibVar);
            ibVar.b();
        }
        if (this.f760b != null) {
            ibVar.a(c);
            ibVar.a(this.f760b);
            ibVar.b();
        }
        if (this.f762c != null) {
            ibVar.a(d);
            ibVar.a(this.f762c);
            ibVar.b();
        }
        ibVar.a(e);
        ibVar.a(this.f752a);
        ibVar.b();
        if (this.f763d != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f763d);
            ibVar.b();
        }
        if (this.f764e != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f764e);
            ibVar.b();
        }
        if (this.f765f != null && h()) {
            ibVar.a(h);
            ibVar.a(this.f765f);
            ibVar.b();
        }
        if (this.f766g != null && i()) {
            ibVar.a(i);
            ibVar.a(this.f766g);
            ibVar.b();
        }
        if (j()) {
            ibVar.a(j);
            ibVar.a(this.f759b);
            ibVar.b();
        }
        if (this.f767h != null && k()) {
            ibVar.a(k);
            ibVar.a(this.f767h);
            ibVar.b();
        }
        if (this.f768i != null && l()) {
            ibVar.a(l);
            ibVar.a(this.f768i);
            ibVar.b();
        }
        if (m()) {
            ibVar.a(m);
            ibVar.a(this.f761c);
            ibVar.b();
        }
        if (this.f769j != null && n()) {
            ibVar.a(n);
            ibVar.a(this.f769j);
            ibVar.b();
        }
        if (o()) {
            ibVar.a(o);
            ibVar.mo694a(this.f751a);
            ibVar.b();
        }
        if (this.f770k != null && p()) {
            ibVar.a(p);
            ibVar.a(this.f770k);
            ibVar.b();
        }
        if (q()) {
            ibVar.a(q);
            ibVar.mo694a(this.f758b);
            ibVar.b();
        }
        if (this.f771l != null && r()) {
            ibVar.a(r);
            ibVar.a(this.f771l);
            ibVar.b();
        }
        if (s()) {
            ibVar.a(s);
            ibVar.a(this.f757a);
            ibVar.b();
        }
        if (this.f756a != null && t()) {
            ibVar.a(t);
            ibVar.a(new hz((byte) 11, this.f756a.size()));
            Iterator<String> it = this.f756a.iterator();
            while (it.hasNext()) {
                ibVar.a(it.next());
            }
            ibVar.e();
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    public void c(boolean z) {
        this.f755a.set(2, z);
    }

    public boolean d() {
        return this.f762c != null;
    }

    public boolean e() {
        return this.f755a.get(0);
    }

    public boolean f() {
        return this.f763d != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m641a() {
        return this.f760b;
    }

    public void b(boolean z) {
        this.f755a.set(1, z);
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m647c() {
        return this.f760b != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public List<String> m642a() {
        return this.f756a;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m646b() {
        return this.f753a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m643a() {
        if (this.f760b == null) {
            throw new ic("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f762c != null) {
            return;
        }
        throw new ic("Required field 'appId' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo689a();
        while (true) {
            hy mo685a = ibVar.mo685a();
            byte b2 = mo685a.f12275a;
            if (b2 == 0) {
                ibVar.f();
                if (!e()) {
                    throw new ic("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
                }
                m643a();
                return;
            }
            switch (mo685a.f870a) {
                case 1:
                    if (b2 == 11) {
                        this.f754a = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        gv gvVar = new gv();
                        this.f753a = gvVar;
                        gvVar.a(ibVar);
                        break;
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f760b = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f762c = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 6:
                    if (b2 == 10) {
                        this.f752a = ibVar.mo684a();
                        a(true);
                        continue;
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f763d = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f764e = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f765f = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f766g = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 11:
                    if (b2 == 10) {
                        this.f759b = ibVar.mo684a();
                        b(true);
                        continue;
                    }
                    break;
                case 12:
                    if (b2 == 11) {
                        this.f767h = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 13:
                    if (b2 == 11) {
                        this.f768i = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 14:
                    if (b2 == 10) {
                        this.f761c = ibVar.mo684a();
                        c(true);
                        continue;
                    }
                    break;
                case 15:
                    if (b2 == 11) {
                        this.f769j = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 16:
                    if (b2 == 8) {
                        this.f751a = ibVar.mo683a();
                        d(true);
                        continue;
                    }
                    break;
                case 17:
                    if (b2 == 11) {
                        this.f770k = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 18:
                    if (b2 == 8) {
                        this.f758b = ibVar.mo683a();
                        e(true);
                        continue;
                    }
                    break;
                case 19:
                    if (b2 == 11) {
                        this.f771l = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 20:
                    if (b2 == 2) {
                        this.f757a = ibVar.mo695a();
                        f(true);
                        break;
                    }
                    break;
                case 21:
                    if (b2 == 15) {
                        hz mo686a = ibVar.mo686a();
                        this.f756a = new ArrayList(mo686a.f871a);
                        for (int i2 = 0; i2 < mo686a.f871a; i2++) {
                            this.f756a.add(ibVar.mo690a());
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

    public void a(boolean z) {
        this.f755a.set(0, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m644a() {
        return this.f754a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m645a(hh hhVar) {
        if (hhVar == null) {
            return false;
        }
        boolean m644a = m644a();
        boolean m644a2 = hhVar.m644a();
        if ((m644a || m644a2) && !(m644a && m644a2 && this.f754a.equals(hhVar.f754a))) {
            return false;
        }
        boolean m646b = m646b();
        boolean m646b2 = hhVar.m646b();
        if ((m646b || m646b2) && !(m646b && m646b2 && this.f753a.m589a(hhVar.f753a))) {
            return false;
        }
        boolean m647c = m647c();
        boolean m647c2 = hhVar.m647c();
        if ((m647c || m647c2) && !(m647c && m647c2 && this.f760b.equals(hhVar.f760b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = hhVar.d();
        if (((d2 || d3) && !(d2 && d3 && this.f762c.equals(hhVar.f762c))) || this.f752a != hhVar.f752a) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = hhVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f763d.equals(hhVar.f763d))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hhVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f764e.equals(hhVar.f764e))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = hhVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f765f.equals(hhVar.f765f))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = hhVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f766g.equals(hhVar.f766g))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = hhVar.j();
        if ((j2 || j3) && !(j2 && j3 && this.f759b == hhVar.f759b)) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = hhVar.k();
        if ((k2 || k3) && !(k2 && k3 && this.f767h.equals(hhVar.f767h))) {
            return false;
        }
        boolean l2 = l();
        boolean l3 = hhVar.l();
        if ((l2 || l3) && !(l2 && l3 && this.f768i.equals(hhVar.f768i))) {
            return false;
        }
        boolean m2 = m();
        boolean m3 = hhVar.m();
        if ((m2 || m3) && !(m2 && m3 && this.f761c == hhVar.f761c)) {
            return false;
        }
        boolean n2 = n();
        boolean n3 = hhVar.n();
        if ((n2 || n3) && !(n2 && n3 && this.f769j.equals(hhVar.f769j))) {
            return false;
        }
        boolean o2 = o();
        boolean o3 = hhVar.o();
        if ((o2 || o3) && !(o2 && o3 && this.f751a == hhVar.f751a)) {
            return false;
        }
        boolean p2 = p();
        boolean p3 = hhVar.p();
        if ((p2 || p3) && !(p2 && p3 && this.f770k.equals(hhVar.f770k))) {
            return false;
        }
        boolean q2 = q();
        boolean q3 = hhVar.q();
        if ((q2 || q3) && !(q2 && q3 && this.f758b == hhVar.f758b)) {
            return false;
        }
        boolean r2 = r();
        boolean r3 = hhVar.r();
        if ((r2 || r3) && !(r2 && r3 && this.f771l.equals(hhVar.f771l))) {
            return false;
        }
        boolean s2 = s();
        boolean s3 = hhVar.s();
        if ((s2 || s3) && !(s2 && s3 && this.f757a == hhVar.f757a)) {
            return false;
        }
        boolean t2 = t();
        boolean t3 = hhVar.t();
        if (t2 || t3) {
            return t2 && t3 && this.f756a.equals(hhVar.f756a);
        }
        return true;
    }
}

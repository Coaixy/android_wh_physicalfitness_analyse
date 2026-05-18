package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class hb implements hr<hb, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public long f677a;

    /* renamed from: a, reason: collision with other field name */
    public gv f678a;

    /* renamed from: a, reason: collision with other field name */
    public String f679a;

    /* renamed from: a, reason: collision with other field name */
    public List<String> f681a;

    /* renamed from: b, reason: collision with other field name */
    public String f683b;

    /* renamed from: c, reason: collision with other field name */
    public String f684c;

    /* renamed from: d, reason: collision with other field name */
    public String f685d;

    /* renamed from: e, reason: collision with other field name */
    public String f686e;

    /* renamed from: f, reason: collision with other field name */
    public String f687f;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f676a = new ig("XmPushActionCommandResult");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12255a = new hy("", (byte) 12, 2);
    private static final hy b = new hy("", (byte) 11, 3);
    private static final hy c = new hy("", (byte) 11, 4);
    private static final hy d = new hy("", (byte) 11, 5);
    private static final hy e = new hy("", (byte) 10, 7);
    private static final hy f = new hy("", (byte) 11, 8);
    private static final hy g = new hy("", (byte) 11, 9);
    private static final hy h = new hy("", (byte) 15, 10);
    private static final hy i = new hy("", (byte) 11, 12);
    private static final hy j = new hy("", (byte) 2, 13);

    /* renamed from: a, reason: collision with other field name */
    private BitSet f680a = new BitSet(2);

    /* renamed from: a, reason: collision with other field name */
    public boolean f682a = true;

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hb hbVar) {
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
        if (!getClass().equals(hbVar.getClass())) {
            return getClass().getName().compareTo(hbVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m607a()).compareTo(Boolean.valueOf(hbVar.m607a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m607a() && (a11 = hs.a(this.f678a, hbVar.f678a)) != 0) {
            return a11;
        }
        int compareTo2 = Boolean.valueOf(m609b()).compareTo(Boolean.valueOf(hbVar.m609b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m609b() && (a10 = hs.a(this.f679a, hbVar.f679a)) != 0) {
            return a10;
        }
        int compareTo3 = Boolean.valueOf(m610c()).compareTo(Boolean.valueOf(hbVar.m610c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m610c() && (a9 = hs.a(this.f683b, hbVar.f683b)) != 0) {
            return a9;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hbVar.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a8 = hs.a(this.f684c, hbVar.f684c)) != 0) {
            return a8;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hbVar.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a7 = hs.a(this.f677a, hbVar.f677a)) != 0) {
            return a7;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hbVar.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a6 = hs.a(this.f685d, hbVar.f685d)) != 0) {
            return a6;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hbVar.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a5 = hs.a(this.f686e, hbVar.f686e)) != 0) {
            return a5;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hbVar.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a4 = hs.a(this.f681a, hbVar.f681a)) != 0) {
            return a4;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hbVar.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a3 = hs.a(this.f687f, hbVar.f687f)) != 0) {
            return a3;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hbVar.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (!j() || (a2 = hs.a(this.f682a, hbVar.f682a)) == 0) {
            return 0;
        }
        return a2;
    }

    public String b() {
        return this.f684c;
    }

    public String c() {
        return this.f687f;
    }

    public boolean d() {
        return this.f684c != null;
    }

    public boolean e() {
        return this.f680a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hb)) {
            return m608a((hb) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f685d != null;
    }

    public boolean g() {
        return this.f686e != null;
    }

    public boolean h() {
        return this.f681a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f687f != null;
    }

    public boolean j() {
        return this.f680a.get(1);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCommandResult(");
        if (m607a()) {
            sb.append("target:");
            gv gvVar = this.f678a;
            if (gvVar == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(gvVar);
            }
            sb.append(", ");
        }
        sb.append("id:");
        String str = this.f679a;
        if (str == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f683b;
        if (str2 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("cmdName:");
        String str3 = this.f684c;
        if (str3 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f677a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f685d;
            if (str4 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f686e;
            if (str5 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("cmdArgs:");
            List<String> list = this.f681a;
            if (list == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(list);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f687f;
            if (str6 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("response2Client:");
            sb.append(this.f682a);
        }
        sb.append(")");
        return sb.toString();
    }

    public String a() {
        return this.f679a;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m606a();
        ibVar.a(f676a);
        if (this.f678a != null && m607a()) {
            ibVar.a(f12255a);
            this.f678a.b(ibVar);
            ibVar.b();
        }
        if (this.f679a != null) {
            ibVar.a(b);
            ibVar.a(this.f679a);
            ibVar.b();
        }
        if (this.f683b != null) {
            ibVar.a(c);
            ibVar.a(this.f683b);
            ibVar.b();
        }
        if (this.f684c != null) {
            ibVar.a(d);
            ibVar.a(this.f684c);
            ibVar.b();
        }
        ibVar.a(e);
        ibVar.a(this.f677a);
        ibVar.b();
        if (this.f685d != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f685d);
            ibVar.b();
        }
        if (this.f686e != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f686e);
            ibVar.b();
        }
        if (this.f681a != null && h()) {
            ibVar.a(h);
            ibVar.a(new hz((byte) 11, this.f681a.size()));
            Iterator<String> it = this.f681a.iterator();
            while (it.hasNext()) {
                ibVar.a(it.next());
            }
            ibVar.e();
            ibVar.b();
        }
        if (this.f687f != null && i()) {
            ibVar.a(i);
            ibVar.a(this.f687f);
            ibVar.b();
        }
        if (j()) {
            ibVar.a(j);
            ibVar.a(this.f682a);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m610c() {
        return this.f683b != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public List<String> m605a() {
        return this.f681a;
    }

    public void b(boolean z) {
        this.f680a.set(1, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m606a() {
        if (this.f679a == null) {
            throw new ic("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f683b == null) {
            throw new ic("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f684c != null) {
            return;
        }
        throw new ic("Required field 'cmdName' was not present! Struct: " + toString());
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m609b() {
        return this.f679a != null;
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
                m606a();
                return;
            }
            switch (mo685a.f870a) {
                case 2:
                    if (b2 == 12) {
                        gv gvVar = new gv();
                        this.f678a = gvVar;
                        gvVar.a(ibVar);
                        break;
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f679a = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f683b = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f684c = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 7:
                    if (b2 == 10) {
                        this.f677a = ibVar.mo684a();
                        a(true);
                        break;
                    }
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f685d = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f686e = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 10:
                    if (b2 == 15) {
                        hz mo686a = ibVar.mo686a();
                        this.f681a = new ArrayList(mo686a.f871a);
                        for (int i2 = 0; i2 < mo686a.f871a; i2++) {
                            this.f681a.add(ibVar.mo690a());
                        }
                        ibVar.i();
                        break;
                    }
                    break;
                case 12:
                    if (b2 == 11) {
                        this.f687f = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 13:
                    if (b2 == 2) {
                        this.f682a = ibVar.mo695a();
                        b(true);
                        break;
                    }
                    break;
            }
            ie.a(ibVar, b2);
            ibVar.g();
        }
    }

    public void a(boolean z) {
        this.f680a.set(0, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m607a() {
        return this.f678a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m608a(hb hbVar) {
        if (hbVar == null) {
            return false;
        }
        boolean m607a = m607a();
        boolean m607a2 = hbVar.m607a();
        if ((m607a || m607a2) && !(m607a && m607a2 && this.f678a.m589a(hbVar.f678a))) {
            return false;
        }
        boolean m609b = m609b();
        boolean m609b2 = hbVar.m609b();
        if ((m609b || m609b2) && !(m609b && m609b2 && this.f679a.equals(hbVar.f679a))) {
            return false;
        }
        boolean m610c = m610c();
        boolean m610c2 = hbVar.m610c();
        if ((m610c || m610c2) && !(m610c && m610c2 && this.f683b.equals(hbVar.f683b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = hbVar.d();
        if (((d2 || d3) && !(d2 && d3 && this.f684c.equals(hbVar.f684c))) || this.f677a != hbVar.f677a) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = hbVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f685d.equals(hbVar.f685d))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hbVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f686e.equals(hbVar.f686e))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = hbVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f681a.equals(hbVar.f681a))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = hbVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f687f.equals(hbVar.f687f))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = hbVar.j();
        if (j2 || j3) {
            return j2 && j3 && this.f682a == hbVar.f682a;
        }
        return true;
    }
}

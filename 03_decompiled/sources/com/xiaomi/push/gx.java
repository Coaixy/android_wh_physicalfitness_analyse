package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class gx implements hr<gx, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public gv f648a;

    /* renamed from: a, reason: collision with other field name */
    public String f649a;

    /* renamed from: a, reason: collision with other field name */
    public Map<String, String> f651a;

    /* renamed from: b, reason: collision with other field name */
    public String f652b;

    /* renamed from: c, reason: collision with other field name */
    public String f653c;

    /* renamed from: d, reason: collision with other field name */
    public String f654d;

    /* renamed from: e, reason: collision with other field name */
    public String f655e;

    /* renamed from: f, reason: collision with other field name */
    public String f656f;

    /* renamed from: g, reason: collision with other field name */
    public String f657g;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f646a = new ig("XmPushActionAckNotification");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12250a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 12, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 11, 5);
    private static final hy f = new hy("", (byte) 10, 7);
    private static final hy g = new hy("", (byte) 11, 8);
    private static final hy h = new hy("", (byte) 13, 9);
    private static final hy i = new hy("", (byte) 11, 10);
    private static final hy j = new hy("", (byte) 11, 11);

    /* renamed from: a, reason: collision with other field name */
    private BitSet f650a = new BitSet(1);

    /* renamed from: a, reason: collision with other field name */
    public long f647a = 0;

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gx gxVar) {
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
        if (!getClass().equals(gxVar.getClass())) {
            return getClass().getName().compareTo(gxVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m594a()).compareTo(Boolean.valueOf(gxVar.m594a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m594a() && (a11 = hs.a(this.f649a, gxVar.f649a)) != 0) {
            return a11;
        }
        int compareTo2 = Boolean.valueOf(m596b()).compareTo(Boolean.valueOf(gxVar.m596b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m596b() && (a10 = hs.a(this.f648a, gxVar.f648a)) != 0) {
            return a10;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(gxVar.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (c() && (a9 = hs.a(this.f652b, gxVar.f652b)) != 0) {
            return a9;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(gxVar.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a8 = hs.a(this.f653c, gxVar.f653c)) != 0) {
            return a8;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(gxVar.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a7 = hs.a(this.f654d, gxVar.f654d)) != 0) {
            return a7;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(gxVar.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a6 = hs.a(this.f647a, gxVar.f647a)) != 0) {
            return a6;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(gxVar.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a5 = hs.a(this.f655e, gxVar.f655e)) != 0) {
            return a5;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(gxVar.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a4 = hs.a(this.f651a, gxVar.f651a)) != 0) {
            return a4;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(gxVar.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a3 = hs.a(this.f656f, gxVar.f656f)) != 0) {
            return a3;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(gxVar.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (!j() || (a2 = hs.a(this.f657g, gxVar.f657g)) == 0) {
            return 0;
        }
        return a2;
    }

    public gx b(String str) {
        this.f653c = str;
        return this;
    }

    public gx c(String str) {
        this.f654d = str;
        return this;
    }

    public gx d(String str) {
        this.f655e = str;
        return this;
    }

    public gx e(String str) {
        this.f656f = str;
        return this;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof gx)) {
            return m595a((gx) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f650a.get(0);
    }

    public boolean g() {
        return this.f655e != null;
    }

    public boolean h() {
        return this.f651a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f656f != null;
    }

    public boolean j() {
        return this.f657g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionAckNotification(");
        boolean z2 = false;
        if (m594a()) {
            sb.append("debug:");
            String str = this.f649a;
            if (str == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m596b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            gv gvVar = this.f648a;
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
        String str2 = this.f652b;
        if (str2 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str2);
        }
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f653c;
            if (str3 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("type:");
            String str4 = this.f654d;
            if (str4 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str4);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f647a);
        }
        if (g()) {
            sb.append(", ");
            sb.append("reason:");
            String str5 = this.f655e;
            if (str5 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f651a;
            if (map == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(map);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f656f;
            if (str6 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f657g;
            if (str7 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str7);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public gx a(long j2) {
        this.f647a = j2;
        a(true);
        return this;
    }

    public String b() {
        return this.f654d;
    }

    public boolean c() {
        return this.f652b != null;
    }

    public boolean d() {
        return this.f653c != null;
    }

    public boolean e() {
        return this.f654d != null;
    }

    public gx a(gv gvVar) {
        this.f648a = gvVar;
        return this;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m593a();
        ibVar.a(f646a);
        if (this.f649a != null && m594a()) {
            ibVar.a(f12250a);
            ibVar.a(this.f649a);
            ibVar.b();
        }
        if (this.f648a != null && m596b()) {
            ibVar.a(b);
            this.f648a.b(ibVar);
            ibVar.b();
        }
        if (this.f652b != null) {
            ibVar.a(c);
            ibVar.a(this.f652b);
            ibVar.b();
        }
        if (this.f653c != null && d()) {
            ibVar.a(d);
            ibVar.a(this.f653c);
            ibVar.b();
        }
        if (this.f654d != null && e()) {
            ibVar.a(e);
            ibVar.a(this.f654d);
            ibVar.b();
        }
        if (f()) {
            ibVar.a(f);
            ibVar.a(this.f647a);
            ibVar.b();
        }
        if (this.f655e != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f655e);
            ibVar.b();
        }
        if (this.f651a != null && h()) {
            ibVar.a(h);
            ibVar.a(new ia((byte) 11, (byte) 11, this.f651a.size()));
            for (Map.Entry<String, String> entry : this.f651a.entrySet()) {
                ibVar.a(entry.getKey());
                ibVar.a(entry.getValue());
            }
            ibVar.d();
            ibVar.b();
        }
        if (this.f656f != null && i()) {
            ibVar.a(i);
            ibVar.a(this.f656f);
            ibVar.b();
        }
        if (this.f657g != null && j()) {
            ibVar.a(j);
            ibVar.a(this.f657g);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    public gx a(String str) {
        this.f652b = str;
        return this;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m596b() {
        return this.f648a != null;
    }

    public String a() {
        return this.f652b;
    }

    /* renamed from: a, reason: collision with other method in class */
    public Map<String, String> m592a() {
        return this.f651a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m593a() {
        if (this.f652b != null) {
            return;
        }
        throw new ic("Required field 'id' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo689a();
        while (true) {
            hy mo685a = ibVar.mo685a();
            byte b2 = mo685a.f12275a;
            if (b2 == 0) {
                ibVar.f();
                m593a();
                return;
            }
            switch (mo685a.f870a) {
                case 1:
                    if (b2 == 11) {
                        this.f649a = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        gv gvVar = new gv();
                        this.f648a = gvVar;
                        gvVar.a(ibVar);
                        break;
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f652b = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f653c = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f654d = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 7:
                    if (b2 == 10) {
                        this.f647a = ibVar.mo684a();
                        a(true);
                        break;
                    }
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f655e = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 9:
                    if (b2 == 13) {
                        ia mo687a = ibVar.mo687a();
                        this.f651a = new HashMap(mo687a.f874a * 2);
                        for (int i2 = 0; i2 < mo687a.f874a; i2++) {
                            this.f651a.put(ibVar.mo690a(), ibVar.mo690a());
                        }
                        ibVar.h();
                        break;
                    }
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f656f = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 11:
                    if (b2 == 11) {
                        this.f657g = ibVar.mo690a();
                        continue;
                    }
                    break;
            }
            ie.a(ibVar, b2);
            ibVar.g();
        }
    }

    public void a(boolean z) {
        this.f650a.set(0, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m594a() {
        return this.f649a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m595a(gx gxVar) {
        if (gxVar == null) {
            return false;
        }
        boolean m594a = m594a();
        boolean m594a2 = gxVar.m594a();
        if ((m594a || m594a2) && !(m594a && m594a2 && this.f649a.equals(gxVar.f649a))) {
            return false;
        }
        boolean m596b = m596b();
        boolean m596b2 = gxVar.m596b();
        if ((m596b || m596b2) && !(m596b && m596b2 && this.f648a.m589a(gxVar.f648a))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = gxVar.c();
        if ((c2 || c3) && !(c2 && c3 && this.f652b.equals(gxVar.f652b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = gxVar.d();
        if ((d2 || d3) && !(d2 && d3 && this.f653c.equals(gxVar.f653c))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = gxVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f654d.equals(gxVar.f654d))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = gxVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f647a == gxVar.f647a)) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = gxVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f655e.equals(gxVar.f655e))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = gxVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f651a.equals(gxVar.f651a))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = gxVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f656f.equals(gxVar.f656f))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = gxVar.j();
        if (j2 || j3) {
            return j2 && j3 && this.f657g.equals(gxVar.f657g);
        }
        return true;
    }
}

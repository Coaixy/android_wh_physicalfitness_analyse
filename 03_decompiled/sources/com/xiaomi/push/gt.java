package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class gt implements hr<gt, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public int f600a;

    /* renamed from: a, reason: collision with other field name */
    public long f601a;

    /* renamed from: a, reason: collision with other field name */
    public String f602a;

    /* renamed from: a, reason: collision with other field name */
    private BitSet f603a;

    /* renamed from: a, reason: collision with other field name */
    public Map<String, String> f604a;

    /* renamed from: a, reason: collision with other field name */
    public boolean f605a;

    /* renamed from: b, reason: collision with other field name */
    public int f606b;

    /* renamed from: b, reason: collision with other field name */
    public String f607b;

    /* renamed from: b, reason: collision with other field name */
    public Map<String, String> f608b;

    /* renamed from: c, reason: collision with other field name */
    public int f609c;

    /* renamed from: c, reason: collision with other field name */
    public String f610c;

    /* renamed from: c, reason: collision with other field name */
    public Map<String, String> f611c;

    /* renamed from: d, reason: collision with other field name */
    public String f612d;

    /* renamed from: e, reason: collision with other field name */
    public String f613e;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f599a = new ig("PushMetaInfo");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12246a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 10, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 11, 5);
    private static final hy f = new hy("", (byte) 8, 6);
    private static final hy g = new hy("", (byte) 11, 7);
    private static final hy h = new hy("", (byte) 8, 8);
    private static final hy i = new hy("", (byte) 8, 9);
    private static final hy j = new hy("", (byte) 13, 10);
    private static final hy k = new hy("", (byte) 13, 11);
    private static final hy l = new hy("", (byte) 2, 12);
    private static final hy m = new hy("", (byte) 13, 13);

    public gt() {
        this.f603a = new BitSet(5);
        this.f605a = false;
    }

    public int a() {
        return this.f600a;
    }

    public int b() {
        return this.f606b;
    }

    public int c() {
        return this.f609c;
    }

    public gt d(String str) {
        this.f612d = str;
        return this;
    }

    public void e(boolean z) {
        this.f603a.set(4, z);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof gt)) {
            return m581a((gt) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f603a.get(1);
    }

    public boolean g() {
        return this.f613e != null;
    }

    public boolean h() {
        return this.f603a.get(2);
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f603a.get(3);
    }

    public boolean j() {
        return this.f604a != null;
    }

    public boolean k() {
        return this.f608b != null;
    }

    public boolean l() {
        return this.f605a;
    }

    public boolean m() {
        return this.f603a.get(4);
    }

    public boolean n() {
        return this.f611c != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PushMetaInfo(");
        sb.append("id:");
        String str = this.f602a;
        if (str == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(com.xiaomi.push.service.aj.a(str));
        }
        sb.append(", ");
        sb.append("messageTs:");
        sb.append(this.f601a);
        if (m586c()) {
            sb.append(", ");
            sb.append("topic:");
            String str2 = this.f607b;
            if (str2 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str2);
            }
        }
        if (m587d()) {
            sb.append(", ");
            sb.append("title:");
            String str3 = this.f610c;
            if (str3 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("description:");
            String str4 = this.f612d;
            if (str4 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str4);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("notifyType:");
            sb.append(this.f600a);
        }
        if (g()) {
            sb.append(", ");
            sb.append("url:");
            String str5 = this.f613e;
            if (str5 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("passThrough:");
            sb.append(this.f606b);
        }
        if (i()) {
            sb.append(", ");
            sb.append("notifyId:");
            sb.append(this.f609c);
        }
        if (j()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f604a;
            if (map == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(map);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("internal:");
            Map<String, String> map2 = this.f608b;
            if (map2 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(map2);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("ignoreRegInfo:");
            sb.append(this.f605a);
        }
        if (n()) {
            sb.append(", ");
            sb.append("apsProperFields:");
            Map<String, String> map3 = this.f611c;
            if (map3 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(map3);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public gt(gt gtVar) {
        BitSet bitSet = new BitSet(5);
        this.f603a = bitSet;
        bitSet.clear();
        this.f603a.or(gtVar.f603a);
        if (gtVar.m580a()) {
            this.f602a = gtVar.f602a;
        }
        this.f601a = gtVar.f601a;
        if (gtVar.m586c()) {
            this.f607b = gtVar.f607b;
        }
        if (gtVar.m587d()) {
            this.f610c = gtVar.f610c;
        }
        if (gtVar.e()) {
            this.f612d = gtVar.f612d;
        }
        this.f600a = gtVar.f600a;
        if (gtVar.g()) {
            this.f613e = gtVar.f613e;
        }
        this.f606b = gtVar.f606b;
        this.f609c = gtVar.f609c;
        if (gtVar.j()) {
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, String> entry : gtVar.f604a.entrySet()) {
                hashMap.put(entry.getKey(), entry.getValue());
            }
            this.f604a = hashMap;
        }
        if (gtVar.k()) {
            HashMap hashMap2 = new HashMap();
            for (Map.Entry<String, String> entry2 : gtVar.f608b.entrySet()) {
                hashMap2.put(entry2.getKey(), entry2.getValue());
            }
            this.f608b = hashMap2;
        }
        this.f605a = gtVar.f605a;
        if (gtVar.n()) {
            HashMap hashMap3 = new HashMap();
            for (Map.Entry<String, String> entry3 : gtVar.f611c.entrySet()) {
                hashMap3.put(entry3.getKey(), entry3.getValue());
            }
            this.f611c = hashMap3;
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gt gtVar) {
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
        if (!getClass().equals(gtVar.getClass())) {
            return getClass().getName().compareTo(gtVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m580a()).compareTo(Boolean.valueOf(gtVar.m580a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m580a() && (a14 = hs.a(this.f602a, gtVar.f602a)) != 0) {
            return a14;
        }
        int compareTo2 = Boolean.valueOf(m584b()).compareTo(Boolean.valueOf(gtVar.m584b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m584b() && (a13 = hs.a(this.f601a, gtVar.f601a)) != 0) {
            return a13;
        }
        int compareTo3 = Boolean.valueOf(m586c()).compareTo(Boolean.valueOf(gtVar.m586c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m586c() && (a12 = hs.a(this.f607b, gtVar.f607b)) != 0) {
            return a12;
        }
        int compareTo4 = Boolean.valueOf(m587d()).compareTo(Boolean.valueOf(gtVar.m587d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m587d() && (a11 = hs.a(this.f610c, gtVar.f610c)) != 0) {
            return a11;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(gtVar.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a10 = hs.a(this.f612d, gtVar.f612d)) != 0) {
            return a10;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(gtVar.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a9 = hs.a(this.f600a, gtVar.f600a)) != 0) {
            return a9;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(gtVar.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a8 = hs.a(this.f613e, gtVar.f613e)) != 0) {
            return a8;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(gtVar.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a7 = hs.a(this.f606b, gtVar.f606b)) != 0) {
            return a7;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(gtVar.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a6 = hs.a(this.f609c, gtVar.f609c)) != 0) {
            return a6;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(gtVar.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (j() && (a5 = hs.a(this.f604a, gtVar.f604a)) != 0) {
            return a5;
        }
        int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(gtVar.k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (k() && (a4 = hs.a(this.f608b, gtVar.f608b)) != 0) {
            return a4;
        }
        int compareTo12 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(gtVar.m()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (m() && (a3 = hs.a(this.f605a, gtVar.f605a)) != 0) {
            return a3;
        }
        int compareTo13 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(gtVar.n()));
        if (compareTo13 != 0) {
            return compareTo13;
        }
        if (!n() || (a2 = hs.a(this.f611c, gtVar.f611c)) == 0) {
            return 0;
        }
        return a2;
    }

    public gt b(int i2) {
        this.f606b = i2;
        c(true);
        return this;
    }

    public gt c(int i2) {
        this.f609c = i2;
        d(true);
        return this;
    }

    public String d() {
        return this.f612d;
    }

    public boolean e() {
        return this.f612d != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public long m575a() {
        return this.f601a;
    }

    public gt b(String str) {
        this.f607b = str;
        return this;
    }

    public gt c(String str) {
        this.f610c = str;
        return this;
    }

    public void d(boolean z) {
        this.f603a.set(3, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public gt m576a() {
        return new gt(this);
    }

    /* renamed from: b, reason: collision with other method in class */
    public String m582b() {
        return this.f607b;
    }

    /* renamed from: c, reason: collision with other method in class */
    public String m585c() {
        return this.f610c;
    }

    /* renamed from: d, reason: collision with other method in class */
    public boolean m587d() {
        return this.f610c != null;
    }

    public gt a(int i2) {
        this.f600a = i2;
        b(true);
        return this;
    }

    /* renamed from: b, reason: collision with other method in class */
    public Map<String, String> m583b() {
        return this.f608b;
    }

    public void c(boolean z) {
        this.f603a.set(2, z);
    }

    public gt a(String str) {
        this.f602a = str;
        return this;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m579a();
        ibVar.a(f599a);
        if (this.f602a != null) {
            ibVar.a(f12246a);
            ibVar.a(this.f602a);
            ibVar.b();
        }
        ibVar.a(b);
        ibVar.a(this.f601a);
        ibVar.b();
        if (this.f607b != null && m586c()) {
            ibVar.a(c);
            ibVar.a(this.f607b);
            ibVar.b();
        }
        if (this.f610c != null && m587d()) {
            ibVar.a(d);
            ibVar.a(this.f610c);
            ibVar.b();
        }
        if (this.f612d != null && e()) {
            ibVar.a(e);
            ibVar.a(this.f612d);
            ibVar.b();
        }
        if (f()) {
            ibVar.a(f);
            ibVar.mo694a(this.f600a);
            ibVar.b();
        }
        if (this.f613e != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f613e);
            ibVar.b();
        }
        if (h()) {
            ibVar.a(h);
            ibVar.mo694a(this.f606b);
            ibVar.b();
        }
        if (i()) {
            ibVar.a(i);
            ibVar.mo694a(this.f609c);
            ibVar.b();
        }
        if (this.f604a != null && j()) {
            ibVar.a(j);
            ibVar.a(new ia((byte) 11, (byte) 11, this.f604a.size()));
            for (Map.Entry<String, String> entry : this.f604a.entrySet()) {
                ibVar.a(entry.getKey());
                ibVar.a(entry.getValue());
            }
            ibVar.d();
            ibVar.b();
        }
        if (this.f608b != null && k()) {
            ibVar.a(k);
            ibVar.a(new ia((byte) 11, (byte) 11, this.f608b.size()));
            for (Map.Entry<String, String> entry2 : this.f608b.entrySet()) {
                ibVar.a(entry2.getKey());
                ibVar.a(entry2.getValue());
            }
            ibVar.d();
            ibVar.b();
        }
        if (m()) {
            ibVar.a(l);
            ibVar.a(this.f605a);
            ibVar.b();
        }
        if (this.f611c != null && n()) {
            ibVar.a(m);
            ibVar.a(new ia((byte) 11, (byte) 11, this.f611c.size()));
            for (Map.Entry<String, String> entry3 : this.f611c.entrySet()) {
                ibVar.a(entry3.getKey());
                ibVar.a(entry3.getValue());
            }
            ibVar.d();
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m586c() {
        return this.f607b != null;
    }

    public gt a(Map<String, String> map) {
        this.f604a = map;
        return this;
    }

    public void b(String str, String str2) {
        if (this.f608b == null) {
            this.f608b = new HashMap();
        }
        this.f608b.put(str, str2);
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m577a() {
        return this.f602a;
    }

    public void b(boolean z) {
        this.f603a.set(1, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public Map<String, String> m578a() {
        return this.f604a;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m584b() {
        return this.f603a.get(0);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m579a() {
        if (this.f602a != null) {
            return;
        }
        throw new ic("Required field 'id' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo689a();
        while (true) {
            hy mo685a = ibVar.mo685a();
            byte b2 = mo685a.f12275a;
            if (b2 == 0) {
                ibVar.f();
                if (m584b()) {
                    m579a();
                    return;
                } else {
                    throw new ic("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
                }
            }
            int i2 = 0;
            switch (mo685a.f870a) {
                case 1:
                    if (b2 == 11) {
                        this.f602a = ibVar.mo690a();
                        break;
                    }
                    ie.a(ibVar, b2);
                    break;
                case 2:
                    if (b2 == 10) {
                        this.f601a = ibVar.mo684a();
                        a(true);
                        break;
                    }
                    ie.a(ibVar, b2);
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f607b = ibVar.mo690a();
                        break;
                    }
                    ie.a(ibVar, b2);
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f610c = ibVar.mo690a();
                        break;
                    }
                    ie.a(ibVar, b2);
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f612d = ibVar.mo690a();
                        break;
                    }
                    ie.a(ibVar, b2);
                    break;
                case 6:
                    if (b2 == 8) {
                        this.f600a = ibVar.mo683a();
                        b(true);
                        break;
                    }
                    ie.a(ibVar, b2);
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f613e = ibVar.mo690a();
                        break;
                    }
                    ie.a(ibVar, b2);
                    break;
                case 8:
                    if (b2 == 8) {
                        this.f606b = ibVar.mo683a();
                        c(true);
                        break;
                    }
                    ie.a(ibVar, b2);
                    break;
                case 9:
                    if (b2 == 8) {
                        this.f609c = ibVar.mo683a();
                        d(true);
                        break;
                    }
                    ie.a(ibVar, b2);
                    break;
                case 10:
                    if (b2 == 13) {
                        ia mo687a = ibVar.mo687a();
                        this.f604a = new HashMap(mo687a.f874a * 2);
                        while (i2 < mo687a.f874a) {
                            this.f604a.put(ibVar.mo690a(), ibVar.mo690a());
                            i2++;
                        }
                        ibVar.h();
                        break;
                    }
                    ie.a(ibVar, b2);
                    break;
                case 11:
                    if (b2 == 13) {
                        ia mo687a2 = ibVar.mo687a();
                        this.f608b = new HashMap(mo687a2.f874a * 2);
                        while (i2 < mo687a2.f874a) {
                            this.f608b.put(ibVar.mo690a(), ibVar.mo690a());
                            i2++;
                        }
                        ibVar.h();
                        break;
                    }
                    ie.a(ibVar, b2);
                    break;
                case 12:
                    if (b2 == 2) {
                        this.f605a = ibVar.mo695a();
                        e(true);
                        break;
                    }
                    ie.a(ibVar, b2);
                    break;
                case 13:
                    if (b2 == 13) {
                        ia mo687a3 = ibVar.mo687a();
                        this.f611c = new HashMap(mo687a3.f874a * 2);
                        while (i2 < mo687a3.f874a) {
                            this.f611c.put(ibVar.mo690a(), ibVar.mo690a());
                            i2++;
                        }
                        ibVar.h();
                        break;
                    }
                    ie.a(ibVar, b2);
                    break;
                default:
                    ie.a(ibVar, b2);
                    break;
            }
            ibVar.g();
        }
    }

    public void a(String str, String str2) {
        if (this.f604a == null) {
            this.f604a = new HashMap();
        }
        this.f604a.put(str, str2);
    }

    public void a(boolean z) {
        this.f603a.set(0, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m580a() {
        return this.f602a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m581a(gt gtVar) {
        if (gtVar == null) {
            return false;
        }
        boolean m580a = m580a();
        boolean m580a2 = gtVar.m580a();
        if (((m580a || m580a2) && !(m580a && m580a2 && this.f602a.equals(gtVar.f602a))) || this.f601a != gtVar.f601a) {
            return false;
        }
        boolean m586c = m586c();
        boolean m586c2 = gtVar.m586c();
        if ((m586c || m586c2) && !(m586c && m586c2 && this.f607b.equals(gtVar.f607b))) {
            return false;
        }
        boolean m587d = m587d();
        boolean m587d2 = gtVar.m587d();
        if ((m587d || m587d2) && !(m587d && m587d2 && this.f610c.equals(gtVar.f610c))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = gtVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f612d.equals(gtVar.f612d))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = gtVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f600a == gtVar.f600a)) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = gtVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f613e.equals(gtVar.f613e))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = gtVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f606b == gtVar.f606b)) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = gtVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f609c == gtVar.f609c)) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = gtVar.j();
        if ((j2 || j3) && !(j2 && j3 && this.f604a.equals(gtVar.f604a))) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = gtVar.k();
        if ((k2 || k3) && !(k2 && k3 && this.f608b.equals(gtVar.f608b))) {
            return false;
        }
        boolean m2 = m();
        boolean m3 = gtVar.m();
        if ((m2 || m3) && !(m2 && m3 && this.f605a == gtVar.f605a)) {
            return false;
        }
        boolean n = n();
        boolean n2 = gtVar.n();
        if (n || n2) {
            return n && n2 && this.f611c.equals(gtVar.f611c);
        }
        return true;
    }
}

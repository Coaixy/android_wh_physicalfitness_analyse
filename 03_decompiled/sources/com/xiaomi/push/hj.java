package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class hj implements hr<hj, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public gs f782a;

    /* renamed from: a, reason: collision with other field name */
    public gv f783a;

    /* renamed from: a, reason: collision with other field name */
    public String f784a;

    /* renamed from: a, reason: collision with other field name */
    public Map<String, String> f786a;

    /* renamed from: b, reason: collision with other field name */
    public String f788b;

    /* renamed from: c, reason: collision with other field name */
    public String f789c;

    /* renamed from: d, reason: collision with other field name */
    public String f790d;

    /* renamed from: e, reason: collision with other field name */
    public String f791e;

    /* renamed from: f, reason: collision with other field name */
    public String f792f;

    /* renamed from: g, reason: collision with other field name */
    public String f793g;

    /* renamed from: h, reason: collision with other field name */
    public String f794h;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f781a = new ig("XmPushActionSendMessage");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12263a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 12, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 11, 5);
    private static final hy f = new hy("", (byte) 11, 6);
    private static final hy g = new hy("", (byte) 11, 7);
    private static final hy h = new hy("", (byte) 12, 8);
    private static final hy i = new hy("", (byte) 2, 9);
    private static final hy j = new hy("", (byte) 13, 10);
    private static final hy k = new hy("", (byte) 11, 11);
    private static final hy l = new hy("", (byte) 11, 12);

    /* renamed from: a, reason: collision with other field name */
    private BitSet f785a = new BitSet(1);

    /* renamed from: a, reason: collision with other field name */
    public boolean f787a = true;

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hj hjVar) {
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
        if (!getClass().equals(hjVar.getClass())) {
            return getClass().getName().compareTo(hjVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m652a()).compareTo(Boolean.valueOf(hjVar.m652a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m652a() && (a13 = hs.a(this.f784a, hjVar.f784a)) != 0) {
            return a13;
        }
        int compareTo2 = Boolean.valueOf(m654b()).compareTo(Boolean.valueOf(hjVar.m654b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m654b() && (a12 = hs.a(this.f783a, hjVar.f783a)) != 0) {
            return a12;
        }
        int compareTo3 = Boolean.valueOf(m655c()).compareTo(Boolean.valueOf(hjVar.m655c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m655c() && (a11 = hs.a(this.f788b, hjVar.f788b)) != 0) {
            return a11;
        }
        int compareTo4 = Boolean.valueOf(m656d()).compareTo(Boolean.valueOf(hjVar.m656d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m656d() && (a10 = hs.a(this.f789c, hjVar.f789c)) != 0) {
            return a10;
        }
        int compareTo5 = Boolean.valueOf(m657e()).compareTo(Boolean.valueOf(hjVar.m657e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m657e() && (a9 = hs.a(this.f790d, hjVar.f790d)) != 0) {
            return a9;
        }
        int compareTo6 = Boolean.valueOf(m658f()).compareTo(Boolean.valueOf(hjVar.m658f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m658f() && (a8 = hs.a(this.f791e, hjVar.f791e)) != 0) {
            return a8;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hjVar.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a7 = hs.a(this.f792f, hjVar.f792f)) != 0) {
            return a7;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hjVar.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a6 = hs.a(this.f782a, hjVar.f782a)) != 0) {
            return a6;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hjVar.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a5 = hs.a(this.f787a, hjVar.f787a)) != 0) {
            return a5;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hjVar.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (j() && (a4 = hs.a(this.f786a, hjVar.f786a)) != 0) {
            return a4;
        }
        int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(hjVar.k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (k() && (a3 = hs.a(this.f793g, hjVar.f793g)) != 0) {
            return a3;
        }
        int compareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(hjVar.l()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (!l() || (a2 = hs.a(this.f794h, hjVar.f794h)) == 0) {
            return 0;
        }
        return a2;
    }

    public String b() {
        return this.f789c;
    }

    public String c() {
        return this.f791e;
    }

    public String d() {
        return this.f792f;
    }

    public String e() {
        return this.f793g;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hj)) {
            return m653a((hj) obj);
        }
        return false;
    }

    public String f() {
        return this.f794h;
    }

    public boolean g() {
        return this.f792f != null;
    }

    public boolean h() {
        return this.f782a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f785a.get(0);
    }

    public boolean j() {
        return this.f786a != null;
    }

    public boolean k() {
        return this.f793g != null;
    }

    public boolean l() {
        return this.f794h != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSendMessage(");
        boolean z2 = false;
        if (m652a()) {
            sb.append("debug:");
            String str = this.f784a;
            if (str == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m654b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            gv gvVar = this.f783a;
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
        String str2 = this.f788b;
        if (str2 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f789c;
        if (str3 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str3);
        }
        if (m657e()) {
            sb.append(", ");
            sb.append("packageName:");
            String str4 = this.f790d;
            if (str4 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str4);
            }
        }
        if (m658f()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f791e;
            if (str5 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str6 = this.f792f;
            if (str6 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("message:");
            gs gsVar = this.f782a;
            if (gsVar == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(gsVar);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("needAck:");
            sb.append(this.f787a);
        }
        if (j()) {
            sb.append(", ");
            sb.append("params:");
            Map<String, String> map = this.f786a;
            if (map == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(map);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f793g;
            if (str7 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str7);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str8 = this.f794h;
            if (str8 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str8);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public gs a() {
        return this.f782a;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m651a();
        ibVar.a(f781a);
        if (this.f784a != null && m652a()) {
            ibVar.a(f12263a);
            ibVar.a(this.f784a);
            ibVar.b();
        }
        if (this.f783a != null && m654b()) {
            ibVar.a(b);
            this.f783a.b(ibVar);
            ibVar.b();
        }
        if (this.f788b != null) {
            ibVar.a(c);
            ibVar.a(this.f788b);
            ibVar.b();
        }
        if (this.f789c != null) {
            ibVar.a(d);
            ibVar.a(this.f789c);
            ibVar.b();
        }
        if (this.f790d != null && m657e()) {
            ibVar.a(e);
            ibVar.a(this.f790d);
            ibVar.b();
        }
        if (this.f791e != null && m658f()) {
            ibVar.a(f);
            ibVar.a(this.f791e);
            ibVar.b();
        }
        if (this.f792f != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f792f);
            ibVar.b();
        }
        if (this.f782a != null && h()) {
            ibVar.a(h);
            this.f782a.b(ibVar);
            ibVar.b();
        }
        if (i()) {
            ibVar.a(i);
            ibVar.a(this.f787a);
            ibVar.b();
        }
        if (this.f786a != null && j()) {
            ibVar.a(j);
            ibVar.a(new ia((byte) 11, (byte) 11, this.f786a.size()));
            for (Map.Entry<String, String> entry : this.f786a.entrySet()) {
                ibVar.a(entry.getKey());
                ibVar.a(entry.getValue());
            }
            ibVar.d();
            ibVar.b();
        }
        if (this.f793g != null && k()) {
            ibVar.a(k);
            ibVar.a(this.f793g);
            ibVar.b();
        }
        if (this.f794h != null && l()) {
            ibVar.a(l);
            ibVar.a(this.f794h);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m655c() {
        return this.f788b != null;
    }

    /* renamed from: d, reason: collision with other method in class */
    public boolean m656d() {
        return this.f789c != null;
    }

    /* renamed from: e, reason: collision with other method in class */
    public boolean m657e() {
        return this.f790d != null;
    }

    /* renamed from: f, reason: collision with other method in class */
    public boolean m658f() {
        return this.f791e != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m650a() {
        return this.f788b;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m654b() {
        return this.f783a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m651a() {
        if (this.f788b == null) {
            throw new ic("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f789c != null) {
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
                m651a();
                return;
            }
            switch (mo685a.f870a) {
                case 1:
                    if (b2 == 11) {
                        this.f784a = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        gv gvVar = new gv();
                        this.f783a = gvVar;
                        gvVar.a(ibVar);
                        continue;
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f788b = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f789c = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f790d = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f791e = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f792f = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 8:
                    if (b2 == 12) {
                        gs gsVar = new gs();
                        this.f782a = gsVar;
                        gsVar.a(ibVar);
                        continue;
                    }
                    break;
                case 9:
                    if (b2 == 2) {
                        this.f787a = ibVar.mo695a();
                        a(true);
                        continue;
                    }
                    break;
                case 10:
                    if (b2 == 13) {
                        ia mo687a = ibVar.mo687a();
                        this.f786a = new HashMap(mo687a.f874a * 2);
                        for (int i2 = 0; i2 < mo687a.f874a; i2++) {
                            this.f786a.put(ibVar.mo690a(), ibVar.mo690a());
                        }
                        ibVar.h();
                        break;
                    }
                    break;
                case 11:
                    if (b2 == 11) {
                        this.f793g = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 12:
                    if (b2 == 11) {
                        this.f794h = ibVar.mo690a();
                        continue;
                    }
                    break;
            }
            ie.a(ibVar, b2);
            ibVar.g();
        }
    }

    public void a(boolean z) {
        this.f785a.set(0, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m652a() {
        return this.f784a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m653a(hj hjVar) {
        if (hjVar == null) {
            return false;
        }
        boolean m652a = m652a();
        boolean m652a2 = hjVar.m652a();
        if ((m652a || m652a2) && !(m652a && m652a2 && this.f784a.equals(hjVar.f784a))) {
            return false;
        }
        boolean m654b = m654b();
        boolean m654b2 = hjVar.m654b();
        if ((m654b || m654b2) && !(m654b && m654b2 && this.f783a.m589a(hjVar.f783a))) {
            return false;
        }
        boolean m655c = m655c();
        boolean m655c2 = hjVar.m655c();
        if ((m655c || m655c2) && !(m655c && m655c2 && this.f788b.equals(hjVar.f788b))) {
            return false;
        }
        boolean m656d = m656d();
        boolean m656d2 = hjVar.m656d();
        if ((m656d || m656d2) && !(m656d && m656d2 && this.f789c.equals(hjVar.f789c))) {
            return false;
        }
        boolean m657e = m657e();
        boolean m657e2 = hjVar.m657e();
        if ((m657e || m657e2) && !(m657e && m657e2 && this.f790d.equals(hjVar.f790d))) {
            return false;
        }
        boolean m658f = m658f();
        boolean m658f2 = hjVar.m658f();
        if ((m658f || m658f2) && !(m658f && m658f2 && this.f791e.equals(hjVar.f791e))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hjVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f792f.equals(hjVar.f792f))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = hjVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f782a.m572a(hjVar.f782a))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = hjVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f787a == hjVar.f787a)) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = hjVar.j();
        if ((j2 || j3) && !(j2 && j3 && this.f786a.equals(hjVar.f786a))) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = hjVar.k();
        if ((k2 || k3) && !(k2 && k3 && this.f793g.equals(hjVar.f793g))) {
            return false;
        }
        boolean l2 = l();
        boolean l3 = hjVar.l();
        if (l2 || l3) {
            return l2 && l3 && this.f794h.equals(hjVar.f794h);
        }
        return true;
    }
}

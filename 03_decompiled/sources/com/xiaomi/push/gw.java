package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class gw implements hr<gw, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public int f625a;

    /* renamed from: a, reason: collision with other field name */
    public long f626a;

    /* renamed from: a, reason: collision with other field name */
    public gv f627a;

    /* renamed from: a, reason: collision with other field name */
    public hj f628a;

    /* renamed from: a, reason: collision with other field name */
    public String f629a;

    /* renamed from: a, reason: collision with other field name */
    public Map<String, String> f631a;

    /* renamed from: a, reason: collision with other field name */
    public short f632a;

    /* renamed from: b, reason: collision with other field name */
    public String f634b;

    /* renamed from: b, reason: collision with other field name */
    public short f635b;

    /* renamed from: c, reason: collision with other field name */
    public String f636c;

    /* renamed from: d, reason: collision with other field name */
    public String f637d;

    /* renamed from: e, reason: collision with other field name */
    public String f638e;

    /* renamed from: f, reason: collision with other field name */
    public String f639f;

    /* renamed from: g, reason: collision with other field name */
    public String f640g;

    /* renamed from: h, reason: collision with other field name */
    public String f641h;

    /* renamed from: i, reason: collision with other field name */
    public String f642i;

    /* renamed from: j, reason: collision with other field name */
    public String f643j;

    /* renamed from: k, reason: collision with other field name */
    public String f644k;

    /* renamed from: l, reason: collision with other field name */
    public String f645l;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f624a = new ig("XmPushActionAckMessage");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12249a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 12, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 10, 5);
    private static final hy f = new hy("", (byte) 11, 6);
    private static final hy g = new hy("", (byte) 11, 7);
    private static final hy h = new hy("", (byte) 12, 8);
    private static final hy i = new hy("", (byte) 11, 9);
    private static final hy j = new hy("", (byte) 11, 10);
    private static final hy k = new hy("", (byte) 2, 11);
    private static final hy l = new hy("", (byte) 11, 12);
    private static final hy m = new hy("", (byte) 11, 13);
    private static final hy n = new hy("", (byte) 11, 14);
    private static final hy o = new hy("", (byte) 6, 15);
    private static final hy p = new hy("", (byte) 6, 16);
    private static final hy q = new hy("", (byte) 11, 20);
    private static final hy r = new hy("", (byte) 11, 21);
    private static final hy s = new hy("", (byte) 8, 22);
    private static final hy t = new hy("", (byte) 13, 23);

    /* renamed from: a, reason: collision with other field name */
    private BitSet f630a = new BitSet(5);

    /* renamed from: a, reason: collision with other field name */
    public boolean f633a = false;

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gw gwVar) {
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
        if (!getClass().equals(gwVar.getClass())) {
            return getClass().getName().compareTo(gwVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m590a()).compareTo(Boolean.valueOf(gwVar.m590a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m590a() && (a21 = hs.a(this.f629a, gwVar.f629a)) != 0) {
            return a21;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(gwVar.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a20 = hs.a(this.f627a, gwVar.f627a)) != 0) {
            return a20;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(gwVar.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (c() && (a19 = hs.a(this.f634b, gwVar.f634b)) != 0) {
            return a19;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(gwVar.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a18 = hs.a(this.f636c, gwVar.f636c)) != 0) {
            return a18;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(gwVar.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a17 = hs.a(this.f626a, gwVar.f626a)) != 0) {
            return a17;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(gwVar.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a16 = hs.a(this.f637d, gwVar.f637d)) != 0) {
            return a16;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(gwVar.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a15 = hs.a(this.f638e, gwVar.f638e)) != 0) {
            return a15;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(gwVar.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a14 = hs.a(this.f628a, gwVar.f628a)) != 0) {
            return a14;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(gwVar.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a13 = hs.a(this.f639f, gwVar.f639f)) != 0) {
            return a13;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(gwVar.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (j() && (a12 = hs.a(this.f640g, gwVar.f640g)) != 0) {
            return a12;
        }
        int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(gwVar.k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (k() && (a11 = hs.a(this.f633a, gwVar.f633a)) != 0) {
            return a11;
        }
        int compareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(gwVar.l()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (l() && (a10 = hs.a(this.f641h, gwVar.f641h)) != 0) {
            return a10;
        }
        int compareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(gwVar.m()));
        if (compareTo13 != 0) {
            return compareTo13;
        }
        if (m() && (a9 = hs.a(this.f642i, gwVar.f642i)) != 0) {
            return a9;
        }
        int compareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(gwVar.n()));
        if (compareTo14 != 0) {
            return compareTo14;
        }
        if (n() && (a8 = hs.a(this.f643j, gwVar.f643j)) != 0) {
            return a8;
        }
        int compareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(gwVar.o()));
        if (compareTo15 != 0) {
            return compareTo15;
        }
        if (o() && (a7 = hs.a(this.f632a, gwVar.f632a)) != 0) {
            return a7;
        }
        int compareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(gwVar.p()));
        if (compareTo16 != 0) {
            return compareTo16;
        }
        if (p() && (a6 = hs.a(this.f635b, gwVar.f635b)) != 0) {
            return a6;
        }
        int compareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(gwVar.q()));
        if (compareTo17 != 0) {
            return compareTo17;
        }
        if (q() && (a5 = hs.a(this.f644k, gwVar.f644k)) != 0) {
            return a5;
        }
        int compareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(gwVar.r()));
        if (compareTo18 != 0) {
            return compareTo18;
        }
        if (r() && (a4 = hs.a(this.f645l, gwVar.f645l)) != 0) {
            return a4;
        }
        int compareTo19 = Boolean.valueOf(s()).compareTo(Boolean.valueOf(gwVar.s()));
        if (compareTo19 != 0) {
            return compareTo19;
        }
        if (s() && (a3 = hs.a(this.f625a, gwVar.f625a)) != 0) {
            return a3;
        }
        int compareTo20 = Boolean.valueOf(t()).compareTo(Boolean.valueOf(gwVar.t()));
        if (compareTo20 != 0) {
            return compareTo20;
        }
        if (!t() || (a2 = hs.a(this.f631a, gwVar.f631a)) == 0) {
            return 0;
        }
        return a2;
    }

    public gw b(String str) {
        this.f636c = str;
        return this;
    }

    public gw c(String str) {
        this.f637d = str;
        return this;
    }

    public gw d(String str) {
        this.f638e = str;
        return this;
    }

    public void e(boolean z) {
        this.f630a.set(4, z);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof gw)) {
            return m591a((gw) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f637d != null;
    }

    public boolean g() {
        return this.f638e != null;
    }

    public boolean h() {
        return this.f628a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f639f != null;
    }

    public boolean j() {
        return this.f640g != null;
    }

    public boolean k() {
        return this.f630a.get(1);
    }

    public boolean l() {
        return this.f641h != null;
    }

    public boolean m() {
        return this.f642i != null;
    }

    public boolean n() {
        return this.f643j != null;
    }

    public boolean o() {
        return this.f630a.get(2);
    }

    public boolean p() {
        return this.f630a.get(3);
    }

    public boolean q() {
        return this.f644k != null;
    }

    public boolean r() {
        return this.f645l != null;
    }

    public boolean s() {
        return this.f630a.get(4);
    }

    public boolean t() {
        return this.f631a != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionAckMessage(");
        boolean z2 = false;
        if (m590a()) {
            sb.append("debug:");
            String str = this.f629a;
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
            gv gvVar = this.f627a;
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
        String str2 = this.f634b;
        if (str2 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f636c;
        if (str3 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("messageTs:");
        sb.append(this.f626a);
        if (f()) {
            sb.append(", ");
            sb.append("topic:");
            String str4 = this.f637d;
            if (str4 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str5 = this.f638e;
            if (str5 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("request:");
            hj hjVar = this.f628a;
            if (hjVar == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(hjVar);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f639f;
            if (str6 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f640g;
            if (str7 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str7);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("isOnline:");
            sb.append(this.f633a);
        }
        if (l()) {
            sb.append(", ");
            sb.append("regId:");
            String str8 = this.f641h;
            if (str8 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str8);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("callbackUrl:");
            String str9 = this.f642i;
            if (str9 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str9);
            }
        }
        if (n()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str10 = this.f643j;
            if (str10 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str10);
            }
        }
        if (o()) {
            sb.append(", ");
            sb.append("deviceStatus:");
            sb.append((int) this.f632a);
        }
        if (p()) {
            sb.append(", ");
            sb.append("geoMsgStatus:");
            sb.append((int) this.f635b);
        }
        if (q()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str11 = this.f644k;
            if (str11 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str11);
            }
        }
        if (r()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str12 = this.f645l;
            if (str12 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str12);
            }
        }
        if (s()) {
            sb.append(", ");
            sb.append("passThrough:");
            sb.append(this.f625a);
        }
        if (t()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f631a;
            if (map == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(map);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public gw a(long j2) {
        this.f626a = j2;
        a(true);
        return this;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        a();
        ibVar.a(f624a);
        if (this.f629a != null && m590a()) {
            ibVar.a(f12249a);
            ibVar.a(this.f629a);
            ibVar.b();
        }
        if (this.f627a != null && b()) {
            ibVar.a(b);
            this.f627a.b(ibVar);
            ibVar.b();
        }
        if (this.f634b != null) {
            ibVar.a(c);
            ibVar.a(this.f634b);
            ibVar.b();
        }
        if (this.f636c != null) {
            ibVar.a(d);
            ibVar.a(this.f636c);
            ibVar.b();
        }
        ibVar.a(e);
        ibVar.a(this.f626a);
        ibVar.b();
        if (this.f637d != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f637d);
            ibVar.b();
        }
        if (this.f638e != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f638e);
            ibVar.b();
        }
        if (this.f628a != null && h()) {
            ibVar.a(h);
            this.f628a.b(ibVar);
            ibVar.b();
        }
        if (this.f639f != null && i()) {
            ibVar.a(i);
            ibVar.a(this.f639f);
            ibVar.b();
        }
        if (this.f640g != null && j()) {
            ibVar.a(j);
            ibVar.a(this.f640g);
            ibVar.b();
        }
        if (k()) {
            ibVar.a(k);
            ibVar.a(this.f633a);
            ibVar.b();
        }
        if (this.f641h != null && l()) {
            ibVar.a(l);
            ibVar.a(this.f641h);
            ibVar.b();
        }
        if (this.f642i != null && m()) {
            ibVar.a(m);
            ibVar.a(this.f642i);
            ibVar.b();
        }
        if (this.f643j != null && n()) {
            ibVar.a(n);
            ibVar.a(this.f643j);
            ibVar.b();
        }
        if (o()) {
            ibVar.a(o);
            ibVar.a(this.f632a);
            ibVar.b();
        }
        if (p()) {
            ibVar.a(p);
            ibVar.a(this.f635b);
            ibVar.b();
        }
        if (this.f644k != null && q()) {
            ibVar.a(q);
            ibVar.a(this.f644k);
            ibVar.b();
        }
        if (this.f645l != null && r()) {
            ibVar.a(r);
            ibVar.a(this.f645l);
            ibVar.b();
        }
        if (s()) {
            ibVar.a(s);
            ibVar.mo694a(this.f625a);
            ibVar.b();
        }
        if (this.f631a != null && t()) {
            ibVar.a(t);
            ibVar.a(new ia((byte) 11, (byte) 11, this.f631a.size()));
            for (Map.Entry<String, String> entry : this.f631a.entrySet()) {
                ibVar.a(entry.getKey());
                ibVar.a(entry.getValue());
            }
            ibVar.d();
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    public void c(boolean z) {
        this.f630a.set(2, z);
    }

    public void d(boolean z) {
        this.f630a.set(3, z);
    }

    public boolean e() {
        return this.f630a.get(0);
    }

    public gw a(String str) {
        this.f634b = str;
        return this;
    }

    public void b(boolean z) {
        this.f630a.set(1, z);
    }

    public boolean c() {
        return this.f634b != null;
    }

    public boolean d() {
        return this.f636c != null;
    }

    public gw a(short s2) {
        this.f632a = s2;
        c(true);
        return this;
    }

    public boolean b() {
        return this.f627a != null;
    }

    public void a() {
        if (this.f634b == null) {
            throw new ic("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f636c != null) {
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
                    throw new ic("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
                }
                a();
                return;
            }
            switch (mo685a.f870a) {
                case 1:
                    if (b2 == 11) {
                        this.f629a = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        gv gvVar = new gv();
                        this.f627a = gvVar;
                        gvVar.a(ibVar);
                        continue;
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f634b = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f636c = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 5:
                    if (b2 == 10) {
                        this.f626a = ibVar.mo684a();
                        a(true);
                        break;
                    }
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f637d = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f638e = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 8:
                    if (b2 == 12) {
                        hj hjVar = new hj();
                        this.f628a = hjVar;
                        hjVar.a(ibVar);
                        continue;
                    }
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f639f = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f640g = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 11:
                    if (b2 == 2) {
                        this.f633a = ibVar.mo695a();
                        b(true);
                        continue;
                    }
                    break;
                case 12:
                    if (b2 == 11) {
                        this.f641h = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 13:
                    if (b2 == 11) {
                        this.f642i = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 14:
                    if (b2 == 11) {
                        this.f643j = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 15:
                    if (b2 == 6) {
                        this.f632a = ibVar.mo692a();
                        c(true);
                        continue;
                    }
                    break;
                case 16:
                    if (b2 == 6) {
                        this.f635b = ibVar.mo692a();
                        d(true);
                        continue;
                    }
                    break;
                case 20:
                    if (b2 == 11) {
                        this.f644k = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 21:
                    if (b2 == 11) {
                        this.f645l = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 22:
                    if (b2 == 8) {
                        this.f625a = ibVar.mo683a();
                        e(true);
                        break;
                    }
                    break;
                case 23:
                    if (b2 == 13) {
                        ia mo687a = ibVar.mo687a();
                        this.f631a = new HashMap(mo687a.f874a * 2);
                        for (int i2 = 0; i2 < mo687a.f874a; i2++) {
                            this.f631a.put(ibVar.mo690a(), ibVar.mo690a());
                        }
                        ibVar.h();
                        break;
                    }
                    break;
            }
            ie.a(ibVar, b2);
            ibVar.g();
        }
    }

    public void a(boolean z) {
        this.f630a.set(0, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m590a() {
        return this.f629a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m591a(gw gwVar) {
        if (gwVar == null) {
            return false;
        }
        boolean m590a = m590a();
        boolean m590a2 = gwVar.m590a();
        if ((m590a || m590a2) && !(m590a && m590a2 && this.f629a.equals(gwVar.f629a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = gwVar.b();
        if ((b2 || b3) && !(b2 && b3 && this.f627a.m589a(gwVar.f627a))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = gwVar.c();
        if ((c2 || c3) && !(c2 && c3 && this.f634b.equals(gwVar.f634b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = gwVar.d();
        if (((d2 || d3) && !(d2 && d3 && this.f636c.equals(gwVar.f636c))) || this.f626a != gwVar.f626a) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = gwVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f637d.equals(gwVar.f637d))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = gwVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f638e.equals(gwVar.f638e))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = gwVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f628a.m653a(gwVar.f628a))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = gwVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f639f.equals(gwVar.f639f))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = gwVar.j();
        if ((j2 || j3) && !(j2 && j3 && this.f640g.equals(gwVar.f640g))) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = gwVar.k();
        if ((k2 || k3) && !(k2 && k3 && this.f633a == gwVar.f633a)) {
            return false;
        }
        boolean l2 = l();
        boolean l3 = gwVar.l();
        if ((l2 || l3) && !(l2 && l3 && this.f641h.equals(gwVar.f641h))) {
            return false;
        }
        boolean m2 = m();
        boolean m3 = gwVar.m();
        if ((m2 || m3) && !(m2 && m3 && this.f642i.equals(gwVar.f642i))) {
            return false;
        }
        boolean n2 = n();
        boolean n3 = gwVar.n();
        if ((n2 || n3) && !(n2 && n3 && this.f643j.equals(gwVar.f643j))) {
            return false;
        }
        boolean o2 = o();
        boolean o3 = gwVar.o();
        if ((o2 || o3) && !(o2 && o3 && this.f632a == gwVar.f632a)) {
            return false;
        }
        boolean p2 = p();
        boolean p3 = gwVar.p();
        if ((p2 || p3) && !(p2 && p3 && this.f635b == gwVar.f635b)) {
            return false;
        }
        boolean q2 = q();
        boolean q3 = gwVar.q();
        if ((q2 || q3) && !(q2 && q3 && this.f644k.equals(gwVar.f644k))) {
            return false;
        }
        boolean r2 = r();
        boolean r3 = gwVar.r();
        if ((r2 || r3) && !(r2 && r3 && this.f645l.equals(gwVar.f645l))) {
            return false;
        }
        boolean s2 = s();
        boolean s3 = gwVar.s();
        if ((s2 || s3) && !(s2 && s3 && this.f625a == gwVar.f625a)) {
            return false;
        }
        boolean t2 = t();
        boolean t3 = gwVar.t();
        if (t2 || t3) {
            return t2 && t3 && this.f631a.equals(gwVar.f631a);
        }
        return true;
    }
}

package com.xiaomi.push;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class hf implements hr<hf, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public long f703a;

    /* renamed from: a, reason: collision with other field name */
    public gv f704a;

    /* renamed from: a, reason: collision with other field name */
    public String f705a;

    /* renamed from: a, reason: collision with other field name */
    public ByteBuffer f706a;

    /* renamed from: a, reason: collision with other field name */
    private BitSet f707a;

    /* renamed from: a, reason: collision with other field name */
    public Map<String, String> f708a;

    /* renamed from: a, reason: collision with other field name */
    public boolean f709a;

    /* renamed from: b, reason: collision with other field name */
    public String f710b;

    /* renamed from: b, reason: collision with other field name */
    public boolean f711b;

    /* renamed from: c, reason: collision with other field name */
    public String f712c;

    /* renamed from: d, reason: collision with other field name */
    public String f713d;

    /* renamed from: e, reason: collision with other field name */
    public String f714e;

    /* renamed from: f, reason: collision with other field name */
    public String f715f;

    /* renamed from: g, reason: collision with other field name */
    public String f716g;

    /* renamed from: h, reason: collision with other field name */
    public String f717h;

    /* renamed from: i, reason: collision with other field name */
    public String f718i;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f702a = new ig("XmPushActionNotification");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12259a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 12, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 11, 5);
    private static final hy f = new hy("", (byte) 2, 6);
    private static final hy g = new hy("", (byte) 11, 7);
    private static final hy h = new hy("", (byte) 13, 8);
    private static final hy i = new hy("", (byte) 11, 9);
    private static final hy j = new hy("", (byte) 11, 10);
    private static final hy k = new hy("", (byte) 11, 12);
    private static final hy l = new hy("", (byte) 11, 13);
    private static final hy m = new hy("", (byte) 11, 14);
    private static final hy n = new hy("", (byte) 10, 15);
    private static final hy o = new hy("", (byte) 2, 20);

    public hf() {
        this.f707a = new BitSet(3);
        this.f709a = true;
        this.f711b = false;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hf hfVar) {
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
        if (!getClass().equals(hfVar.getClass())) {
            return getClass().getName().compareTo(hfVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m630a()).compareTo(Boolean.valueOf(hfVar.m630a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m630a() && (a16 = hs.a(this.f705a, hfVar.f705a)) != 0) {
            return a16;
        }
        int compareTo2 = Boolean.valueOf(m633b()).compareTo(Boolean.valueOf(hfVar.m633b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m633b() && (a15 = hs.a(this.f704a, hfVar.f704a)) != 0) {
            return a15;
        }
        int compareTo3 = Boolean.valueOf(m634c()).compareTo(Boolean.valueOf(hfVar.m634c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m634c() && (a14 = hs.a(this.f710b, hfVar.f710b)) != 0) {
            return a14;
        }
        int compareTo4 = Boolean.valueOf(m635d()).compareTo(Boolean.valueOf(hfVar.m635d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m635d() && (a13 = hs.a(this.f712c, hfVar.f712c)) != 0) {
            return a13;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hfVar.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a12 = hs.a(this.f713d, hfVar.f713d)) != 0) {
            return a12;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hfVar.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a11 = hs.a(this.f709a, hfVar.f709a)) != 0) {
            return a11;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hfVar.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a10 = hs.a(this.f714e, hfVar.f714e)) != 0) {
            return a10;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hfVar.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a9 = hs.a(this.f708a, hfVar.f708a)) != 0) {
            return a9;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hfVar.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a8 = hs.a(this.f715f, hfVar.f715f)) != 0) {
            return a8;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hfVar.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (j() && (a7 = hs.a(this.f716g, hfVar.f716g)) != 0) {
            return a7;
        }
        int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(hfVar.k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (k() && (a6 = hs.a(this.f717h, hfVar.f717h)) != 0) {
            return a6;
        }
        int compareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(hfVar.l()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (l() && (a5 = hs.a(this.f718i, hfVar.f718i)) != 0) {
            return a5;
        }
        int compareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(hfVar.m()));
        if (compareTo13 != 0) {
            return compareTo13;
        }
        if (m() && (a4 = hs.a(this.f706a, hfVar.f706a)) != 0) {
            return a4;
        }
        int compareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(hfVar.n()));
        if (compareTo14 != 0) {
            return compareTo14;
        }
        if (n() && (a3 = hs.a(this.f703a, hfVar.f703a)) != 0) {
            return a3;
        }
        int compareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(hfVar.o()));
        if (compareTo15 != 0) {
            return compareTo15;
        }
        if (!o() || (a2 = hs.a(this.f711b, hfVar.f711b)) == 0) {
            return 0;
        }
        return a2;
    }

    public hf b(String str) {
        this.f712c = str;
        return this;
    }

    public hf c(String str) {
        this.f713d = str;
        return this;
    }

    public hf d(String str) {
        this.f715f = str;
        return this;
    }

    public boolean e() {
        return this.f713d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hf)) {
            return m631a((hf) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f707a.get(0);
    }

    public boolean g() {
        return this.f714e != null;
    }

    public boolean h() {
        return this.f708a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f715f != null;
    }

    public boolean j() {
        return this.f716g != null;
    }

    public boolean k() {
        return this.f717h != null;
    }

    public boolean l() {
        return this.f718i != null;
    }

    public boolean m() {
        return this.f706a != null;
    }

    public boolean n() {
        return this.f707a.get(1);
    }

    public boolean o() {
        return this.f707a.get(2);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionNotification(");
        boolean z2 = false;
        if (m630a()) {
            sb.append("debug:");
            String str = this.f705a;
            if (str == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m633b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            gv gvVar = this.f704a;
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
        String str2 = this.f710b;
        if (str2 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str2);
        }
        if (m635d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f712c;
            if (str3 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("type:");
            String str4 = this.f713d;
            if (str4 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str4);
            }
        }
        sb.append(", ");
        sb.append("requireAck:");
        sb.append(this.f709a);
        if (g()) {
            sb.append(", ");
            sb.append("payload:");
            String str5 = this.f714e;
            if (str5 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f708a;
            if (map == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(map);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f715f;
            if (str6 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f716g;
            if (str7 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str7);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("regId:");
            String str8 = this.f717h;
            if (str8 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str8);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f718i;
            if (str9 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str9);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("binaryExtra:");
            ByteBuffer byteBuffer = this.f706a;
            if (byteBuffer == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                hs.a(byteBuffer, sb);
            }
        }
        if (n()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f703a);
        }
        if (o()) {
            sb.append(", ");
            sb.append("alreadyLogClickInXmq:");
            sb.append(this.f711b);
        }
        sb.append(")");
        return sb.toString();
    }

    public hf(String str, boolean z) {
        this();
        this.f710b = str;
        this.f709a = z;
        m629a(true);
    }

    public gv a() {
        return this.f704a;
    }

    public String b() {
        return this.f712c;
    }

    public String c() {
        return this.f713d;
    }

    public String d() {
        return this.f715f;
    }

    public hf a(String str) {
        this.f710b = str;
        return this;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m628a();
        ibVar.a(f702a);
        if (this.f705a != null && m630a()) {
            ibVar.a(f12259a);
            ibVar.a(this.f705a);
            ibVar.b();
        }
        if (this.f704a != null && m633b()) {
            ibVar.a(b);
            this.f704a.b(ibVar);
            ibVar.b();
        }
        if (this.f710b != null) {
            ibVar.a(c);
            ibVar.a(this.f710b);
            ibVar.b();
        }
        if (this.f712c != null && m635d()) {
            ibVar.a(d);
            ibVar.a(this.f712c);
            ibVar.b();
        }
        if (this.f713d != null && e()) {
            ibVar.a(e);
            ibVar.a(this.f713d);
            ibVar.b();
        }
        ibVar.a(f);
        ibVar.a(this.f709a);
        ibVar.b();
        if (this.f714e != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f714e);
            ibVar.b();
        }
        if (this.f708a != null && h()) {
            ibVar.a(h);
            ibVar.a(new ia((byte) 11, (byte) 11, this.f708a.size()));
            for (Map.Entry<String, String> entry : this.f708a.entrySet()) {
                ibVar.a(entry.getKey());
                ibVar.a(entry.getValue());
            }
            ibVar.d();
            ibVar.b();
        }
        if (this.f715f != null && i()) {
            ibVar.a(i);
            ibVar.a(this.f715f);
            ibVar.b();
        }
        if (this.f716g != null && j()) {
            ibVar.a(j);
            ibVar.a(this.f716g);
            ibVar.b();
        }
        if (this.f717h != null && k()) {
            ibVar.a(k);
            ibVar.a(this.f717h);
            ibVar.b();
        }
        if (this.f718i != null && l()) {
            ibVar.a(l);
            ibVar.a(this.f718i);
            ibVar.b();
        }
        if (this.f706a != null && m()) {
            ibVar.a(m);
            ibVar.a(this.f706a);
            ibVar.b();
        }
        if (n()) {
            ibVar.a(n);
            ibVar.a(this.f703a);
            ibVar.b();
        }
        if (o()) {
            ibVar.a(o);
            ibVar.a(this.f711b);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    public void c(boolean z) {
        this.f707a.set(2, z);
    }

    /* renamed from: d, reason: collision with other method in class */
    public boolean m635d() {
        return this.f712c != null;
    }

    public hf a(ByteBuffer byteBuffer) {
        this.f706a = byteBuffer;
        return this;
    }

    public void b(boolean z) {
        this.f707a.set(1, z);
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m634c() {
        return this.f710b != null;
    }

    public hf a(Map<String, String> map) {
        this.f708a = map;
        return this;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m633b() {
        return this.f704a != null;
    }

    public hf a(boolean z) {
        this.f709a = z;
        m629a(true);
        return this;
    }

    public hf a(byte[] bArr) {
        a(ByteBuffer.wrap(bArr));
        return this;
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m626a() {
        return this.f710b;
    }

    /* renamed from: a, reason: collision with other method in class */
    public Map<String, String> m627a() {
        return this.f708a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m628a() {
        if (this.f710b != null) {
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
                if (!f()) {
                    throw new ic("Required field 'requireAck' was not found in serialized data! Struct: " + toString());
                }
                m628a();
                return;
            }
            switch (mo685a.f870a) {
                case 1:
                    if (b2 == 11) {
                        this.f705a = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        gv gvVar = new gv();
                        this.f704a = gvVar;
                        gvVar.a(ibVar);
                        break;
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f710b = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f712c = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f713d = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 6:
                    if (b2 == 2) {
                        this.f709a = ibVar.mo695a();
                        m629a(true);
                        continue;
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f714e = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 8:
                    if (b2 == 13) {
                        ia mo687a = ibVar.mo687a();
                        this.f708a = new HashMap(mo687a.f874a * 2);
                        for (int i2 = 0; i2 < mo687a.f874a; i2++) {
                            this.f708a.put(ibVar.mo690a(), ibVar.mo690a());
                        }
                        ibVar.h();
                        break;
                    }
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f715f = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f716g = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 12:
                    if (b2 == 11) {
                        this.f717h = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 13:
                    if (b2 == 11) {
                        this.f718i = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 14:
                    if (b2 == 11) {
                        this.f706a = ibVar.mo691a();
                        continue;
                    }
                    break;
                case 15:
                    if (b2 == 10) {
                        this.f703a = ibVar.mo684a();
                        b(true);
                        break;
                    }
                    break;
                case 20:
                    if (b2 == 2) {
                        this.f711b = ibVar.mo695a();
                        c(true);
                        continue;
                    }
                    break;
            }
            ie.a(ibVar, b2);
            ibVar.g();
        }
    }

    public void a(String str, String str2) {
        if (this.f708a == null) {
            this.f708a = new HashMap();
        }
        this.f708a.put(str, str2);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m629a(boolean z) {
        this.f707a.set(0, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m630a() {
        return this.f705a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m631a(hf hfVar) {
        if (hfVar == null) {
            return false;
        }
        boolean m630a = m630a();
        boolean m630a2 = hfVar.m630a();
        if ((m630a || m630a2) && !(m630a && m630a2 && this.f705a.equals(hfVar.f705a))) {
            return false;
        }
        boolean m633b = m633b();
        boolean m633b2 = hfVar.m633b();
        if ((m633b || m633b2) && !(m633b && m633b2 && this.f704a.m589a(hfVar.f704a))) {
            return false;
        }
        boolean m634c = m634c();
        boolean m634c2 = hfVar.m634c();
        if ((m634c || m634c2) && !(m634c && m634c2 && this.f710b.equals(hfVar.f710b))) {
            return false;
        }
        boolean m635d = m635d();
        boolean m635d2 = hfVar.m635d();
        if ((m635d || m635d2) && !(m635d && m635d2 && this.f712c.equals(hfVar.f712c))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = hfVar.e();
        if (((e2 || e3) && !(e2 && e3 && this.f713d.equals(hfVar.f713d))) || this.f709a != hfVar.f709a) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hfVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f714e.equals(hfVar.f714e))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = hfVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f708a.equals(hfVar.f708a))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = hfVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f715f.equals(hfVar.f715f))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = hfVar.j();
        if ((j2 || j3) && !(j2 && j3 && this.f716g.equals(hfVar.f716g))) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = hfVar.k();
        if ((k2 || k3) && !(k2 && k3 && this.f717h.equals(hfVar.f717h))) {
            return false;
        }
        boolean l2 = l();
        boolean l3 = hfVar.l();
        if ((l2 || l3) && !(l2 && l3 && this.f718i.equals(hfVar.f718i))) {
            return false;
        }
        boolean m2 = m();
        boolean m3 = hfVar.m();
        if ((m2 || m3) && !(m2 && m3 && this.f706a.equals(hfVar.f706a))) {
            return false;
        }
        boolean n2 = n();
        boolean n3 = hfVar.n();
        if ((n2 || n3) && !(n2 && n3 && this.f703a == hfVar.f703a)) {
            return false;
        }
        boolean o2 = o();
        boolean o3 = hfVar.o();
        if (o2 || o3) {
            return o2 && o3 && this.f711b == hfVar.f711b;
        }
        return true;
    }

    /* renamed from: a, reason: collision with other method in class */
    public byte[] m632a() {
        a(hs.a(this.f706a));
        return this.f706a.array();
    }
}

package com.xiaomi.push;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class hc implements hr<hc, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public gg f689a;

    /* renamed from: a, reason: collision with other field name */
    public gt f690a;

    /* renamed from: a, reason: collision with other field name */
    public gv f691a;

    /* renamed from: a, reason: collision with other field name */
    public String f692a;

    /* renamed from: a, reason: collision with other field name */
    public ByteBuffer f693a;

    /* renamed from: b, reason: collision with other field name */
    public String f696b;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f688a = new ig("XmPushActionContainer");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12256a = new hy("", (byte) 8, 1);
    private static final hy b = new hy("", (byte) 2, 2);
    private static final hy c = new hy("", (byte) 2, 3);
    private static final hy d = new hy("", (byte) 11, 4);
    private static final hy e = new hy("", (byte) 11, 5);
    private static final hy f = new hy("", (byte) 11, 6);
    private static final hy g = new hy("", (byte) 12, 7);
    private static final hy h = new hy("", (byte) 12, 8);

    /* renamed from: a, reason: collision with other field name */
    private BitSet f694a = new BitSet(2);

    /* renamed from: a, reason: collision with other field name */
    public boolean f695a = true;

    /* renamed from: b, reason: collision with other field name */
    public boolean f697b = true;

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hc hcVar) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        if (!getClass().equals(hcVar.getClass())) {
            return getClass().getName().compareTo(hcVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m615a()).compareTo(Boolean.valueOf(hcVar.m615a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m615a() && (a9 = hs.a(this.f689a, hcVar.f689a)) != 0) {
            return a9;
        }
        int compareTo2 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hcVar.c()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (c() && (a8 = hs.a(this.f695a, hcVar.f695a)) != 0) {
            return a8;
        }
        int compareTo3 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hcVar.d()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (d() && (a7 = hs.a(this.f697b, hcVar.f697b)) != 0) {
            return a7;
        }
        int compareTo4 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hcVar.e()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (e() && (a6 = hs.a(this.f693a, hcVar.f693a)) != 0) {
            return a6;
        }
        int compareTo5 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hcVar.f()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (f() && (a5 = hs.a(this.f692a, hcVar.f692a)) != 0) {
            return a5;
        }
        int compareTo6 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hcVar.g()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (g() && (a4 = hs.a(this.f696b, hcVar.f696b)) != 0) {
            return a4;
        }
        int compareTo7 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hcVar.h()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (h() && (a3 = hs.a(this.f691a, hcVar.f691a)) != 0) {
            return a3;
        }
        int compareTo8 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hcVar.i()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (!i() || (a2 = hs.a(this.f690a, hcVar.f690a)) == 0) {
            return 0;
        }
        return a2;
    }

    public hc b(String str) {
        this.f696b = str;
        return this;
    }

    public boolean c() {
        return this.f694a.get(0);
    }

    public boolean d() {
        return this.f694a.get(1);
    }

    public boolean e() {
        return this.f693a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hc)) {
            return m616a((hc) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f692a != null;
    }

    public boolean g() {
        return this.f696b != null;
    }

    public boolean h() {
        return this.f691a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f690a != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionContainer(");
        sb.append("action:");
        gg ggVar = this.f689a;
        if (ggVar == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(ggVar);
        }
        sb.append(", ");
        sb.append("encryptAction:");
        sb.append(this.f695a);
        sb.append(", ");
        sb.append("isRequest:");
        sb.append(this.f697b);
        if (f()) {
            sb.append(", ");
            sb.append("appid:");
            String str = this.f692a;
            if (str == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str2 = this.f696b;
            if (str2 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("target:");
        gv gvVar = this.f691a;
        if (gvVar == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(gvVar);
        }
        if (i()) {
            sb.append(", ");
            sb.append("metaInfo:");
            gt gtVar = this.f690a;
            if (gtVar == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(gtVar);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public gg a() {
        return this.f689a;
    }

    public hc b(boolean z) {
        this.f697b = z;
        m618b(true);
        return this;
    }

    /* renamed from: a, reason: collision with other method in class */
    public gt m611a() {
        return this.f690a;
    }

    public String b() {
        return this.f696b;
    }

    public hc a(gg ggVar) {
        this.f689a = ggVar;
        return this;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m613a();
        ibVar.a(f688a);
        if (this.f689a != null) {
            ibVar.a(f12256a);
            ibVar.mo694a(this.f689a.a());
            ibVar.b();
        }
        ibVar.a(b);
        ibVar.a(this.f695a);
        ibVar.b();
        ibVar.a(c);
        ibVar.a(this.f697b);
        ibVar.b();
        if (this.f693a != null) {
            ibVar.a(d);
            ibVar.a(this.f693a);
            ibVar.b();
        }
        if (this.f692a != null && f()) {
            ibVar.a(e);
            ibVar.a(this.f692a);
            ibVar.b();
        }
        if (this.f696b != null && g()) {
            ibVar.a(f);
            ibVar.a(this.f696b);
            ibVar.b();
        }
        if (this.f691a != null) {
            ibVar.a(g);
            this.f691a.b(ibVar);
            ibVar.b();
        }
        if (this.f690a != null && i()) {
            ibVar.a(h);
            this.f690a.b(ibVar);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    public hc a(gt gtVar) {
        this.f690a = gtVar;
        return this;
    }

    /* renamed from: b, reason: collision with other method in class */
    public void m618b(boolean z) {
        this.f694a.set(1, z);
    }

    public hc a(gv gvVar) {
        this.f691a = gvVar;
        return this;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m619b() {
        return this.f695a;
    }

    public hc a(String str) {
        this.f692a = str;
        return this;
    }

    public hc a(ByteBuffer byteBuffer) {
        this.f693a = byteBuffer;
        return this;
    }

    public hc a(boolean z) {
        this.f695a = z;
        m614a(true);
        return this;
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m612a() {
        return this.f692a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m613a() {
        if (this.f689a == null) {
            throw new ic("Required field 'action' was not present! Struct: " + toString());
        }
        if (this.f693a == null) {
            throw new ic("Required field 'pushAction' was not present! Struct: " + toString());
        }
        if (this.f691a != null) {
            return;
        }
        throw new ic("Required field 'target' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo689a();
        while (true) {
            hy mo685a = ibVar.mo685a();
            byte b2 = mo685a.f12275a;
            if (b2 == 0) {
                ibVar.f();
                if (!c()) {
                    throw new ic("Required field 'encryptAction' was not found in serialized data! Struct: " + toString());
                }
                if (d()) {
                    m613a();
                    return;
                } else {
                    throw new ic("Required field 'isRequest' was not found in serialized data! Struct: " + toString());
                }
            }
            switch (mo685a.f870a) {
                case 1:
                    if (b2 == 8) {
                        this.f689a = gg.a(ibVar.mo683a());
                        break;
                    }
                    break;
                case 2:
                    if (b2 == 2) {
                        this.f695a = ibVar.mo695a();
                        m614a(true);
                        continue;
                    }
                    break;
                case 3:
                    if (b2 == 2) {
                        this.f697b = ibVar.mo695a();
                        m618b(true);
                        continue;
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f693a = ibVar.mo691a();
                        continue;
                    }
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f692a = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f696b = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 7:
                    if (b2 == 12) {
                        gv gvVar = new gv();
                        this.f691a = gvVar;
                        gvVar.a(ibVar);
                        continue;
                    }
                    break;
                case 8:
                    if (b2 == 12) {
                        gt gtVar = new gt();
                        this.f690a = gtVar;
                        gtVar.a(ibVar);
                        continue;
                    }
                    break;
            }
            ie.a(ibVar, b2);
            ibVar.g();
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m614a(boolean z) {
        this.f694a.set(0, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m615a() {
        return this.f689a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m616a(hc hcVar) {
        if (hcVar == null) {
            return false;
        }
        boolean m615a = m615a();
        boolean m615a2 = hcVar.m615a();
        if (((m615a || m615a2) && (!m615a || !m615a2 || !this.f689a.equals(hcVar.f689a))) || this.f695a != hcVar.f695a || this.f697b != hcVar.f697b) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = hcVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f693a.equals(hcVar.f693a))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = hcVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f692a.equals(hcVar.f692a))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = hcVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f696b.equals(hcVar.f696b))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = hcVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f691a.m589a(hcVar.f691a))) {
            return false;
        }
        boolean i = i();
        boolean i2 = hcVar.i();
        if (i || i2) {
            return i && i2 && this.f690a.m581a(hcVar.f690a);
        }
        return true;
    }

    /* renamed from: a, reason: collision with other method in class */
    public byte[] m617a() {
        a(hs.a(this.f693a));
        return this.f693a.array();
    }
}

package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class gp implements hr<gp, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public int f564a;

    /* renamed from: a, reason: collision with other field name */
    public gm f565a;

    /* renamed from: a, reason: collision with other field name */
    private BitSet f566a = new BitSet(1);

    /* renamed from: a, reason: collision with other field name */
    public List<gr> f567a;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f563a = new ig("NormalConfig");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12242a = new hy("", (byte) 8, 1);
    private static final hy b = new hy("", (byte) 15, 2);
    private static final hy c = new hy("", (byte) 8, 3);

    public int a() {
        return this.f564a;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m559a();
        ibVar.a(f563a);
        ibVar.a(f12242a);
        ibVar.mo694a(this.f564a);
        ibVar.b();
        if (this.f567a != null) {
            ibVar.a(b);
            ibVar.a(new hz((byte) 12, this.f567a.size()));
            Iterator<gr> it = this.f567a.iterator();
            while (it.hasNext()) {
                it.next().b(ibVar);
            }
            ibVar.e();
            ibVar.b();
        }
        if (this.f565a != null && c()) {
            ibVar.a(c);
            ibVar.mo694a(this.f565a.a());
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    public boolean c() {
        return this.f565a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof gp)) {
            return m561a((gp) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NormalConfig(");
        sb.append("version:");
        sb.append(this.f564a);
        sb.append(", ");
        sb.append("configItems:");
        List<gr> list = this.f567a;
        if (list == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(list);
        }
        if (c()) {
            sb.append(", ");
            sb.append("type:");
            gm gmVar = this.f565a;
            if (gmVar == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(gmVar);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gp gpVar) {
        int a2;
        int a3;
        int a4;
        if (!getClass().equals(gpVar.getClass())) {
            return getClass().getName().compareTo(gpVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m560a()).compareTo(Boolean.valueOf(gpVar.m560a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m560a() && (a4 = hs.a(this.f564a, gpVar.f564a)) != 0) {
            return a4;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(gpVar.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a3 = hs.a(this.f567a, gpVar.f567a)) != 0) {
            return a3;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(gpVar.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (!c() || (a2 = hs.a(this.f565a, gpVar.f565a)) == 0) {
            return 0;
        }
        return a2;
    }

    public boolean b() {
        return this.f567a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public gm m558a() {
        return this.f565a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m559a() {
        if (this.f567a != null) {
            return;
        }
        throw new ic("Required field 'configItems' was not present! Struct: " + toString());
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
                if (b2 == 8) {
                    this.f564a = ibVar.mo683a();
                    a(true);
                    ibVar.g();
                }
                ie.a(ibVar, b2);
                ibVar.g();
            } else if (s != 2) {
                if (s == 3 && b2 == 8) {
                    this.f565a = gm.a(ibVar.mo683a());
                    ibVar.g();
                }
                ie.a(ibVar, b2);
                ibVar.g();
            } else {
                if (b2 == 15) {
                    hz mo686a = ibVar.mo686a();
                    this.f567a = new ArrayList(mo686a.f871a);
                    for (int i = 0; i < mo686a.f871a; i++) {
                        gr grVar = new gr();
                        grVar.a(ibVar);
                        this.f567a.add(grVar);
                    }
                    ibVar.i();
                    ibVar.g();
                }
                ie.a(ibVar, b2);
                ibVar.g();
            }
        }
        ibVar.f();
        if (!m560a()) {
            throw new ic("Required field 'version' was not found in serialized data! Struct: " + toString());
        }
        m559a();
    }

    public void a(boolean z) {
        this.f566a.set(0, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m560a() {
        return this.f566a.get(0);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m561a(gp gpVar) {
        if (gpVar == null || this.f564a != gpVar.f564a) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = gpVar.b();
        if ((b2 || b3) && !(b2 && b3 && this.f567a.equals(gpVar.f567a))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = gpVar.c();
        if (c2 || c3) {
            return c2 && c3 && this.f565a.equals(gpVar.f565a);
        }
        return true;
    }
}

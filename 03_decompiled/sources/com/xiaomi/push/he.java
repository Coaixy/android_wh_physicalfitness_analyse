package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class he implements hr<he, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public List<gp> f701a;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f700a = new ig("XmPushActionNormalConfig");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12258a = new hy("", (byte) 15, 1);

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(he heVar) {
        int a2;
        if (!getClass().equals(heVar.getClass())) {
            return getClass().getName().compareTo(heVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m624a()).compareTo(Boolean.valueOf(heVar.m624a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m624a() || (a2 = hs.a(this.f701a, heVar.f701a)) == 0) {
            return 0;
        }
        return a2;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m623a();
        ibVar.a(f700a);
        if (this.f701a != null) {
            ibVar.a(f12258a);
            ibVar.a(new hz((byte) 12, this.f701a.size()));
            Iterator<gp> it = this.f701a.iterator();
            while (it.hasNext()) {
                it.next().b(ibVar);
            }
            ibVar.e();
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof he)) {
            return m625a((he) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionNormalConfig(");
        sb.append("normalConfigs:");
        List<gp> list = this.f701a;
        if (list == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }

    public List<gp> a() {
        return this.f701a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m623a() {
        if (this.f701a != null) {
            return;
        }
        throw new ic("Required field 'normalConfigs' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo689a();
        while (true) {
            hy mo685a = ibVar.mo685a();
            byte b = mo685a.f12275a;
            if (b == 0) {
                ibVar.f();
                m623a();
                return;
            }
            if (mo685a.f870a == 1 && b == 15) {
                hz mo686a = ibVar.mo686a();
                this.f701a = new ArrayList(mo686a.f871a);
                for (int i = 0; i < mo686a.f871a; i++) {
                    gp gpVar = new gp();
                    gpVar.a(ibVar);
                    this.f701a.add(gpVar);
                }
                ibVar.i();
            } else {
                ie.a(ibVar, b);
            }
            ibVar.g();
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m624a() {
        return this.f701a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m625a(he heVar) {
        if (heVar == null) {
            return false;
        }
        boolean m624a = m624a();
        boolean m624a2 = heVar.m624a();
        if (m624a || m624a2) {
            return m624a && m624a2 && this.f701a.equals(heVar.f701a);
        }
        return true;
    }
}

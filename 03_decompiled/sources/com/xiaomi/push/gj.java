package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class gj implements hr<gj, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public List<gk> f538a;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f537a = new ig("ClientUploadData");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12236a = new hy("", (byte) 15, 1);

    public int a() {
        List<gk> list = this.f538a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m542a();
        ibVar.a(f537a);
        if (this.f538a != null) {
            ibVar.a(f12236a);
            ibVar.a(new hz((byte) 12, this.f538a.size()));
            Iterator<gk> it = this.f538a.iterator();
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
        if (obj != null && (obj instanceof gj)) {
            return m544a((gj) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ClientUploadData(");
        sb.append("uploadDataItems:");
        List<gk> list = this.f538a;
        if (list == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gj gjVar) {
        int a2;
        if (!getClass().equals(gjVar.getClass())) {
            return getClass().getName().compareTo(gjVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m543a()).compareTo(Boolean.valueOf(gjVar.m543a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m543a() || (a2 = hs.a(this.f538a, gjVar.f538a)) == 0) {
            return 0;
        }
        return a2;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m542a() {
        if (this.f538a != null) {
            return;
        }
        throw new ic("Required field 'uploadDataItems' was not present! Struct: " + toString());
    }

    public void a(gk gkVar) {
        if (this.f538a == null) {
            this.f538a = new ArrayList();
        }
        this.f538a.add(gkVar);
    }

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo689a();
        while (true) {
            hy mo685a = ibVar.mo685a();
            byte b = mo685a.f12275a;
            if (b == 0) {
                ibVar.f();
                m542a();
                return;
            }
            if (mo685a.f870a == 1 && b == 15) {
                hz mo686a = ibVar.mo686a();
                this.f538a = new ArrayList(mo686a.f871a);
                for (int i = 0; i < mo686a.f871a; i++) {
                    gk gkVar = new gk();
                    gkVar.a(ibVar);
                    this.f538a.add(gkVar);
                }
                ibVar.i();
            } else {
                ie.a(ibVar, b);
            }
            ibVar.g();
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m543a() {
        return this.f538a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m544a(gj gjVar) {
        if (gjVar == null) {
            return false;
        }
        boolean m543a = m543a();
        boolean m543a2 = gjVar.m543a();
        if (m543a || m543a2) {
            return m543a && m543a2 && this.f538a.equals(gjVar.f538a);
        }
        return true;
    }
}

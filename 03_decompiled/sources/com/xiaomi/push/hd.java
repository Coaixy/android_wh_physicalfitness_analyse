package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class hd implements hr<hd, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public List<gr> f699a;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f698a = new ig("XmPushActionCustomConfig");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12257a = new hy("", (byte) 15, 1);

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hd hdVar) {
        int a2;
        if (!getClass().equals(hdVar.getClass())) {
            return getClass().getName().compareTo(hdVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m621a()).compareTo(Boolean.valueOf(hdVar.m621a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m621a() || (a2 = hs.a(this.f699a, hdVar.f699a)) == 0) {
            return 0;
        }
        return a2;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m620a();
        ibVar.a(f698a);
        if (this.f699a != null) {
            ibVar.a(f12257a);
            ibVar.a(new hz((byte) 12, this.f699a.size()));
            Iterator<gr> it = this.f699a.iterator();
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
        if (obj != null && (obj instanceof hd)) {
            return m622a((hd) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCustomConfig(");
        sb.append("customConfigs:");
        List<gr> list = this.f699a;
        if (list == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }

    public List<gr> a() {
        return this.f699a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m620a() {
        if (this.f699a != null) {
            return;
        }
        throw new ic("Required field 'customConfigs' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo689a();
        while (true) {
            hy mo685a = ibVar.mo685a();
            byte b = mo685a.f12275a;
            if (b == 0) {
                ibVar.f();
                m620a();
                return;
            }
            if (mo685a.f870a == 1 && b == 15) {
                hz mo686a = ibVar.mo686a();
                this.f699a = new ArrayList(mo686a.f871a);
                for (int i = 0; i < mo686a.f871a; i++) {
                    gr grVar = new gr();
                    grVar.a(ibVar);
                    this.f699a.add(grVar);
                }
                ibVar.i();
            } else {
                ie.a(ibVar, b);
            }
            ibVar.g();
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m621a() {
        return this.f699a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m622a(hd hdVar) {
        if (hdVar == null) {
            return false;
        }
        boolean m621a = m621a();
        boolean m621a2 = hdVar.m621a();
        if (m621a || m621a2) {
            return m621a && m621a2 && this.f699a.equals(hdVar.f699a);
        }
        return true;
    }
}

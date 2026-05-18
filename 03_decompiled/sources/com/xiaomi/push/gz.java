package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class gz implements hr<gz, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public List<go> f663a;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f662a = new ig("XmPushActionCollectData");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12252a = new hy("", (byte) 15, 1);

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gz gzVar) {
        int a2;
        if (!getClass().equals(gzVar.getClass())) {
            return getClass().getName().compareTo(gzVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m599a()).compareTo(Boolean.valueOf(gzVar.m599a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m599a() || (a2 = hs.a(this.f663a, gzVar.f663a)) == 0) {
            return 0;
        }
        return a2;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        a();
        ibVar.a(f662a);
        if (this.f663a != null) {
            ibVar.a(f12252a);
            ibVar.a(new hz((byte) 12, this.f663a.size()));
            Iterator<go> it = this.f663a.iterator();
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
        if (obj != null && (obj instanceof gz)) {
            return m600a((gz) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCollectData(");
        sb.append("dataCollectionItems:");
        List<go> list = this.f663a;
        if (list == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }

    public gz a(List<go> list) {
        this.f663a = list;
        return this;
    }

    public void a() {
        if (this.f663a != null) {
            return;
        }
        throw new ic("Required field 'dataCollectionItems' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo689a();
        while (true) {
            hy mo685a = ibVar.mo685a();
            byte b = mo685a.f12275a;
            if (b == 0) {
                ibVar.f();
                a();
                return;
            }
            if (mo685a.f870a == 1 && b == 15) {
                hz mo686a = ibVar.mo686a();
                this.f663a = new ArrayList(mo686a.f871a);
                for (int i = 0; i < mo686a.f871a; i++) {
                    go goVar = new go();
                    goVar.a(ibVar);
                    this.f663a.add(goVar);
                }
                ibVar.i();
            } else {
                ie.a(ibVar, b);
            }
            ibVar.g();
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m599a() {
        return this.f663a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m600a(gz gzVar) {
        if (gzVar == null) {
            return false;
        }
        boolean m599a = m599a();
        boolean m599a2 = gzVar.m599a();
        if (m599a || m599a2) {
            return m599a && m599a2 && this.f663a.equals(gzVar.f663a);
        }
        return true;
    }
}

package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class el implements hr<el, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public String f413a;

    /* renamed from: a, reason: collision with other field name */
    public List<ek> f414a;

    /* renamed from: b, reason: collision with other field name */
    public String f415b;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f412a = new ig("StatsEvents");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12175a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 11, 2);
    private static final hy c = new hy("", (byte) 15, 3);

    public el() {
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(el elVar) {
        int a2;
        int a3;
        int a4;
        if (!getClass().equals(elVar.getClass())) {
            return getClass().getName().compareTo(elVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m460a()).compareTo(Boolean.valueOf(elVar.m460a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m460a() && (a4 = hs.a(this.f413a, elVar.f413a)) != 0) {
            return a4;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(elVar.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a3 = hs.a(this.f415b, elVar.f415b)) != 0) {
            return a3;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(elVar.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (!c() || (a2 = hs.a(this.f414a, elVar.f414a)) == 0) {
            return 0;
        }
        return a2;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        a();
        ibVar.a(f412a);
        if (this.f413a != null) {
            ibVar.a(f12175a);
            ibVar.a(this.f413a);
            ibVar.b();
        }
        if (this.f415b != null && b()) {
            ibVar.a(b);
            ibVar.a(this.f415b);
            ibVar.b();
        }
        if (this.f414a != null) {
            ibVar.a(c);
            ibVar.a(new hz((byte) 12, this.f414a.size()));
            Iterator<ek> it = this.f414a.iterator();
            while (it.hasNext()) {
                it.next().b(ibVar);
            }
            ibVar.e();
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    public boolean c() {
        return this.f414a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof el)) {
            return m461a((el) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StatsEvents(");
        sb.append("uuid:");
        String str = this.f413a;
        if (str == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str);
        }
        if (b()) {
            sb.append(", ");
            sb.append("operator:");
            String str2 = this.f415b;
            if (str2 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("events:");
        List<ek> list = this.f414a;
        if (list == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }

    public el(String str, List<ek> list) {
        this();
        this.f413a = str;
        this.f414a = list;
    }

    public el a(String str) {
        this.f415b = str;
        return this;
    }

    public boolean b() {
        return this.f415b != null;
    }

    public void a() {
        if (this.f413a == null) {
            throw new ic("Required field 'uuid' was not present! Struct: " + toString());
        }
        if (this.f414a != null) {
            return;
        }
        throw new ic("Required field 'events' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo689a();
        while (true) {
            hy mo685a = ibVar.mo685a();
            byte b2 = mo685a.f12275a;
            if (b2 == 0) {
                ibVar.f();
                a();
                return;
            }
            short s = mo685a.f870a;
            if (s == 1) {
                if (b2 == 11) {
                    this.f413a = ibVar.mo690a();
                    ibVar.g();
                }
                ie.a(ibVar, b2);
                ibVar.g();
            } else if (s != 2) {
                if (s == 3 && b2 == 15) {
                    hz mo686a = ibVar.mo686a();
                    this.f414a = new ArrayList(mo686a.f871a);
                    for (int i = 0; i < mo686a.f871a; i++) {
                        ek ekVar = new ek();
                        ekVar.a(ibVar);
                        this.f414a.add(ekVar);
                    }
                    ibVar.i();
                    ibVar.g();
                }
                ie.a(ibVar, b2);
                ibVar.g();
            } else {
                if (b2 == 11) {
                    this.f415b = ibVar.mo690a();
                    ibVar.g();
                }
                ie.a(ibVar, b2);
                ibVar.g();
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m460a() {
        return this.f413a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m461a(el elVar) {
        if (elVar == null) {
            return false;
        }
        boolean m460a = m460a();
        boolean m460a2 = elVar.m460a();
        if ((m460a || m460a2) && !(m460a && m460a2 && this.f413a.equals(elVar.f413a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = elVar.b();
        if ((b2 || b3) && !(b2 && b3 && this.f415b.equals(elVar.f415b))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = elVar.c();
        if (c2 || c3) {
            return c2 && c3 && this.f414a.equals(elVar.f414a);
        }
        return true;
    }
}

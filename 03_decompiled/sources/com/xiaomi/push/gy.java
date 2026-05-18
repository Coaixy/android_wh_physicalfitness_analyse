package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class gy implements hr<gy, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public int f659a;

    /* renamed from: a, reason: collision with other field name */
    private BitSet f660a = new BitSet(2);

    /* renamed from: b, reason: collision with other field name */
    public int f661b;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f658a = new ig("XmPushActionCheckClientInfo");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12251a = new hy("", (byte) 8, 1);
    private static final hy b = new hy("", (byte) 8, 2);

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gy gyVar) {
        int a2;
        int a3;
        if (!getClass().equals(gyVar.getClass())) {
            return getClass().getName().compareTo(gyVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m597a()).compareTo(Boolean.valueOf(gyVar.m597a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m597a() && (a3 = hs.a(this.f659a, gyVar.f659a)) != 0) {
            return a3;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(gyVar.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (!b() || (a2 = hs.a(this.f661b, gyVar.f661b)) == 0) {
            return 0;
        }
        return a2;
    }

    public gy b(int i) {
        this.f661b = i;
        b(true);
        return this;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof gy)) {
            return m598a((gy) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "XmPushActionCheckClientInfo(miscConfigVersion:" + this.f659a + ", pluginConfigVersion:" + this.f661b + ")";
    }

    public gy a(int i) {
        this.f659a = i;
        a(true);
        return this;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        a();
        ibVar.a(f658a);
        ibVar.a(f12251a);
        ibVar.mo694a(this.f659a);
        ibVar.b();
        ibVar.a(b);
        ibVar.mo694a(this.f661b);
        ibVar.b();
        ibVar.c();
        ibVar.mo693a();
    }

    public void a() {
    }

    public void b(boolean z) {
        this.f660a.set(1, z);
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
            if (s != 1) {
                if (s == 2 && b2 == 8) {
                    this.f661b = ibVar.mo683a();
                    b(true);
                    ibVar.g();
                }
                ie.a(ibVar, b2);
                ibVar.g();
            } else {
                if (b2 == 8) {
                    this.f659a = ibVar.mo683a();
                    a(true);
                    ibVar.g();
                }
                ie.a(ibVar, b2);
                ibVar.g();
            }
        }
        ibVar.f();
        if (!m597a()) {
            throw new ic("Required field 'miscConfigVersion' was not found in serialized data! Struct: " + toString());
        }
        if (b()) {
            a();
        } else {
            throw new ic("Required field 'pluginConfigVersion' was not found in serialized data! Struct: " + toString());
        }
    }

    public boolean b() {
        return this.f660a.get(1);
    }

    public void a(boolean z) {
        this.f660a.set(0, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m597a() {
        return this.f660a.get(0);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m598a(gy gyVar) {
        return gyVar != null && this.f659a == gyVar.f659a && this.f661b == gyVar.f661b;
    }
}

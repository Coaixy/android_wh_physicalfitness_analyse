package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class go implements hr<go, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public long f559a;

    /* renamed from: a, reason: collision with other field name */
    public gi f560a;

    /* renamed from: a, reason: collision with other field name */
    public String f561a;

    /* renamed from: a, reason: collision with other field name */
    private BitSet f562a = new BitSet(1);

    /* renamed from: a, reason: collision with other field name */
    private static final ig f558a = new ig("DataCollectionItem");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12241a = new hy("", (byte) 10, 1);
    private static final hy b = new hy("", (byte) 8, 2);
    private static final hy c = new hy("", (byte) 11, 3);

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(go goVar) {
        int a2;
        int a3;
        int a4;
        if (!getClass().equals(goVar.getClass())) {
            return getClass().getName().compareTo(goVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m556a()).compareTo(Boolean.valueOf(goVar.m556a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m556a() && (a4 = hs.a(this.f559a, goVar.f559a)) != 0) {
            return a4;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(goVar.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a3 = hs.a(this.f560a, goVar.f560a)) != 0) {
            return a3;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(goVar.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (!c() || (a2 = hs.a(this.f561a, goVar.f561a)) == 0) {
            return 0;
        }
        return a2;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m555a();
        ibVar.a(f558a);
        ibVar.a(f12241a);
        ibVar.a(this.f559a);
        ibVar.b();
        if (this.f560a != null) {
            ibVar.a(b);
            ibVar.mo694a(this.f560a.a());
            ibVar.b();
        }
        if (this.f561a != null) {
            ibVar.a(c);
            ibVar.a(this.f561a);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    public boolean c() {
        return this.f561a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof go)) {
            return m557a((go) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DataCollectionItem(");
        sb.append("collectedAt:");
        sb.append(this.f559a);
        sb.append(", ");
        sb.append("collectionType:");
        gi giVar = this.f560a;
        if (giVar == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(giVar);
        }
        sb.append(", ");
        sb.append("content:");
        String str = this.f561a;
        if (str == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str);
        }
        sb.append(")");
        return sb.toString();
    }

    public go a(long j) {
        this.f559a = j;
        a(true);
        return this;
    }

    public boolean b() {
        return this.f560a != null;
    }

    public go a(gi giVar) {
        this.f560a = giVar;
        return this;
    }

    public go a(String str) {
        this.f561a = str;
        return this;
    }

    public String a() {
        return this.f561a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m555a() {
        if (this.f560a == null) {
            throw new ic("Required field 'collectionType' was not present! Struct: " + toString());
        }
        if (this.f561a != null) {
            return;
        }
        throw new ic("Required field 'content' was not present! Struct: " + toString());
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
                if (b2 == 10) {
                    this.f559a = ibVar.mo684a();
                    a(true);
                    ibVar.g();
                }
                ie.a(ibVar, b2);
                ibVar.g();
            } else if (s != 2) {
                if (s == 3 && b2 == 11) {
                    this.f561a = ibVar.mo690a();
                    ibVar.g();
                }
                ie.a(ibVar, b2);
                ibVar.g();
            } else {
                if (b2 == 8) {
                    this.f560a = gi.a(ibVar.mo683a());
                    ibVar.g();
                }
                ie.a(ibVar, b2);
                ibVar.g();
            }
        }
        ibVar.f();
        if (m556a()) {
            m555a();
        } else {
            throw new ic("Required field 'collectedAt' was not found in serialized data! Struct: " + toString());
        }
    }

    public void a(boolean z) {
        this.f562a.set(0, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m556a() {
        return this.f562a.get(0);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m557a(go goVar) {
        if (goVar == null || this.f559a != goVar.f559a) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = goVar.b();
        if ((b2 || b3) && !(b2 && b3 && this.f560a.equals(goVar.f560a))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = goVar.c();
        if (c2 || c3) {
            return c2 && c3 && this.f561a.equals(goVar.f561a);
        }
        return true;
    }
}

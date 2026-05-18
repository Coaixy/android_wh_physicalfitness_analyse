package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class gk implements hr<gk, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public long f540a;

    /* renamed from: a, reason: collision with other field name */
    public String f541a;

    /* renamed from: a, reason: collision with other field name */
    private BitSet f542a = new BitSet(3);

    /* renamed from: a, reason: collision with other field name */
    public Map<String, String> f543a;

    /* renamed from: a, reason: collision with other field name */
    public boolean f544a;

    /* renamed from: b, reason: collision with other field name */
    public long f545b;

    /* renamed from: b, reason: collision with other field name */
    public String f546b;

    /* renamed from: c, reason: collision with other field name */
    public String f547c;

    /* renamed from: d, reason: collision with other field name */
    public String f548d;

    /* renamed from: e, reason: collision with other field name */
    public String f549e;

    /* renamed from: f, reason: collision with other field name */
    public String f550f;

    /* renamed from: g, reason: collision with other field name */
    public String f551g;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f539a = new ig("ClientUploadDataItem");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12237a = new hy("", (byte) 11, 1);
    private static final hy b = new hy("", (byte) 11, 2);
    private static final hy c = new hy("", (byte) 11, 3);
    private static final hy d = new hy("", (byte) 10, 4);
    private static final hy e = new hy("", (byte) 10, 5);
    private static final hy f = new hy("", (byte) 2, 6);
    private static final hy g = new hy("", (byte) 11, 7);
    private static final hy h = new hy("", (byte) 11, 8);
    private static final hy i = new hy("", (byte) 11, 9);
    private static final hy j = new hy("", (byte) 13, 10);
    private static final hy k = new hy("", (byte) 11, 11);

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gk gkVar) {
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
        if (!getClass().equals(gkVar.getClass())) {
            return getClass().getName().compareTo(gkVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m549a()).compareTo(Boolean.valueOf(gkVar.m549a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m549a() && (a12 = hs.a(this.f541a, gkVar.f541a)) != 0) {
            return a12;
        }
        int compareTo2 = Boolean.valueOf(m551b()).compareTo(Boolean.valueOf(gkVar.m551b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m551b() && (a11 = hs.a(this.f546b, gkVar.f546b)) != 0) {
            return a11;
        }
        int compareTo3 = Boolean.valueOf(m552c()).compareTo(Boolean.valueOf(gkVar.m552c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m552c() && (a10 = hs.a(this.f547c, gkVar.f547c)) != 0) {
            return a10;
        }
        int compareTo4 = Boolean.valueOf(m553d()).compareTo(Boolean.valueOf(gkVar.m553d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m553d() && (a9 = hs.a(this.f540a, gkVar.f540a)) != 0) {
            return a9;
        }
        int compareTo5 = Boolean.valueOf(m554e()).compareTo(Boolean.valueOf(gkVar.m554e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m554e() && (a8 = hs.a(this.f545b, gkVar.f545b)) != 0) {
            return a8;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(gkVar.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a7 = hs.a(this.f544a, gkVar.f544a)) != 0) {
            return a7;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(gkVar.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a6 = hs.a(this.f548d, gkVar.f548d)) != 0) {
            return a6;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(gkVar.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a5 = hs.a(this.f549e, gkVar.f549e)) != 0) {
            return a5;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(gkVar.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a4 = hs.a(this.f550f, gkVar.f550f)) != 0) {
            return a4;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(gkVar.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (j() && (a3 = hs.a(this.f543a, gkVar.f543a)) != 0) {
            return a3;
        }
        int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(gkVar.k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (!k() || (a2 = hs.a(this.f551g, gkVar.f551g)) == 0) {
            return 0;
        }
        return a2;
    }

    public gk b(long j2) {
        this.f545b = j2;
        b(true);
        return this;
    }

    public gk c(String str) {
        this.f547c = str;
        return this;
    }

    public gk d(String str) {
        this.f548d = str;
        return this;
    }

    public gk e(String str) {
        this.f549e = str;
        return this;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof gk)) {
            return m550a((gk) obj);
        }
        return false;
    }

    public gk f(String str) {
        this.f550f = str;
        return this;
    }

    public gk g(String str) {
        this.f551g = str;
        return this;
    }

    public boolean h() {
        return this.f549e != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f550f != null;
    }

    public boolean j() {
        return this.f543a != null;
    }

    public boolean k() {
        return this.f551g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("ClientUploadDataItem(");
        boolean z2 = false;
        if (m549a()) {
            sb.append("channel:");
            String str = this.f541a;
            if (str == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m551b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("data:");
            String str2 = this.f546b;
            if (str2 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str2);
            }
            z = false;
        }
        if (m552c()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("name:");
            String str3 = this.f547c;
            if (str3 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str3);
            }
            z = false;
        }
        if (m553d()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("counter:");
            sb.append(this.f540a);
            z = false;
        }
        if (m554e()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("timestamp:");
            sb.append(this.f545b);
            z = false;
        }
        if (f()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("fromSdk:");
            sb.append(this.f544a);
            z = false;
        }
        if (g()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("category:");
            String str4 = this.f548d;
            if (str4 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str4);
            }
            z = false;
        }
        if (h()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("sourcePackage:");
            String str5 = this.f549e;
            if (str5 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str5);
            }
            z = false;
        }
        if (i()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("id:");
            String str6 = this.f550f;
            if (str6 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str6);
            }
            z = false;
        }
        if (j()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("extra:");
            Map<String, String> map = this.f543a;
            if (map == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(map);
            }
        } else {
            z2 = z;
        }
        if (k()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append("pkgName:");
            String str7 = this.f551g;
            if (str7 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str7);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public long a() {
        return this.f545b;
    }

    public gk b(String str) {
        this.f546b = str;
        return this;
    }

    public String c() {
        return this.f549e;
    }

    public String d() {
        return this.f550f;
    }

    public String e() {
        return this.f551g;
    }

    public boolean f() {
        return this.f542a.get(2);
    }

    public boolean g() {
        return this.f548d != null;
    }

    public gk a(long j2) {
        this.f540a = j2;
        m548a(true);
        return this;
    }

    public String b() {
        return this.f547c;
    }

    public void c(boolean z) {
        this.f542a.set(2, z);
    }

    /* renamed from: d, reason: collision with other method in class */
    public boolean m553d() {
        return this.f542a.get(0);
    }

    /* renamed from: e, reason: collision with other method in class */
    public boolean m554e() {
        return this.f542a.get(1);
    }

    public gk a(String str) {
        this.f541a = str;
        return this;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m547a();
        ibVar.a(f539a);
        if (this.f541a != null && m549a()) {
            ibVar.a(f12237a);
            ibVar.a(this.f541a);
            ibVar.b();
        }
        if (this.f546b != null && m551b()) {
            ibVar.a(b);
            ibVar.a(this.f546b);
            ibVar.b();
        }
        if (this.f547c != null && m552c()) {
            ibVar.a(c);
            ibVar.a(this.f547c);
            ibVar.b();
        }
        if (m553d()) {
            ibVar.a(d);
            ibVar.a(this.f540a);
            ibVar.b();
        }
        if (m554e()) {
            ibVar.a(e);
            ibVar.a(this.f545b);
            ibVar.b();
        }
        if (f()) {
            ibVar.a(f);
            ibVar.a(this.f544a);
            ibVar.b();
        }
        if (this.f548d != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f548d);
            ibVar.b();
        }
        if (this.f549e != null && h()) {
            ibVar.a(h);
            ibVar.a(this.f549e);
            ibVar.b();
        }
        if (this.f550f != null && i()) {
            ibVar.a(i);
            ibVar.a(this.f550f);
            ibVar.b();
        }
        if (this.f543a != null && j()) {
            ibVar.a(j);
            ibVar.a(new ia((byte) 11, (byte) 11, this.f543a.size()));
            for (Map.Entry<String, String> entry : this.f543a.entrySet()) {
                ibVar.a(entry.getKey());
                ibVar.a(entry.getValue());
            }
            ibVar.d();
            ibVar.b();
        }
        if (this.f551g != null && k()) {
            ibVar.a(k);
            ibVar.a(this.f551g);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m552c() {
        return this.f547c != null;
    }

    public gk a(Map<String, String> map) {
        this.f543a = map;
        return this;
    }

    public void b(boolean z) {
        this.f542a.set(1, z);
    }

    public gk a(boolean z) {
        this.f544a = z;
        c(true);
        return this;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m551b() {
        return this.f546b != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m545a() {
        return this.f541a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public Map<String, String> m546a() {
        return this.f543a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m547a() {
    }

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo689a();
        while (true) {
            hy mo685a = ibVar.mo685a();
            byte b2 = mo685a.f12275a;
            if (b2 == 0) {
                ibVar.f();
                m547a();
                return;
            }
            switch (mo685a.f870a) {
                case 1:
                    if (b2 == 11) {
                        this.f541a = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 2:
                    if (b2 == 11) {
                        this.f546b = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f547c = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 4:
                    if (b2 == 10) {
                        this.f540a = ibVar.mo684a();
                        m548a(true);
                        continue;
                    }
                    break;
                case 5:
                    if (b2 == 10) {
                        this.f545b = ibVar.mo684a();
                        b(true);
                        continue;
                    }
                    break;
                case 6:
                    if (b2 == 2) {
                        this.f544a = ibVar.mo695a();
                        c(true);
                        continue;
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f548d = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f549e = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f550f = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 10:
                    if (b2 == 13) {
                        ia mo687a = ibVar.mo687a();
                        this.f543a = new HashMap(mo687a.f874a * 2);
                        for (int i2 = 0; i2 < mo687a.f874a; i2++) {
                            this.f543a.put(ibVar.mo690a(), ibVar.mo690a());
                        }
                        ibVar.h();
                        break;
                    }
                    break;
                case 11:
                    if (b2 == 11) {
                        this.f551g = ibVar.mo690a();
                        continue;
                    }
                    break;
            }
            ie.a(ibVar, b2);
            ibVar.g();
        }
    }

    public void a(String str, String str2) {
        if (this.f543a == null) {
            this.f543a = new HashMap();
        }
        this.f543a.put(str, str2);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m548a(boolean z) {
        this.f542a.set(0, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m549a() {
        return this.f541a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m550a(gk gkVar) {
        if (gkVar == null) {
            return false;
        }
        boolean m549a = m549a();
        boolean m549a2 = gkVar.m549a();
        if ((m549a || m549a2) && !(m549a && m549a2 && this.f541a.equals(gkVar.f541a))) {
            return false;
        }
        boolean m551b = m551b();
        boolean m551b2 = gkVar.m551b();
        if ((m551b || m551b2) && !(m551b && m551b2 && this.f546b.equals(gkVar.f546b))) {
            return false;
        }
        boolean m552c = m552c();
        boolean m552c2 = gkVar.m552c();
        if ((m552c || m552c2) && !(m552c && m552c2 && this.f547c.equals(gkVar.f547c))) {
            return false;
        }
        boolean m553d = m553d();
        boolean m553d2 = gkVar.m553d();
        if ((m553d || m553d2) && !(m553d && m553d2 && this.f540a == gkVar.f540a)) {
            return false;
        }
        boolean m554e = m554e();
        boolean m554e2 = gkVar.m554e();
        if ((m554e || m554e2) && !(m554e && m554e2 && this.f545b == gkVar.f545b)) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = gkVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f544a == gkVar.f544a)) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = gkVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f548d.equals(gkVar.f548d))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = gkVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f549e.equals(gkVar.f549e))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = gkVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f550f.equals(gkVar.f550f))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = gkVar.j();
        if ((j2 || j3) && !(j2 && j3 && this.f543a.equals(gkVar.f543a))) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = gkVar.k();
        if (k2 || k3) {
            return k2 && k3 && this.f551g.equals(gkVar.f551g);
        }
        return true;
    }
}

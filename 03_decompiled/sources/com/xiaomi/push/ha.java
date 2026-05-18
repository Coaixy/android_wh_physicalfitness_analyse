package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ha implements hr<ha, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public long f665a;

    /* renamed from: a, reason: collision with other field name */
    public gv f666a;

    /* renamed from: a, reason: collision with other field name */
    public String f667a;

    /* renamed from: a, reason: collision with other field name */
    public List<String> f669a;

    /* renamed from: b, reason: collision with other field name */
    public String f671b;

    /* renamed from: c, reason: collision with other field name */
    public String f673c;

    /* renamed from: d, reason: collision with other field name */
    public String f674d;

    /* renamed from: e, reason: collision with other field name */
    public String f675e;

    /* renamed from: a, reason: collision with other field name */
    private static final ig f664a = new ig("XmPushActionCommand");

    /* renamed from: a, reason: collision with root package name */
    private static final hy f12254a = new hy("", (byte) 12, 2);
    private static final hy b = new hy("", (byte) 11, 3);
    private static final hy c = new hy("", (byte) 11, 4);
    private static final hy d = new hy("", (byte) 11, 5);
    private static final hy e = new hy("", (byte) 15, 6);
    private static final hy f = new hy("", (byte) 11, 7);
    private static final hy g = new hy("", (byte) 11, 9);
    private static final hy h = new hy("", (byte) 2, 10);
    private static final hy i = new hy("", (byte) 2, 11);
    private static final hy j = new hy("", (byte) 10, 12);

    /* renamed from: a, reason: collision with other field name */
    private BitSet f668a = new BitSet(3);

    /* renamed from: a, reason: collision with other field name */
    public boolean f670a = false;

    /* renamed from: b, reason: collision with other field name */
    public boolean f672b = true;

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ha haVar) {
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
        if (!getClass().equals(haVar.getClass())) {
            return getClass().getName().compareTo(haVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m603a()).compareTo(Boolean.valueOf(haVar.m603a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m603a() && (a11 = hs.a(this.f666a, haVar.f666a)) != 0) {
            return a11;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(haVar.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a10 = hs.a(this.f667a, haVar.f667a)) != 0) {
            return a10;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(haVar.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (c() && (a9 = hs.a(this.f671b, haVar.f671b)) != 0) {
            return a9;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(haVar.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a8 = hs.a(this.f673c, haVar.f673c)) != 0) {
            return a8;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(haVar.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a7 = hs.a(this.f669a, haVar.f669a)) != 0) {
            return a7;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(haVar.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a6 = hs.a(this.f674d, haVar.f674d)) != 0) {
            return a6;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(haVar.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a5 = hs.a(this.f675e, haVar.f675e)) != 0) {
            return a5;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(haVar.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a4 = hs.a(this.f670a, haVar.f670a)) != 0) {
            return a4;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(haVar.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a3 = hs.a(this.f672b, haVar.f672b)) != 0) {
            return a3;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(haVar.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (!j() || (a2 = hs.a(this.f665a, haVar.f665a)) == 0) {
            return 0;
        }
        return a2;
    }

    public ha b(String str) {
        this.f671b = str;
        return this;
    }

    public ha c(String str) {
        this.f673c = str;
        return this;
    }

    public ha d(String str) {
        this.f674d = str;
        return this;
    }

    public ha e(String str) {
        this.f675e = str;
        return this;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ha)) {
            return m604a((ha) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f674d != null;
    }

    public boolean g() {
        return this.f675e != null;
    }

    public boolean h() {
        return this.f668a.get(0);
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f668a.get(1);
    }

    public boolean j() {
        return this.f668a.get(2);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCommand(");
        if (m603a()) {
            sb.append("target:");
            gv gvVar = this.f666a;
            if (gvVar == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(gvVar);
            }
            sb.append(", ");
        }
        sb.append("id:");
        String str = this.f667a;
        if (str == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f671b;
        if (str2 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("cmdName:");
        String str3 = this.f673c;
        if (str3 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("cmdArgs:");
            List<String> list = this.f669a;
            if (list == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(list);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str4 = this.f674d;
            if (str4 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str5 = this.f675e;
            if (str5 == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("updateCache:");
            sb.append(this.f670a);
        }
        if (i()) {
            sb.append(", ");
            sb.append("response2Client:");
            sb.append(this.f672b);
        }
        if (j()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f665a);
        }
        sb.append(")");
        return sb.toString();
    }

    public ha a(String str) {
        this.f667a = str;
        return this;
    }

    @Override // com.xiaomi.push.hr
    public void b(ib ibVar) {
        m601a();
        ibVar.a(f664a);
        if (this.f666a != null && m603a()) {
            ibVar.a(f12254a);
            this.f666a.b(ibVar);
            ibVar.b();
        }
        if (this.f667a != null) {
            ibVar.a(b);
            ibVar.a(this.f667a);
            ibVar.b();
        }
        if (this.f671b != null) {
            ibVar.a(c);
            ibVar.a(this.f671b);
            ibVar.b();
        }
        if (this.f673c != null) {
            ibVar.a(d);
            ibVar.a(this.f673c);
            ibVar.b();
        }
        if (this.f669a != null && e()) {
            ibVar.a(e);
            ibVar.a(new hz((byte) 11, this.f669a.size()));
            Iterator<String> it = this.f669a.iterator();
            while (it.hasNext()) {
                ibVar.a(it.next());
            }
            ibVar.e();
            ibVar.b();
        }
        if (this.f674d != null && f()) {
            ibVar.a(f);
            ibVar.a(this.f674d);
            ibVar.b();
        }
        if (this.f675e != null && g()) {
            ibVar.a(g);
            ibVar.a(this.f675e);
            ibVar.b();
        }
        if (h()) {
            ibVar.a(h);
            ibVar.a(this.f670a);
            ibVar.b();
        }
        if (i()) {
            ibVar.a(i);
            ibVar.a(this.f672b);
            ibVar.b();
        }
        if (j()) {
            ibVar.a(j);
            ibVar.a(this.f665a);
            ibVar.b();
        }
        ibVar.c();
        ibVar.mo693a();
    }

    public void c(boolean z) {
        this.f668a.set(2, z);
    }

    public boolean d() {
        return this.f673c != null;
    }

    public boolean e() {
        return this.f669a != null;
    }

    public String a() {
        return this.f673c;
    }

    public void b(boolean z) {
        this.f668a.set(1, z);
    }

    public boolean c() {
        return this.f671b != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m601a() {
        if (this.f667a == null) {
            throw new ic("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f671b == null) {
            throw new ic("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f673c != null) {
            return;
        }
        throw new ic("Required field 'cmdName' was not present! Struct: " + toString());
    }

    public boolean b() {
        return this.f667a != null;
    }

    @Override // com.xiaomi.push.hr
    public void a(ib ibVar) {
        ibVar.mo689a();
        while (true) {
            hy mo685a = ibVar.mo685a();
            byte b2 = mo685a.f12275a;
            if (b2 == 0) {
                ibVar.f();
                m601a();
                return;
            }
            switch (mo685a.f870a) {
                case 2:
                    if (b2 == 12) {
                        gv gvVar = new gv();
                        this.f666a = gvVar;
                        gvVar.a(ibVar);
                        break;
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f667a = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f671b = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f673c = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 6:
                    if (b2 == 15) {
                        hz mo686a = ibVar.mo686a();
                        this.f669a = new ArrayList(mo686a.f871a);
                        for (int i2 = 0; i2 < mo686a.f871a; i2++) {
                            this.f669a.add(ibVar.mo690a());
                        }
                        ibVar.i();
                        break;
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f674d = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f675e = ibVar.mo690a();
                        continue;
                    }
                    break;
                case 10:
                    if (b2 == 2) {
                        this.f670a = ibVar.mo695a();
                        a(true);
                        continue;
                    }
                    break;
                case 11:
                    if (b2 == 2) {
                        this.f672b = ibVar.mo695a();
                        b(true);
                        continue;
                    }
                    break;
                case 12:
                    if (b2 == 10) {
                        this.f665a = ibVar.mo684a();
                        c(true);
                        break;
                    }
                    break;
            }
            ie.a(ibVar, b2);
            ibVar.g();
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m602a(String str) {
        if (this.f669a == null) {
            this.f669a = new ArrayList();
        }
        this.f669a.add(str);
    }

    public void a(boolean z) {
        this.f668a.set(0, z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m603a() {
        return this.f666a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m604a(ha haVar) {
        if (haVar == null) {
            return false;
        }
        boolean m603a = m603a();
        boolean m603a2 = haVar.m603a();
        if ((m603a || m603a2) && !(m603a && m603a2 && this.f666a.m589a(haVar.f666a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = haVar.b();
        if ((b2 || b3) && !(b2 && b3 && this.f667a.equals(haVar.f667a))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = haVar.c();
        if ((c2 || c3) && !(c2 && c3 && this.f671b.equals(haVar.f671b))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = haVar.d();
        if ((d2 || d3) && !(d2 && d3 && this.f673c.equals(haVar.f673c))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = haVar.e();
        if ((e2 || e3) && !(e2 && e3 && this.f669a.equals(haVar.f669a))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = haVar.f();
        if ((f2 || f3) && !(f2 && f3 && this.f674d.equals(haVar.f674d))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = haVar.g();
        if ((g2 || g3) && !(g2 && g3 && this.f675e.equals(haVar.f675e))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = haVar.h();
        if ((h2 || h3) && !(h2 && h3 && this.f670a == haVar.f670a)) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = haVar.i();
        if ((i2 || i3) && !(i2 && i3 && this.f672b == haVar.f672b)) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = haVar.j();
        if (j2 || j3) {
            return j2 && j3 && this.f665a == haVar.f665a;
        }
        return true;
    }
}
